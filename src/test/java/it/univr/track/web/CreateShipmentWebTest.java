package it.univr.track.web;

import it.univr.track.web.objects.NewShipmentPageObject;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test per lo scenario 3: Creare una nuova spedizione
 */
public class CreateShipmentWebTest extends AbstractWebTest {

    private String getBaseUrl() {
        return "http://localhost:" + httpServerPort;
    }

    @Test
    public void testCreateShipment_NormalExecution_CreatesSuccessfully(WebDriver driver) {
        NewShipmentPageObject page = new NewShipmentPageObject(driver);
        page.navigateTo(getBaseUrl());

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> page.getPageTitle() != null);
        assertEquals("Nuova Spedizione", page.getPageTitle());

        // Compila il form
        page.selectCustomer(1L);
        page.setDestinationAddress("Via Test 123, 20100 Milano");
        
        // Imposta la data e verifica che sia stata inserita correttamente
        String dateValue = LocalDate.now().plusDays(5).format(DateTimeFormatter.ISO_LOCAL_DATE);
        page.setScheduledDate(dateValue);
        // Attendi un momento per assicurarsi che la data sia stata inserita
        wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(webDriver -> {
            String actualValue = page.getScheduledDateValue();
            return actualValue != null && !actualValue.isEmpty();
        });
        
        page.setNotes("Test di creazione spedizione");
        page.selectProduct(0, 1L);
        page.setQuantity(0, 2);

        String currentUrlBefore = driver.getCurrentUrl();
        page.clickCreateShipment();

        // Verifica il successo - il form dovrebbe essere inviato e reindirizzare
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(webDriver -> {
            String currentUrl = driver.getCurrentUrl();
            boolean urlChanged = !currentUrl.equals(currentUrlBefore);
            boolean isOnShipmentsPage = currentUrl.contains("/shipments");
            // Ricrea il page object per evitare stale element
            NewShipmentPageObject tempPage = new NewShipmentPageObject(driver);
            boolean hasSuccessAlert = tempPage.isSuccessAlertVisible();
            return urlChanged && (isOnShipmentsPage || hasSuccessAlert);
        });

