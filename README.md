# tinycalc – przykładowe repozytorium CI/CD

Mały projekt Python wykorzystywany w warsztatach **Podstawy CI/CD**. Repozytorium zawiera testy `pytest`, workflow GitHub Actions, `Dockerfile` oraz `Jenkinsfile`.

## Wymagania

- Python 3.11+ (przykłady CI używają Python 3.12)
- Git
- Docker (do ćwiczenia konteneryzacji)
- Jenkins 2.x z pluginami Pipeline i Docker Pipeline (do ćwiczenia Jenkins)

## Uruchomienie lokalne

```bash
python -m venv .venv

# Linux/macOS
source .venv/bin/activate

# Windows PowerShell
# .venv\Scripts\Activate.ps1

python -m pip install -r requirements.txt
python -m pytest -q
python -m tinycalc
```

Oczekiwany wynik testów: `3 passed`.

## Struktura

```text
tinycalc-cicd/
├── .github/workflows/ci.yml
├── src/tinycalc/__init__.py
├── src/tinycalc/__main__.py
├── tests/test_tinycalc.py
├── .dockerignore
├── .gitignore
├── Dockerfile
├── Jenkinsfile
└── requirements.txt
```

## GitHub Actions

Workflow `.github/workflows/ci.yml` uruchamia się dla:
- `push` do gałęzi `main`,
- `pull_request`,
- ręcznego uruchomienia (`workflow_dispatch`).

Wykonuje checkout, konfiguruje Pythona, odtwarza cache pip, instaluje zależności, uruchamia testy i publikuje raport JUnit jako artifact.

## Docker

```bash
docker build -t tinycalc:local .
docker run --rm tinycalc:local
```

Kontener uruchamia przykładową aplikację CLI. Testy są uruchamiane w CI, a nie podczas startu kontenera.

## Jenkins

`Jenkinsfile` używa Declarative Pipeline i `docker.image(...).inside { ... }` z Docker Pipeline plugin. Agent Jenkins musi mieć dostęp do Docker daemon. W Jenkins utwórz Pipeline job wskazujący to repozytorium i wybierz `Jenkinsfile` z SCM.

## Propozycje ćwiczeń

1. Dodaj test dla `subtract`.
2. Dodaj trigger `schedule` do workflow.
3. Dodaj matrix dla Python 3.11 i 3.12.
4. Dodaj osobny job `lint` i zależność `needs`.
5. Dodaj stage `Lint` w Jenkinsfile.
6. Zbuduj obraz z tagiem zawierającym numer builda.
7. Dodaj publikowanie obrazu do GHCR (wymaga konfiguracji uprawnień i sekretów).

## Bezpieczeństwo – uwagi

- Nie zapisuj tokenów ani haseł w repozytorium.
- Używaj minimalnych uprawnień `GITHUB_TOKEN`.
- W realnym projekcie przypinaj zewnętrzne GitHub Actions do pełnych SHA i aktualizuj je kontrolowanie.
- Nie udostępniaj niezaufanemu kodowi z forków sekretów.
