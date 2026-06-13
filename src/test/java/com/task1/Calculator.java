package com.task1;

public class Calculator {
	public int add(int a, int b) {
		return a + b;
	}

	public int subtract(int a, int b) {
		return a - b;
	}

	public int multiply(int a, int b) {
		return a * b;
	}

	public int divide(int a, int b) {
		if (b == 0)
			throw new ArithmeticException("Divide by zero");
		return a / b;
	}

	public double sqrt(double a) {
		if (a < 0)
			throw new IllegalArgumentException("Negative sqrt");
		return Math.sqrt(a);
	}
}