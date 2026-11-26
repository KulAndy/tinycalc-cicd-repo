"""Command-line entry point for tinycalc."""

from . import add, divide


def main() -> None:
    print(f"2 + 3 = {add(2, 3)}")
    print(f"8 / 2 = {divide(8, 2)}")


if __name__ == "__main__":
    main()
