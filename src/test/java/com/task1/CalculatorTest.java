package com.task1;
import org.testng.Assert;
import org.testng.annotations.*;

import com.task4.question1.CustomTestListener;

@Listeners(CustomTestListener.class)
public class CalculatorTest {

	Calculator calculator;

	@BeforeClass
	public void beforeClass() {
		System.out.println("BeforeClass: Initializing Calculator");
		calculator = new Calculator();
	}

	@BeforeMethod
	public void beforeMethod() {
		System.out.println("BeforeMethod: Test starting");
	}

	@AfterMethod
	public void afterMethod() {
		System.out.println("AfterMethod: Test finished");
	}

	@AfterClass
	public void afterClass() {
		System.out.println("AfterClass: Cleaning up Calculator");
		calculator = null;
	}

	// Positive Tests (Group: "positive")
	@Test(groups = { "positive", "smoke" })
	public void testAddPositive() {
		Assert.assertEquals(calculator.add(2, 3), 5, "Addition failed");
	}

	@Test(groups = { "positive" })
	public void testSubtractPositive() {
		Assert.assertEquals(calculator.subtract(5, 3), 2, "Subtraction failed");
	}

	@Test(groups = { "positive" })
	public void testMultiplyPositive() {
		Assert.assertEquals(calculator.multiply(4, 2), 8, "Multiplication failed");
	}

	@Test(groups = { "positive" })
	public void testDividePositive() {
		Assert.assertEquals(calculator.divide(10, 2), 5, "Division failed");
	}

	@Test(groups = { "positive" })
	public void testSqrtPositive() {
		Assert.assertEquals(calculator.sqrt(16), 4.0, "Square root failed");
	}

	// Negative Tests (Group: "negative")
	@Test(groups = { "negative" }, expectedExceptions = ArithmeticException.class)
	public void testDivideByZeroNegative() {
		calculator.divide(10, 0);
	}

	@Test(groups = { "negative" }, expectedExceptions = IllegalArgumentException.class)
	public void testSqrtNegative() {
		calculator.sqrt(-1);
	}

	@Test(groups = { "negative" })
	public void testAddOverflowNegative() {
		int result = calculator.add(Integer.MAX_VALUE, 1);
		Assert.assertTrue(result < 0, "Overflow not handled");
	}

	@Test(groups = { "negative" })
	public void testSubtractUnderflowNegative() {
		int result = calculator.subtract(Integer.MIN_VALUE, 1);
		Assert.assertTrue(result > 0, "Underflow not handled");
	}

	@Test(groups = { "negative" })
	public void testMultiplyOverflowNegative() {
		int result = calculator.multiply(Integer.MAX_VALUE, 2);
		Assert.assertTrue(result < 0, "Multiplication overflow not handled");
	}

	// Parameterized Test using DataProvider
	@Test(dataProvider = "addDataProvider", groups = { "positive" })
	public void testAddParameterized(int a, int b, int expected) {
		Assert.assertEquals(calculator.add(a, b), expected, "Parameterized addition failed");
	}

	@DataProvider(name = "addDataProvider", parallel = true)
	public Object[][] addDataProvider() {
		return new Object[][] { { 1, 2, 3 }, { 0, 0, 0 }, { -1, 1, 0 }, { 100, 200, 300 }, { -5, -5, -10 } };
	}

	// Test with dependency on "smoke" group
	@Test(dependsOnGroups = { "smoke" })
	public void testDependentOnSmoke() {
		Assert.assertEquals(calculator.add(1, 1), 2, "Dependent test failed");
	}
}