        assertTrue(
            driver.getCurrentUrl().contains("/shipments") || page.isSuccessAlertVisible(),
            "La spedizione dovrebbe essere creata con successo"
        );
    }

    @Test
    public void testCreateShipment_WithoutCustomer_ShowsError(WebDriver driver) {
        NewShipmentPageObject page = new NewShipmentPageObject(driver);
        page.navigateTo(getBaseUrl());

        // Compila il form senza cliente (campo required)
        page.setDestinationAddress("Via Test 123, 20100 Milano");
        page.setScheduledDate(LocalDate.now().plusDays(5).format(DateTimeFormatter.ISO_LOCAL_DATE));
        page.selectProduct(0, 1L);
        page.setQuantity(0, 1);

        page.clickCreateShipment();

        // Il browser impedisce l'invio del form se il campo required non è compilato
        // Verifica che rimaniamo sulla stessa pagina
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(webDriver -> driver.getCurrentUrl() != null);

        assertTrue(
            driver.getCurrentUrl().contains("/newShipment"),
            "Il form non dovrebbe essere inviato se il cliente non è selezionato (campo required)"
        );
    }

    @Test
    public void testCreateShipment_WithoutDestinationAddress_ShowsError(WebDriver driver) {
        NewShipmentPageObject page = new NewShipmentPageObject(driver);
        page.navigateTo(getBaseUrl());

        // Compila il form senza indirizzo (campo required)
        page.selectCustomer(1L);
        page.setScheduledDate(LocalDate.now().plusDays(5).format(DateTimeFormatter.ISO_LOCAL_DATE));
        page.selectProduct(0, 1L);
        page.setQuantity(0, 1);

        page.clickCreateShipment();

        // Il browser impedisce l'invio del form se il campo required non è compilato
        // Verifica che rimaniamo sulla stessa pagina
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(webDriver -> driver.getCurrentUrl() != null);

        assertTrue(
            driver.getCurrentUrl().contains("/newShipment"),
            "Il form non dovrebbe essere inviato se l'indirizzo non è compilato (campo required)"
        );
    }

    @Test
    public void testCreateShipment_WithoutScheduledDate_ShowsError(WebDriver driver) {
        NewShipmentPageObject page = new NewShipmentPageObject(driver);
        page.navigateTo(getBaseUrl());

        // Compila il form senza data (campo required)
        page.selectCustomer(1L);
        page.setDestinationAddress("Via Test 123, 20100 Milano");
        page.selectProduct(0, 1L);
        page.setQuantity(0, 1);

        page.clickCreateShipment();

        // Il browser impedisce l'invio del form se il campo required non è compilato
        // Verifica che rimaniamo sulla stessa pagina
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(webDriver -> driver.getCurrentUrl() != null);

        assertTrue(
            driver.getCurrentUrl().contains("/newShipment"),
            "Il form non dovrebbe essere inviato se la data non è compilata (campo required)"
        );
    }

    @Test
    public void testCreateShipment_WithPastDate_ShowsError(WebDriver driver) {
        NewShipmentPageObject page = new NewShipmentPageObject(driver);
        page.navigateTo(getBaseUrl());

        // Compila il form con data nel passato
        page.selectCustomer(1L);
        page.setDestinationAddress("Via Test 123, 20100 Milano");
        page.setScheduledDate(LocalDate.now().minusDays(5).format(DateTimeFormatter.ISO_LOCAL_DATE));
        page.selectProduct(0, 1L);
        page.setQuantity(0, 1);

        page.clickCreateShipment();

        // Verifica che venga mostrato un errore
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> page.isErrorAlertVisible() || page.getErrorMessage() != null);

        assertTrue(
            page.isErrorAlertVisible() || page.getErrorMessage() != null,
            "Dovrebbe essere mostrato un messaggio di errore per data nel passato"
        );
    }

    @Test
    public void testCreateShipment_WithoutProducts_ShowsError(WebDriver driver) {
        NewShipmentPageObject page = new NewShipmentPageObject(driver);
        page.navigateTo(getBaseUrl());

        // Compila il form senza prodotti (campo required)
        page.selectCustomer(1L);
        page.setDestinationAddress("Via Test 123, 20100 Milano");
        page.setScheduledDate(LocalDate.now().plusDays(5).format(DateTimeFormatter.ISO_LOCAL_DATE));

        page.clickCreateShipment();

        // Il browser o JavaScript impedisce l'invio del form se non ci sono prodotti selezionati
        // Verifica che rimaniamo sulla stessa pagina o che venga mostrato un alert
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        try {
            // Se c'è un alert JavaScript, gestiscilo
            driver.switchTo().alert().accept();
        } catch (Exception e) {
            // Nessun alert, continua
        }
        wait.until(webDriver -> driver.getCurrentUrl() != null);

        assertTrue(
            driver.getCurrentUrl().contains("/newShipment") || page.isErrorAlertVisible(),
            "Il form non dovrebbe essere inviato se non ci sono prodotti selezionati"
        );
    }

    @Test
    public void testCreateShipment_WithMultipleProducts_CreatesSuccessfully(WebDriver driver) {
        NewShipmentPageObject page = new NewShipmentPageObject(driver);
        page.navigateTo(getBaseUrl());

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> page.getPageTitle() != null);

        // Compila il form con più prodotti
        page.selectCustomer(1L);
        page.setDestinationAddress("Via Test 123, 20100 Milano");
        
        // Imposta la data e verifica che sia stata inserita correttamente
        String dateValue = LocalDate.now().plusDays(5).format(DateTimeFormatter.ISO_LOCAL_DATE);
        page.setScheduledDate(dateValue);
        // Attendi un momento per assicurarsi che la data sia stata inserita
        wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(webDriver -> {
            String actualValue = page.getScheduledDateValue();
            return actualValue != null && !actualValue.isEmpty();
        });

        // Aggiungi primo prodotto
        page.selectProduct(0, 1L);
        page.setQuantity(0, 2);

        // Aggiungi secondo prodotto
        page.addProductRow();
        // Attendi che la nuova riga sia aggiunta
        wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(webDriver -> page.getProductRowCount() > 1);
        
        page.selectProduct(1, 2L);
        page.setQuantity(1, 1);

        String currentUrlBefore = driver.getCurrentUrl();
        page.clickCreateShipment();

        // Verifica il successo
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(webDriver -> {
            String currentUrl = driver.getCurrentUrl();
            boolean urlChanged = !currentUrl.equals(currentUrlBefore);
            boolean isOnShipmentsPage = currentUrl.contains("/shipments");
            // Ricrea il page object per evitare stale element
            NewShipmentPageObject tempPage = new NewShipmentPageObject(driver);
            boolean hasSuccessAlert = tempPage.isSuccessAlertVisible();
            return urlChanged && (isOnShipmentsPage || hasSuccessAlert);
        });

        assertTrue(
            driver.getCurrentUrl().contains("/shipments") || page.isSuccessAlertVisible(),
            "La spedizione con più prodotti dovrebbe essere creata con successo"
        );
    }

    @Test
    public void testCreateShipment_WithInvalidQuantity_ShowsError(WebDriver driver) {
        NewShipmentPageObject page = new NewShipmentPageObject(driver);
        page.navigateTo(getBaseUrl());

        // Compila il form con quantità non valida (zero o negativa)
        // Il campo ha min="1" quindi il browser impedisce valori < 1
        page.selectCustomer(1L);
        page.setDestinationAddress("Via Test 123, 20100 Milano");
        page.setScheduledDate(LocalDate.now().plusDays(5).format(DateTimeFormatter.ISO_LOCAL_DATE));
        page.selectProduct(0, 1L);
        page.setQuantity(0, 0); // Quantità non valida (min="1" nel HTML)

        page.clickCreateShipment();

        // Il browser impedisce l'invio del form se la quantità non rispetta min="1"
        // Verifica che rimaniamo sulla stessa pagina
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(webDriver -> driver.getCurrentUrl() != null);

        assertTrue(
            driver.getCurrentUrl().contains("/newShipment"),
            "Il form non dovrebbe essere inviato se la quantità non è valida (min=1)"
        );
    }

    @Test
    public void testCreateShipment_WithInvalidDateFormat_ShowsError(WebDriver driver) {
        NewShipmentPageObject page = new NewShipmentPageObject(driver);
        page.navigateTo(getBaseUrl());

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> page.getPageTitle() != null);

        // Compila il form normalmente (senza data per ora)
        page.selectCustomer(1L);
        page.setDestinationAddress("Via Test 123, 20100 Milano");
        page.selectProduct(0, 1L);
        page.setQuantity(0, 1);

        // Usa JavaScript per bypassare la validazione HTML5 del campo type="date"
        // e impostare un valore non valido
        String invalidDate = "invalid-date-format-20266-035-000";
        page.setScheduledDateWithInvalidFormat(invalidDate);
        
        // Verifica che il valore non valido sia stato impostato
        String actualValue = page.getScheduledDateValue();
        assertEquals(invalidDate, actualValue, "Il valore non valido dovrebbe essere stato impostato");

        String currentUrl = driver.getCurrentUrl();
        
        // Invia il form usando JavaScript per bypassare la validazione HTML5
        page.submitFormViaJavaScript();

        // Attendi che il form venga processato (potrebbe reindirizzare o mostrare errore)
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> {
            String newUrl = driver.getCurrentUrl();
            boolean urlChanged = !newUrl.equals(currentUrl);
            // Ricrea il page object per evitare stale element
            NewShipmentPageObject tempPage = new NewShipmentPageObject(driver);
            boolean hasError = tempPage.isErrorAlertVisible();
            String errorMsg = tempPage.getErrorMessage();
            boolean hasErrorMsg = errorMsg != null && (errorMsg.contains("Formato data") || errorMsg.contains("data non valido"));
            return urlChanged || hasError || hasErrorMsg;
        });

        // Verifica che siamo sulla pagina newShipment e che ci sia un errore
        boolean isOnNewShipmentPage = driver.getCurrentUrl().contains("/newShipment");
        // Ricrea il page object per ottenere lo stato corrente
        NewShipmentPageObject finalPage = new NewShipmentPageObject(driver);
        boolean hasError = finalPage.isErrorAlertVisible();
        String errorMsg = finalPage.getErrorMessage();
        boolean hasErrorMsg = errorMsg != null && (errorMsg.contains("Formato data") || errorMsg.contains("data non valido"));
        
        assertTrue(
            isOnNewShipmentPage && (hasError || hasErrorMsg),
            "Dovrebbe essere mostrato un messaggio di errore per formato data non valido. Error visible: " + hasError + ", Error message: " + errorMsg
        );
    }
}
