package it.univr.track.web.objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class ShipmentAllocatePageObject extends AbstractPageObject {

    @FindBy(tagName = "h1")
    private WebElement pageTitle;

    @FindBy(id = "deviceId")
    private WebElement deviceSelect;

    @FindBy(xpath = "//button[text()='Alloca Device']")
    private WebElement allocateButton;

    @FindBy(linkText = "Annulla")
    private WebElement cancelButton;

    @FindBy(linkText = "Torna ai Dettagli")
    private WebElement backToDetailsButton;

    @FindBy(className = "alert-success")
    private WebElement successAlert;

    @FindBy(className = "alert-error")
    private WebElement errorAlert;

    @FindBy(className = "alert-info")
    private WebElement infoAlert;

    public ShipmentAllocatePageObject(WebDriver webDriver) {
        super(webDriver);
    }

    public void navigateTo(String baseUrl, Long shipmentId) {
        webDriver.get(baseUrl + "/web/shipment/" + shipmentId + "/allocate");
    }

    public String getPageTitle() {
        return pageTitle.getText();
    }

    public void selectDevice(Long deviceId) {
        Select select = new Select(deviceSelect);
        select.selectByValue(deviceId.toString());
    }

    public void clickAllocate() {
        allocateButton.click();
    }

    public void clickCancel() {
        cancelButton.click();
    }

    public void clickBackToDetails() {
        backToDetailsButton.click();
    }

    public boolean isSuccessAlertVisible() {
        try {
            return successAlert.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getSuccessMessage() {
        try {
            return successAlert.getText();
        } catch (Exception e) {
            return null;
        }
    }

    public boolean isErrorAlertVisible() {
        try {
            return errorAlert.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessage() {
        try {
            return errorAlert.getText();
        } catch (Exception e) {
            return null;
        }
    }

    public boolean isInfoAlertVisible() {
        try {
            return infoAlert.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getInfoMessage() {
        try {
            return infoAlert.getText();
        } catch (Exception e) {
            return null;
        }
    }

    public int getAvailableDeviceCount() {
        Select select = new Select(deviceSelect);
        return select.getOptions().size() - 1; // Esclude l'opzione vuota di default
    }

    public boolean hasAvailableDevices() {
        return getAvailableDeviceCount() > 0;
    }
}
