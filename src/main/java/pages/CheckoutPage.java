package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CheckoutPage {

    private final WebDriver driver;
    private final WaitUtils waitUtils;

    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By postalCodeField = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By finishButton = By.id("finish");
    private final By completeHeader = By.className("complete-header");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void fillCheckoutInfo(String firstName, String lastName, String postalCode) {
        waitUtils.waitForVisible(firstNameField).sendKeys(firstName);
        waitUtils.waitForVisible(lastNameField).sendKeys(lastName);
        waitUtils.waitForVisible(postalCodeField).sendKeys(postalCode);
    }

    public void clickContinue() {
        waitUtils.waitForClickable(continueButton).click();
    }

    public void clickFinish() {
        waitUtils.waitForClickable(finishButton).click();
    }

    public String getCompletionMessage() {
        return waitUtils.waitForVisible(completeHeader).getText();
    }

    public boolean isErrorDisplayed() {
        try {
            return waitUtils.waitForVisible(errorMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessage() {
        return waitUtils.waitForVisible(errorMessage).getText();
    }
}
