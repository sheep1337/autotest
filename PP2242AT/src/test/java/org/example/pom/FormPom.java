package org.example.pom;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.qameta.allure.Attachment;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class FormPom {
    public static WebDriver driver;

    @FindBy(xpath = "//*[text()='Forms']")
    WebElement form;
    
    @FindBy(xpath = "//*[text()='Practice Form']")
    WebElement practiceForm;


    @FindBy(id = "firstName")
    WebElement firstName;
    @FindBy(id  = "lastName")
    WebElement lastName;
    @FindBy(id = "userEmail")
    WebElement userEmail;

    @FindBy(id = "userNumber")
    WebElement userNumber;

    @FindBy(id = "dateOfBirthInput")
    WebElement dateOfBirthInput;
    @FindBy(className = "react-datepicker__month-select")
    WebElement monthSelect;
    @FindBy(className = "react-datepicker__year-select")
    WebElement yearSelect;


    @FindBy(id ="subjectsInput")
    WebElement subjectsInput;

    @FindBy(id = "currentAddress")
    WebElement currentAddress;

    @FindBy(id = "state")
    WebElement stateDropdown;
    
    @FindBy(id = "city")
    WebElement cityDropdown;

    

    public FormPom(WebDriver driverParam) {
        driver = driverParam;
        PageFactory.initElements(driverParam, this);
    }

    public void setGender(String genderParam) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement gender = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id='genterWrapper']//label[text()='" + genderParam + "']")
        ));
        gender.click();
    }

    public void setHobbies(String hobbiesParam){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement hobbies = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id='hobbiesWrapper']//label[text()='" + hobbiesParam + "']")
        ));
        hobbies.click();
    }

    
    public void setFirstName(String firstNameParam){
        firstName.clear();
        firstName.sendKeys(firstNameParam);
    }


    public void setLastName(String lastNameParam){
        lastName.clear();
        lastName.sendKeys(lastNameParam);
    }

    public void setEmail(String emailParam){
        userEmail.clear();
        userEmail.sendKeys(emailParam);
    }

    public void setNumber(String numberParam){
        userNumber.clear();
        userNumber.sendKeys(numberParam);
    }

    public void setDateOfBirth(String day, String month, String year) {

        dateOfBirthInput.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("react-datepicker")));

        Select yearDropdown = new Select(yearSelect);
        yearDropdown.selectByVisibleText(year);

        Select monthDropdown = new Select(monthSelect);
        monthDropdown.selectByVisibleText(month);

        driver.findElement(By.xpath(
                "//div[contains(@class,'react-datepicker__day') and text()='" + day + "']"
        )).click();
    }

    public void setSubject(String subjectParam){
        subjectsInput.clear();
        subjectsInput.sendKeys(subjectParam);
    }

    public void setState(String stateParam) {
        stateDropdown.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement stateOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(@class,'css-1wa3eu0-placeholder') and text()='" + stateParam + "'] | //div[contains(@class,'css-1uccc91-singleValue') and text()='" + stateParam + "'] | //div[text()='" + stateParam + "']")
        ));
        stateOption.click();
    }

    public void setCity(String cityParam) {
        cityDropdown.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement cityOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(@class,'css-1wa3eu0-placeholder') and text()='" + cityParam + "'] | //div[contains(@class,'css-1uccc91-singleValue') and text()='" + cityParam + "'] | //div[text()='" + cityParam + "']")
        ));
        cityOption.click();
    }

    public void setCurrentAddress(String addressParam) {
        currentAddress.clear();
        currentAddress.sendKeys(addressParam);
    }


    public void clickPracticeForm(){
        practiceForm.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstName")));
    }

    public void clickForms() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement clickableForm = wait.until(ExpectedConditions.elementToBeClickable(form));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", clickableForm);

        try {
            clickableForm.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", clickableForm);
        }
    }

    public void pause(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Attachment(value = "Screenshot", type = "image/png")
    public byte[] takeScreenshot() {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    public void saveScreenshot(String fileName) {
        try {
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destination = new File("target/screenshots/" + fileName + ".png");
            FileUtils.copyFile(screenshot, destination);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
