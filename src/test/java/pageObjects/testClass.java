package pageObjects;

import utilities.ExcelUtil;

public class testClass {
	
	public static void main(String[] args) {
		System.out.println("-----");
		System.out.println(ExcelUtil.readDataFromExcel("Calculators", 1, 0));
		ExcelUtil.writeDataIntoExcel("Calculators", 1, 2, "PASS");
	}

}