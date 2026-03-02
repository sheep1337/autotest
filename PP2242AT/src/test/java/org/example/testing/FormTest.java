package org.example.testing;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.TmsLink;
import io.qameta.allure.Step;
import org.example.pom.FormPom;
import org.example.utils.Driver;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FormTest {
    private static final Logger logger = LogManager.getLogger(FormTest.class);
    public static WebDriver driver;
    public static String Url="https://demoqa.com/";
    public static String FIRST_NAME="Yuri";
    public static String LAST_NAME="Andreiciuc";
    public static String EMAIL="email@example.com";
    public static String GENDER ="Male";
    public static String NUMBER = "068333666";
    public static String SUB = "informatica";
    public static String HOBBIES = "Music";
    public static String CURRENT_ADDRESS = "123 Test Street";
    public static String STATE = "NCR";
    public static String CITY = "Delhi";





    @BeforeMethod
    public void beforeMethod(){
        driver = Driver.getAutoLocalDriver();
        driver.manage().window().maximize();

    }
    @Epic("Web Forms Testing")
    @Feature("Practice Form")
    @Story("User Registration Form")
    @Test(description = "Test student form submission")
    @Description("Test the complete student registration form including personal details, contact information, and location")
    @TmsLink("FORM-001")
    public void  studentFormTest(){
        logger.info("Start Test");
        
        driver.get(Url);
        FormPom formPom = new FormPom(driver);
        
        navigateToForms(formPom);
        openPracticeForm(formPom);
        fillPersonalDetails(formPom);
        setDateOfBirth(formPom);
        fillSubjectsAndHobbies(formPom);
        fillLocationDetails(formPom);

        System.out.println("Finish Test");
        logger.info("Form submitted");
    }

    @Step("Navigate to Forms section")
    public void navigateToForms(FormPom formPom) {
        formPom.pause(1000);
        formPom.clickForms();
        formPom.takeScreenshot();
    }

    @Step("Open Practice Form")
    public void openPracticeForm(FormPom formPom) {
        formPom.pause(1000);
        formPom.clickPracticeForm();
        formPom.takeScreenshot();
    }

    @Step("Fill personal details")
    public void fillPersonalDetails(FormPom formPom) {
        formPom.setFirstName(FIRST_NAME);
        formPom.setLastName(LAST_NAME);
        formPom.setEmail(EMAIL);
        formPom.setGender(GENDER);
        formPom.setNumber(NUMBER);
        formPom.takeScreenshot();
    }

    @Step("Set date of birth")
    public void setDateOfBirth(FormPom formPom) {
        formPom.setDateOfBirth("11", "July", "2006");
        formPom.takeScreenshot();
    }

    @Step("Fill subjects and hobbies")
    public void fillSubjectsAndHobbies(FormPom formPom) {
        formPom.setSubject(SUB);
        formPom.setHobbies(HOBBIES);
        formPom.takeScreenshot();
    }

    @Step("Fill location details")
    public void fillLocationDetails(FormPom formPom) {
        formPom.setCurrentAddress(CURRENT_ADDRESS);
        formPom.setState(STATE);
        formPom.setCity(CITY);
        formPom.takeScreenshot();
    }

    @AfterMethod
    public void afterMethod(){
        driver.quit();
    }
}
