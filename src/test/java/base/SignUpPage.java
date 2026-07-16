package base;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.ExcelUtility;

public class SignUpPage {
    WebDriver driver;


    public SignUpPage(WebDriver driver){
        this.driver = driver;

        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//div[text()='Sign up with email']")
    WebElement signUp;

    @FindBy(xpath = "//input[@id='profile-name']")
    WebElement name;

    @FindBy(xpath = "//div[@class='q-box qu-px--medium qu-pt--small qu-pb--medium']//input[@id='email']")
    WebElement emailID;

    @FindBy(xpath = "/html/body/div[2]/div/div[2]/div/div/div/div/div[2]/div/div[2]/div[1]/div/div[1]/div[2]/div[3]/div")
    WebElement errorMessage;




    public void clickSignUp() {

        signUp.click();
    }






    public void setName(String profileName) {
        name.sendKeys(profileName);	}

    public void setInvalidEmail(String invalidEmail) {

        emailID.sendKeys(invalidEmail);
    }


    public String getErrorMessage() {
        String error = errorMessage.getText();
        String result;
        String sheet = "dataSheet";
        String path = "src/test/resources/testData.xlsx";
        try {
            if (!error.isEmpty()) {
                System.out.println("Verified. Error Message Present!");
                result = "Pass. Verified. Error Message Present!";

            } else {
                System.out.println("No error message found.");
                result = "Fail. No error message found.";

            }
            ExcelUtility.setCellData(path, sheet, 1, 12, error);
            ExcelUtility.setCellData(path, sheet, 1, 13, result);
        } catch (IOException e) {
            System.out.println("Error writing error message to Excel: " + e.getMessage());
        }

        return error;
    }

}
