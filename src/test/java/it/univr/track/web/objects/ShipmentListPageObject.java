package it.univr.track.web.objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class ShipmentListPageObject extends AbstractPageObject {

    @FindBy(tagName = "h1")
    private WebElement pageTitle;

    @FindBy(linkText = "+ Nuova Spedizione")
    private WebElement newShipmentButton;

    @FindBy(id = "startDate")
    private WebElement startDateInput;

    @FindBy(id = "endDate")
    private WebElement endDateInput;

    @FindBy(id = "trackingActive")
    private WebElement trackingActiveSelect;

    @FindBy(id = "deviceId")
    private WebElement deviceIdSelect;

    @FindBy(id = "customerName")
    private WebElement customerNameInput;

    @FindBy(id = "productSearch")
    private WebElement productSearchInput;

    @FindBy(xpath = "//button[text()='Cerca']")
    private WebElement searchButton;

    @FindBy(linkText = "Reset")
    private WebElement resetButton;

    @FindBy(className = "alert-success")
    private WebElement successAlert;

    @FindBy(className = "alert-error")
    private WebElement errorAlert;

    @FindBy(className = "alert-info")
    private WebElement infoAlert;

    @FindBy(xpath = "//table//tr[position()>1]")
    private List<WebElement> shipmentRows;

    @FindBy(xpath = "//a[text()='Dettagli']")
    private List<WebElement> detailsButtons;

    @FindBy(xpath = "//a[text()='Alloca Device']")
    private List<WebElement> allocateDeviceButtons;

    public ShipmentListPageObject(WebDriver webDriver) {
        super(webDriver);
    }

    public void navigateTo(String baseUrl) {
        webDriver.get(baseUrl + "/web/shipments");
    }

    public String getPageTitle() {
        return pageTitle.getText();
    }

    public void clickNewShipment() {
        newShipmentButton.click();
    }

    public void setStartDate(String date) {
        startDateInput.clear();
        startDateInput.sendKeys(date);
        // Verifica che la data sia stata inserita correttamente
        // Per i campi type="date", a volte è necessario usare JavaScript
        try {
            org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) webDriver;
            js.executeScript("arguments[0].value = arguments[1];", startDateInput, date);
        } catch (Exception e) {
            // Se JavaScript fallisce, usa il metodo normale
            startDateInput.clear();
            startDateInput.sendKeys(date);
        }
    }

    public void setEndDate(String date) {
        endDateInput.clear();
        endDateInput.sendKeys(date);
        // Verifica che la data sia stata inserita correttamente
        // Per i campi type="date", a volte è necessario usare JavaScript
        try {
            org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) webDriver;
            js.executeScript("arguments[0].value = arguments[1];", endDateInput, date);
        } catch (Exception e) {
            // Se JavaScript fallisce, usa il metodo normale
            endDateInput.clear();
            endDateInput.sendKeys(date);
        }
    }

    public void setTrackingActive(String value) {
        Select select = new Select(trackingActiveSelect);
        select.selectByValue(value);
    }

    public void setDeviceId(String deviceId) {
        Select select = new Select(deviceIdSelect);
        if (deviceId != null && !deviceId.isEmpty()) {
            select.selectByValue(deviceId);
        }
    }

    public void setCustomerName(String customerName) {
        customerNameInput.clear();
        customerNameInput.sendKeys(customerName);
    }

    public void setProductSearch(String productSearch) {
        productSearchInput.clear();
        productSearchInput.sendKeys(productSearch);
    }

    public void clickSearch() {
        searchButton.click();
    }

    public void clickReset() {
        resetButton.click();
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

    public int getShipmentCount() {
        return shipmentRows.size();
    }

    public void clickDetailsForFirstShipment() {
        if (!detailsButtons.isEmpty()) {
            detailsButtons.get(0).click();
        }
    }

    public void clickDetailsByShipmentId(Long shipmentId) {
        shipmentRows.stream()
                .filter(row -> row.getText().contains(shipmentId.toString()))
                .findFirst()
                .ifPresent(row -> {
                    try {
                        row.findElement(org.openqa.selenium.By.xpath(".//a[text()='Dettagli']")).click();
                    } catch (Exception e) {
                        // Pulsante non trovato in questa riga
                    }
                });
    }

    public boolean hasShipmentWithId(Long shipmentId) {
        String shipmentIdStr = shipmentId.toString();
        return shipmentRows.stream()
            .anyMatch(row -> {
                try {
                    org.openqa.selenium.WebElement firstColumn = row.findElement(org.openqa.selenium.By.xpath("./td[1]"));
                    return firstColumn.getText().contains(shipmentIdStr);
                } catch (Exception e) {
                    return false;
                }
            });
    }
}
