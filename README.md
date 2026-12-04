# tinycalc — przykładowe repozytorium CI/CD

Mała aplikacja Python wykorzystywana do ćwiczeń z podstaw CI/CD. Repozytorium pokazuje lokalne środowisko Python, testy `pytest`, GitHub Actions, konteneryzację Docker i pipeline Jenkins.

Repozytorium: <https://github.com/KulAndy/tinycalc-cicd-repo>

## Spis treści

- [Co zawiera projekt](#co-zawiera-projekt)
- [Wymagania](#wymagania)
- [Pobranie repozytorium](#pobranie-repozytorium)
- [Uruchomienie lokalne](#uruchomienie-lokalne)
- [Najważniejsze komendy](#najważniejsze-komendy)
- [GitHub Actions](#github-actions)
- [Docker](#docker)
- [Jenkins](#jenkins)
- [Czyszczenie środowiska](#czyszczenie-środowiska)
- [Rozwiązywanie problemów](#rozwiązywanie-problemów)
- [Propozycje ćwiczeń](#propozycje-ćwiczeń)

## Co zawiera projekt

- aplikację Python w `src/tinycalc/`
- testy jednostkowe `pytest` w `tests/`
- zależności w `requirements.txt`
- konfigurację projektu w `pyproject.toml`
- workflow GitHub Actions w `.github/workflows/`
- `Dockerfile`
- `Jenkinsfile`
- katalog `jenkins-infrastructure/`

## Wymagania

- Python 3.11 lub nowszy (workflow przykładowo korzysta z Python 3.12)
- Git
- Docker Engine i Docker Compose (ćwiczenia konteneryzacji)
- Jenkins 2.x z pluginami Pipeline i Docker Pipeline (ćwiczenia Jenkins)

Sprawdź wersje:

```bash
python3 --version
git --version
docker --version
docker compose version
```

## Pobranie repozytorium

```bash
git clone https://github.com/KulAndy/tinycalc-cicd-repo.git
cd tinycalc-cicd-repo
```

## Uruchomienie lokalne

### Linux / macOS

Utwórz środowisko wirtualne:

```bash
python3 -m venv .venv
```

Aktywuj je:

```bash
source .venv/bin/activate
```

Zainstaluj zależności:

```bash
python -m pip install --upgrade pip
python -m pip install -r requirements.txt
```

Uruchom testy:

```bash
python -m pytest -q
```

Uruchom aplikację:

```bash
python -m tinycalc
```

### Windows PowerShell

```powershell
py -3 -m venv .venv
.\.venv\Scripts\Activate.ps1
python -m pip install --upgrade pip
python -m pip install -r requirements.txt
python -m pytest -q
python -m tinycalc
```

Jeżeli PowerShell blokuje aktywację środowiska, można uruchomić interpreter bez aktywacji:

```powershell
.\.venv\Scripts\python.exe -m pip install -r requirements.txt
.\.venv\Scripts\python.exe -m pytest -q
.\.venv\Scripts\python.exe -m tinycalc
```

Oczekiwany wynik bazowego zestawu testów według aktualnego README projektu: `3 passed`.

## Najważniejsze komendy

| Cel | Komenda |
|---|---|
| Aktywacja venv (Linux/macOS) | `source .venv/bin/activate` |
| Instalacja zależności | `python -m pip install -r requirements.txt` |
| Uruchomienie testów | `python -m pytest -q` |
| Testy z pełnym wyjściem | `python -m pytest -v` |
| Uruchomienie aplikacji | `python -m tinycalc` |
| Dezaktywacja venv | `deactivate` |

Po zmianie kodu wystarczy ponownie wykonać:

```bash
python -m pytest -q
python -m tinycalc
```

## GitHub Actions

Workflow znajduje się w:

```text
.github/workflows/
```

Zgodnie z konfiguracją opisaną w repozytorium workflow uruchamia się dla:

- `push` do gałęzi `main`,
- zdarzenia `pull_request`,
- ręcznego uruchomienia `workflow_dispatch`.

Typowe kroki workflow:

1. checkout repozytorium;
2. konfiguracja Pythona;
3. odtworzenie cache pip;
4. instalacja zależności;
5. uruchomienie testów;
6. publikacja raportu JUnit jako artifact.

Wynik uruchomienia sprawdzisz na GitHub w zakładce **Actions**.

## Docker

Budowanie obrazu:

```bash
docker build -t tinycalc:local .
```

Uruchomienie kontenera:

```bash
docker run --rm tinycalc:local
```

Uruchomienie z interaktywnym terminalem (jeśli aplikacja wymaga wejścia z terminala):

```bash
docker run --rm -it tinycalc:local
```

Lista lokalnych obrazów:

```bash
docker images
```

Usunięcie obrazu ćwiczeniowego:

```bash
docker image rm tinycalc:local
```

W tym projekcie testy są wykonywane w CI. Sam start kontenera uruchamia aplikację, a nie zestaw testów.

## Jenkins

Repozytorium zawiera `Jenkinsfile`. Utwórz w Jenkins job typu **Pipeline**, wskaż repozytorium Git i wybierz **Pipeline script from SCM** z plikiem `Jenkinsfile`.

Wymagane są odpowiednie pluginy, co najmniej Pipeline. Jeżeli pipeline używa `docker.image(...).inside { ... }`, agent musi mieć dostęp do Docker daemon oraz zainstalowany i skonfigurowany Docker Pipeline plugin.

Przykładowy przebieg pracy:

1. Jenkins pobiera repozytorium.
2. Przygotowuje środowisko wykonawcze.
3. Instaluje zależności.
4. Uruchamia testy.
5. Raportuje wynik buildu.

### Przydatne polecenia Docker przy debugowaniu agenta

```bash
docker ps
docker version
docker info
```

Jeśli Jenkins działa w kontenerze, samo zainstalowanie klienta Docker w kontenerze nie wystarcza — agent musi mieć dostęp do działającego Docker daemon. Dostęp do `/var/run/docker.sock` daje kontenerowi bardzo szerokie uprawnienia, więc używaj go wyłącznie w zaufanym środowisku szkoleniowym.

## Czyszczenie środowiska

### Dezaktywacja i usunięcie środowiska Python

Najpierw:

```bash
deactivate
```

Następnie w katalogu repozytorium:

```bash
rm -rf .venv
```

Ponowne utworzenie środowiska:

```bash
python3 -m venv .venv
source .venv/bin/activate
python -m pip install -r requirements.txt
```

### Usunięcie cache testów i plików tymczasowych

```bash
rm -rf .pytest_cache
find . -type d -name __pycache__ -prune -exec rm -rf {} +
```

### Twarde czyszczenie lokalnego środowiska

Poniższe polecenia usuwają środowisko wirtualne, cache pytest i cache bytecode:

```bash
deactivate 2>/dev/null || true
rm -rf .venv .pytest_cache
find . -type d -name __pycache__ -prune -exec rm -rf {} +
```

Następnie odtwórz środowisko:

```bash
python3 -m venv .venv
source .venv/bin/activate
python -m pip install --upgrade pip
python -m pip install -r requirements.txt
python -m pytest -q
```

### Przywrócenie repozytorium do stanu Git (UWAGA)

Usuwa wszystkie niezacommitowane zmiany i pliki nieśledzone:

```bash
git reset --hard HEAD
git clean -fd
```

Nie dodawaj `-x` do `git clean`, jeśli chcesz zachować pliki ignorowane przez Git, np. lokalne środowisko `.venv`.

## Rozwiązywanie problemów

### `ModuleNotFoundError: No module named 'tinycalc'`

Uruchamiaj aplikację z katalogu głównego repozytorium:

```bash
python -m tinycalc
```

Sprawdź też, czy środowisko wirtualne jest aktywne i zależności są zainstalowane.

### `pytest: command not found`

Uruchamiaj pytest przez interpreter:

```bash
python -m pytest -q
```

Jeżeli modułu nie ma:

```bash
python -m pip install -r requirements.txt
```

### Docker: daemon niedostępny

```bash
docker version
docker info
```

Jeżeli część Server w `docker version` nie działa, uruchom Docker Engine i sprawdź uprawnienia użytkownika.

### Jenkins: pipeline nie może uruchomić Dockera

Sprawdź dostęp do Docker daemon z agenta Jenkins. Samo zainstalowanie `docker` CLI nie oznacza, że daemon jest osiągalny.

## Propozycje ćwiczeń

1. Dodaj test dla funkcji `subtract`.
2. Dodaj harmonogram `schedule` do workflow GitHub Actions.
3. Dodaj macierz testów dla Python 3.11 i 3.12.
4. Dodaj osobny job `lint` i zależność `needs`.
5. Dodaj etap `Lint` w Jenkinsfile.
6. Buduj obraz Docker z tagiem zawierającym numer buildu.
7. Dodaj publikowanie obrazu do GHCR (wymaga sekretów i konfiguracji uprawnień).

## Bezpieczeństwo

- Nie zapisuj tokenów, haseł ani kluczy w repozytorium.
- Używaj minimalnych uprawnień `GITHUB_TOKEN`.
- Nie udostępniaj sekretów kodowi z niezaufanych forków.
- W rzeczywistych projektach przypinaj zewnętrzne GitHub Actions do pełnych SHA i aktualizuj je świadomie.
