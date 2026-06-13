package com.task1;

import java.util.Collections;

import org.testng.TestNG;

public class CustomTestRunner { 
	public static void main(String[] args) {
    TestNG testng = new TestNG();
    testng.setTestSuites(Collections.singletonList("testngcustom.xml"));
    testng.run();
}
}