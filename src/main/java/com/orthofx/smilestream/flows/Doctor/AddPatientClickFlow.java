package com.orthofx.smilestream.flows.Doctor;

import org.openqa.selenium.WebDriver;

import com.orthofx.smilestream.base.BaseTest;
import com.orthofx.smilestream.pages.doctor.PatientListingPage;

import utils.ExcelUtils;

public class AddPatientClickFlow extends BaseTest{
	
	private WebDriver driver;
    private ExcelUtils excel;
    private String excelPath;

    // Use a constructor to "receive" the data
    public AddPatientClickFlow(WebDriver driver, ExcelUtils excel, String excelPath) {
        this.driver = driver;
        this.excel = excel;
        this.excelPath = excelPath;
    }
	
	
	
	public void clickAddPatient() throws Exception {
		LoginFlow lf = new LoginFlow(driver, excel, excelPath);

		lf.login(2);
		PatientListingPage pl = new PatientListingPage(driver);
		Thread.sleep(10000);
		pl.addPatientIsVisible();
		pl.clickAddPatient();
		pl.firstNameTestVisible();

	}
}
