package com.task4.question2;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RetryTestCases {
	private static int test3Attempt = 0;

	@Test(retryAnalyzer = RetryAnalyzer.class)
	public void test1() {
		System.out.println("Test 1: Should Pass");
		Assert.assertTrue(true);
	}

	@Test(retryAnalyzer = RetryAnalyzer.class)
	public void test2() {
		System.out.println("Test 2: Should Fail");
		Assert.fail("Intentional failure for Test 2");
	}

	@Test(retryAnalyzer = RetryAnalyzer.class)
	public void test3() {
		test3Attempt++;
		System.out.println("Test 3: Attempt " + test3Attempt);
		if (test3Attempt == 1) {
			Assert.fail("Failing Test 3 on first attempt");
		} else {
			Assert.assertTrue(true, "Passing Test 3 on retry");
		}
	}
}
