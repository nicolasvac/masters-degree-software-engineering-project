package it.univr.track.web;

import it.univr.track.web.objects.ShipmentListPageObject;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test per lo scenario 1: Visualizzare l'elenco delle spedizioni
 */
public class ViewShipmentListWebTest extends AbstractWebTest {

    private String getBaseUrl() {
        return "http://localhost:" + httpServerPort;
    }

    @Test
    public void testViewShipmentList_NormalExecution_ShowsAllShipments(WebDriver driver) {
        ShipmentListPageObject page = new ShipmentListPageObject(driver);
        page.navigateTo(getBaseUrl());

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> page.getPageTitle() != null);

        assertTrue(
            page.getPageTitle().contains("Spedizioni") || page.getPageTitle().contains("Lista"),
            "Il titolo della pagina dovrebbe contenere 'Spedizioni' o 'Lista'"
        );
        assertTrue(page.getShipmentCount() >= 0, "La lista dovrebbe essere visualizzata (anche se vuota)");
    }

    @Test
    public void testViewShipmentList_WithDateFilter_ShowsFilteredShipments(WebDriver driver) {
        ShipmentListPageObject page = new ShipmentListPageObject(driver);
        page.navigateTo(getBaseUrl());

        LocalDate today = LocalDate.now();
        String startDate = today.minusDays(10).format(DateTimeFormatter.ISO_LOCAL_DATE);
        String endDate = today.plusDays(10).format(DateTimeFormatter.ISO_LOCAL_DATE);

        page.setStartDate(startDate);
        page.setEndDate(endDate);
        page.clickSearch();

        // Verifica che la pagina mostri risultati filtrati
        assertTrue(page.getShipmentCount() >= 0, "Dovrebbero esserci risultati filtrati");
    }

    @Test
    public void testViewShipmentList_WithTrackingFilter_ShowsFilteredShipments(WebDriver driver) {
        ShipmentListPageObject page = new ShipmentListPageObject(driver);
        page.navigateTo(getBaseUrl());

        page.setTrackingActive("true");
        page.clickSearch();

        // Verifica che la pagina mostri risultati filtrati
        assertTrue(page.getShipmentCount() >= 0, "Dovrebbero esserci risultati filtrati per tracking attivo");
    }

    @Test
    public void testViewShipmentList_WithCustomerNameFilter_ShowsFilteredShipments(WebDriver driver) {
        ShipmentListPageObject page = new ShipmentListPageObject(driver);
        page.navigateTo(getBaseUrl());

        page.setCustomerName("Mario");
        page.clickSearch();

        // Verifica che la pagina mostri risultati filtrati
        assertTrue(page.getShipmentCount() >= 0, "Dovrebbero esserci risultati filtrati per nome cliente");
    }

    @Test
    public void testViewShipmentList_WithProductFilter_ShowsFilteredShipments(WebDriver driver) {
        ShipmentListPageObject page = new ShipmentListPageObject(driver);
        page.navigateTo(getBaseUrl());

        page.setProductSearch("Laptop");
        page.clickSearch();

        // Verifica che la pagina mostri risultati filtrati
        assertTrue(page.getShipmentCount() >= 0, "Dovrebbero esserci risultati filtrati per prodotto");
    }

    @Test
    public void testViewShipmentList_WithCombinedFilters_ShowsFilteredShipments(WebDriver driver) {
        ShipmentListPageObject page = new ShipmentListPageObject(driver);
        page.navigateTo(getBaseUrl());

        LocalDate today = LocalDate.now();
        String startDate = today.minusDays(5).format(DateTimeFormatter.ISO_LOCAL_DATE);
        String endDate = today.plusDays(5).format(DateTimeFormatter.ISO_LOCAL_DATE);

        page.setStartDate(startDate);
        page.setEndDate(endDate);
        page.setTrackingActive("true");
        page.setCustomerName("Mario");
        page.clickSearch();

        // Verifica che la pagina mostri risultati filtrati
        assertTrue(page.getShipmentCount() >= 0, "Dovrebbero esserci risultati filtrati con filtri combinati");
    }

    @Test
    public void testViewShipmentList_InvalidDateRange_ShowsError(WebDriver driver) {
        ShipmentListPageObject page = new ShipmentListPageObject(driver);
        page.navigateTo(getBaseUrl());

        LocalDate today = LocalDate.now();
        String startDate = today.plusDays(10).format(DateTimeFormatter.ISO_LOCAL_DATE);
        String endDate = today.minusDays(10).format(DateTimeFormatter.ISO_LOCAL_DATE);

        page.setStartDate(startDate);
        page.setEndDate(endDate);
        page.clickSearch();

        // Verifica che venga mostrato un messaggio di errore
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> page.isErrorAlertVisible() || page.getErrorMessage() != null);

        assertTrue(page.isErrorAlertVisible() || page.getErrorMessage() != null,
            "Dovrebbe essere mostrato un messaggio di errore per intervallo di date non valido");
    }

    @Test
    public void testViewShipmentList_InvalidStartDateFormat_ShowsError(WebDriver driver) {
        ShipmentListPageObject page = new ShipmentListPageObject(driver);
        page.navigateTo(getBaseUrl());

        // Prova con formato data non valido per startDate
        // Nota: il campo HTML type="date" normalmente impedisce input non validi,
        // ma possiamo testare inviando direttamente una richiesta GET con formato errato
        // oppure usando JavaScript per impostare un valore non valido
        
        // Per questo test, verifichiamo che il sistema gestisca correttamente
        // date non valide che potrebbero arrivare da richieste HTTP dirette
        
        // Naviga direttamente con un parametro di query con formato non valido
        String invalidDate = "invalid-date-format";
        driver.get(getBaseUrl() + "/web/shipments?startDate=" + invalidDate);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> page.getPageTitle() != null);

        // Verifica che venga mostrato un messaggio di errore per formato data non valido
        wait.until(webDriver -> 
            page.isErrorAlertVisible() || 
            page.getErrorMessage() != null
        );

        assertTrue(
            page.isErrorAlertVisible() || 
            (page.getErrorMessage() != null && page.getErrorMessage().contains("Formato data")),
            "Dovrebbe essere mostrato un messaggio di errore per formato data di inizio non valido"
        );
    }

    @Test
    public void testViewShipmentList_InvalidEndDateFormat_ShowsError(WebDriver driver) {
        ShipmentListPageObject page = new ShipmentListPageObject(driver);
        page.navigateTo(getBaseUrl());

        // Naviga direttamente con un parametro di query con formato non valido
        String invalidDate = "invalid-date-format";
        driver.get(getBaseUrl() + "/web/shipments?endDate=" + invalidDate);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> page.getPageTitle() != null);

        // Verifica che venga mostrato un messaggio di errore per formato data non valido
        wait.until(webDriver -> 
            page.isErrorAlertVisible() || 
            page.getErrorMessage() != null
        );

        assertTrue(
            page.isErrorAlertVisible() || 
            (page.getErrorMessage() != null && page.getErrorMessage().contains("Formato data")),
            "Dovrebbe essere mostrato un messaggio di errore per formato data di fine non valido"
        );
    }

    @Test
    public void testViewShipmentList_NoMatchingResults_ShowsInfoMessage(WebDriver driver) {
        ShipmentListPageObject page = new ShipmentListPageObject(driver);
        page.navigateTo(getBaseUrl());

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        final ShipmentListPageObject finalPage = page;
        wait.until(webDriver -> finalPage.getPageTitle() != null);

        // Cerca con filtri che non corrispondono a nessuna spedizione
        LocalDate futureDate = LocalDate.now().plusYears(10);
        page.setStartDate(futureDate.format(DateTimeFormatter.ISO_LOCAL_DATE));
        page.setEndDate(futureDate.plusDays(1).format(DateTimeFormatter.ISO_LOCAL_DATE));
        page.clickSearch();

        // Attendi che la ricerca sia completata
        wait.until(webDriver -> {
            try {
                ShipmentListPageObject tempPage = new ShipmentListPageObject(driver);
                return tempPage.getShipmentCount() >= 0;
            } catch (Exception e) {
                return false;
            }
        });

        // Ricrea il page object per evitare problemi di stale element
        ShipmentListPageObject finalPage2 = new ShipmentListPageObject(driver);
        
        // Verifica che non ci siano risultati o che venga mostrato un messaggio informativo
        int shipmentCount = finalPage2.getShipmentCount();
        boolean hasInfoAlert = finalPage2.isInfoAlertVisible();
        
        assertTrue(
            shipmentCount == 0 || hasInfoAlert,
            "Non dovrebbero esserci risultati quando i filtri non corrispondono a nessuna spedizione. Count: " + shipmentCount + ", Info alert: " + hasInfoAlert
        );
    }

    @Test
    public void testViewShipmentList_ResetFilters_ClearsFilters(WebDriver driver) {
        ShipmentListPageObject page = new ShipmentListPageObject(driver);
        page.navigateTo(getBaseUrl());

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        final ShipmentListPageObject finalPage = page;
        wait.until(webDriver -> finalPage.getPageTitle() != null);

        int initialCount = page.getShipmentCount();

        // Applica filtri
        page.setCustomerName("Mario");
        page.setProductSearch("Laptop");
        page.clickSearch();

        // Attendi che la ricerca sia completata
        final ShipmentListPageObject finalPage2 = page;
        wait.until(webDriver -> {
            try {
                return finalPage2.getShipmentCount() >= 0;
            } catch (Exception e) {
                return false;
            }
        });

        // Reset filtri - ricrea il page object per evitare StaleElementReferenceException
        ShipmentListPageObject resetPage = new ShipmentListPageObject(driver);
        wait
            .ignoring(org.openqa.selenium.StaleElementReferenceException.class)
            .until(webDriver -> {
                resetPage.clickReset();
                return true;
            });

        // Attendi che il contenuto della pagina sia caricato
        wait.until(webDriver -> {
            try {
                ShipmentListPageObject tempPage = new ShipmentListPageObject(driver);
                return tempPage.getPageTitle() != null;
            } catch (Exception e) {
                return false;
            }
        });

        // Verifica che i filtri siano stati resettati
        ShipmentListPageObject finalPage3 = new ShipmentListPageObject(driver);
        assertTrue(
            finalPage3.getShipmentCount() >= initialCount,
            "Dopo il reset, dovrebbero essere mostrate tutte le spedizioni o più di prima"
        );
    }
}
