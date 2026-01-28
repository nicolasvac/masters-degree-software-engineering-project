package it.univr.track.web.objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class ShipmentDetailPageObject extends AbstractPageObject {

    @FindBy(tagName = "h1")
    private WebElement pageTitle;

    @FindBy(className = "alert-success")
    private WebElement successAlert;

    @FindBy(className = "alert-error")
    private WebElement errorAlert;

    @FindBy(xpath = "//div[contains(@class, 'info-section')]//div[contains(@class, 'info-row')]")
    private List<WebElement> infoRows;

    @FindBy(xpath = "//a[text()='Alloca Device']")
    private WebElement allocateDeviceButton;

    @FindBy(xpath = "//button[contains(text(), 'Marca come Consegnata')]")
    private WebElement markAsDeliveredButton;

    @FindBy(linkText = "Torna alla Lista")
    private WebElement backToListButton;

    @FindBy(xpath = "//button[contains(text(), 'Elimina')]")
    private WebElement deleteButton;

    @FindBy(xpath = "//a[contains(text(), 'Cambia Device')]")
    private WebElement changeDeviceButton;

    @FindBy(xpath = "//button[contains(text(), 'Rimuovi Device')]")
    private WebElement removeDeviceButton;

    @FindBy(xpath = "//table//tr[position()>1]")
    private List<WebElement> productRows;

    public ShipmentDetailPageObject(WebDriver webDriver) {
        super(webDriver);
    }

    public void navigateTo(String baseUrl, Long shipmentId) {
        webDriver.get(baseUrl + "/web/shipment/" + shipmentId);
    }

    public String getPageTitle() {
        return pageTitle.getText();
    }

    public String getShipmentId() {
        return getInfoValue("ID:");
    }

    public String getCustomerName() {
        return getInfoValue("Cliente:");
    }

    public String getDestinationAddress() {
        return getInfoValue("Indirizzo di Destinazione:");
    }

    public String getStatus() {
        return getInfoValue("Stato:");
    }

    public String getTrackingStatus() {
        return getInfoValue("Stato Tracking:");
    }

    public String getScheduledDate() {
        return getInfoValue("Data Prevista:");
    }

    public String getDeliveryDate() {
        try {
            return getInfoValue("Data Consegna:");
        } catch (Exception e) {
            return null;
        }
    }

    public String getDeviceInfo() {
        try {
            return getInfoValue("Device Associato:");
        } catch (Exception e) {
            return null;
        }
    }

    private String getInfoValue(String label) {
        for (WebElement row : infoRows) {
            try {
                WebElement labelElement = row.findElement(By.className("info-label"));
                if (labelElement.getText().contains(label)) {
                    WebElement valueElement = row.findElement(By.className("info-value"));
                    return valueElement.getText();
                }
            } catch (Exception e) {
                // Continua la ricerca
            }
        }
        return null;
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

    public void clickAllocateDevice() {
        allocateDeviceButton.click();
    }

    public void clickMarkAsDelivered() {
        markAsDeliveredButton.click();
    }

    public void clickBackToList() {
        backToListButton.click();
    }

    public void clickDelete() {
        deleteButton.click();
    }

    public void clickChangeDevice() {
        changeDeviceButton.click();
    }

    public void clickRemoveDevice() {
        removeDeviceButton.click();
    }

    public boolean isAllocateDeviceButtonVisible() {
        try {
            // Cerca l'elemento dinamicamente invece di usare @FindBy per evitare problemi quando l'elemento non esiste
            java.util.List<org.openqa.selenium.WebElement> elements = webDriver.findElements(By.xpath("//a[text()='Alloca Device']"));
            return !elements.isEmpty() && elements.get(0).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isMarkAsDeliveredButtonVisible() {
        try {
            return markAsDeliveredButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isDeleteButtonVisible() {
        try {
            return deleteButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isChangeDeviceButtonVisible() {
        try {
            // Cerca l'elemento dinamicamente invece di usare @FindBy per evitare problemi quando l'elemento non esiste
            java.util.List<org.openqa.selenium.WebElement> elements = webDriver.findElements(By.xpath("//a[contains(text(), 'Cambia Device')]"));
            return !elements.isEmpty() && elements.get(0).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public int getProductCount() {
        return productRows.size();
    }

    public void acceptAlert() {
        webDriver.switchTo().alert().accept();
    }

    public void dismissAlert() {
        webDriver.switchTo().alert().dismiss();
    }
}
