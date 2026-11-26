import pytest

from tinycalc import add, divide


def test_add_returns_sum():
    assert add(2, 3) == 5


def test_divide_returns_quotient():
    assert divide(8, 2) == 4


def test_divide_by_zero_raises_value_error():
    with pytest.raises(ValueError, match="division by zero"):
        divide(1, 0)
