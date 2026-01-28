package it.univr.track.web.objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class NewShipmentPageObject extends AbstractPageObject {

    @FindBy(tagName = "h1")
    private WebElement pageTitle;

    @FindBy(id = "customerId")
    private WebElement customerSelect;

    @FindBy(id = "destinationAddress")
    private WebElement destinationAddressInput;

    @FindBy(id = "scheduledDate")
    private WebElement scheduledDateInput;

    @FindBy(id = "notes")
    private WebElement notesTextarea;

    @FindBy(name = "productIds")
    private List<WebElement> productSelects;

    @FindBy(name = "quantities")
    private List<WebElement> quantityInputs;

    @FindBy(xpath = "//button[text()='Crea Spedizione']")
    private WebElement createShipmentButton;

    @FindBy(linkText = "Annulla")
    private WebElement cancelButton;

    @FindBy(xpath = "//button[text()='+ Aggiungi Prodotto']")
    private WebElement addProductButton;

    @FindBy(xpath = "//button[contains(@class, 'btn-danger') and text()='Rimuovi']")
    private List<WebElement> removeProductButtons;

    @FindBy(className = "alert-success")
    private WebElement successAlert;

    @FindBy(className = "alert-error")
    private WebElement errorAlert;

    public NewShipmentPageObject(WebDriver webDriver) {
        super(webDriver);
    }

    public void navigateTo(String baseUrl) {
        webDriver.get(baseUrl + "/web/newShipment");
    }

    public String getPageTitle() {
        return pageTitle.getText();
    }

    public void selectCustomer(Long customerId) {
        Select select = new Select(customerSelect);
        select.selectByValue(customerId.toString());
    }

    public void setDestinationAddress(String address) {
        destinationAddressInput.clear();
        destinationAddressInput.sendKeys(address);
    }

    public void setScheduledDate(String date) {
        scheduledDateInput.clear();
        scheduledDateInput.sendKeys(date);
        // Verifica che la data sia stata inserita correttamente
        // Per i campi type="date", a volte è necessario usare JavaScript
        try {
            org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) webDriver;
            js.executeScript("arguments[0].value = arguments[1];", scheduledDateInput, date);
        } catch (Exception e) {
            // Se JavaScript fallisce, usa il metodo normale
            scheduledDateInput.clear();
            scheduledDateInput.sendKeys(date);
        }
    }

    public void setNotes(String notes) {
        notesTextarea.clear();
        notesTextarea.sendKeys(notes);
    }

    public void selectProduct(int index, Long productId) {
        if (index < productSelects.size()) {
            Select select = new Select(productSelects.get(index));
            select.selectByValue(productId.toString());
        }
    }

    public void setQuantity(int index, Integer quantity) {
        if (index < quantityInputs.size()) {
            quantityInputs.get(index).clear();
            quantityInputs.get(index).sendKeys(quantity.toString());
        }
    }

    public void addProductRow() {
        addProductButton.click();
    }

    public void removeProductRow(int index) {
        if (index < removeProductButtons.size()) {
            removeProductButtons.get(index).click();
        }
    }

    public void clickCreateShipment() {
        createShipmentButton.click();
    }

    public void clickCancel() {
        cancelButton.click();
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

    public int getProductRowCount() {
        return productSelects.size();
    }

    /**
     * Ottiene il valore del campo scheduledDate usando JavaScript.
     * Utile per verificare che il valore sia stato impostato correttamente.
     * 
     * @return il valore del campo scheduledDate, o null se non disponibile
     */
    public String getScheduledDateValue() {
        try {
            org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) webDriver;
            return (String) js.executeScript("return document.getElementById('scheduledDate').value;");
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Imposta un valore non valido nel campo scheduledDate bypassando la validazione HTML5.
     * Questo metodo cambia temporaneamente il tipo del campo da "date" a "text" per permettere
     * l'inserimento di un valore non valido.
     * 
     * @param invalidDate il valore non valido da impostare
     */
    public void setScheduledDateWithInvalidFormat(String invalidDate) {
        org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) webDriver;
        
        // Salva il tipo originale e cambialo temporaneamente in "text"
        js.executeScript(
            "var input = document.getElementById('scheduledDate');" +
            "input.setAttribute('data-original-type', input.type);" +
            "input.type = 'text';"
        );
        
        // Imposta il valore non valido
        js.executeScript("document.getElementById('scheduledDate').value = arguments[0];", invalidDate);
    }

    /**
     * Invia il form usando JavaScript, bypassando la validazione HTML5.
     * Utile per testare scenari con dati non validi.
     */
    public void submitFormViaJavaScript() {
        org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) webDriver;
        js.executeScript("document.getElementById('shipmentForm').submit();");
    }
}
