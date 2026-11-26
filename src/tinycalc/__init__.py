"""Tiny calculator package."""


def add(a: float, b: float) -> float:
    """Return the sum of two numbers."""
    return a + b


def divide(a: float, b: float) -> float:
    """Divide a by b; raise ValueError for division by zero."""
    if b == 0:
        raise ValueError("division by zero")
    return a / b
