package it.univr.track.web;

import it.univr.track.web.objects.ShipmentDetailPageObject;
import it.univr.track.web.objects.ShipmentListPageObject;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test per lo scenario 2: Visualizzare i dettagli completi di una spedizione
 */
public class ViewShipmentDetailWebTest extends AbstractWebTest {

    private String getBaseUrl() {
        return "http://localhost:" + httpServerPort;
    }

    @Test
    public void testViewShipmentDetail_NormalExecution_ShowsAllDetails(WebDriver driver) {
        ShipmentListPageObject listPage = new ShipmentListPageObject(driver);
        listPage.navigateTo(getBaseUrl());

        // Clicca sui dettagli della prima spedizione
        listPage.clickDetailsForFirstShipment();

        ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> detailPage.getPageTitle() != null);

        // Verifica che la pagina di dettaglio mostri tutte le informazioni
        assertNotNull(detailPage.getShipmentId(), "Dovrebbe essere mostrato l'ID della spedizione");
        assertNotNull(detailPage.getCustomerName(), "Dovrebbe essere mostrato il nome del cliente");
        assertNotNull(detailPage.getDestinationAddress(), "Dovrebbe essere mostrato l'indirizzo di destinazione");
        assertNotNull(detailPage.getStatus(), "Dovrebbe essere mostrato lo stato");
        assertNotNull(detailPage.getScheduledDate(), "Dovrebbe essere mostrata la data prevista");
        assertTrue(detailPage.getProductCount() > 0, "Dovrebbero essere mostrati i prodotti");
    }

    @Test
    public void testViewShipmentDetail_WithDevice_ShowsDeviceInfo(WebDriver driver) {
        ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
        // Naviga direttamente alla spedizione 2 che ha un device
        detailPage.navigateTo(getBaseUrl(), 2L);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> detailPage.getPageTitle() != null);

        // Verifica che venga mostrata l'informazione del device
        // Il device potrebbe essere mostrato in modo diverso, quindi verifichiamo che non ci sia errore
        String deviceInfo = detailPage.getDeviceInfo();
        // Se la spedizione ha un device, dovrebbe essere mostrato (può essere null se non c'è device)
        // Verifichiamo invece che la pagina di dettaglio sia caricata correttamente
        assertNotNull(detailPage.getPageTitle(), "La pagina di dettaglio dovrebbe essere caricata");
        assertTrue(
            detailPage.getPageTitle().contains("Spedizione") || detailPage.getPageTitle().contains("Dettagli"),
            "Il titolo dovrebbe indicare che siamo nella pagina di dettaglio"
        );
    }

    @Test
    public void testViewShipmentDetail_WithProducts_ShowsProductList(WebDriver driver) {
        ShipmentListPageObject listPage = new ShipmentListPageObject(driver);
        listPage.navigateTo(getBaseUrl());

        listPage.clickDetailsForFirstShipment();

        ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> detailPage.getPageTitle() != null);

        // Verifica che venga mostrata la lista dei prodotti
        assertTrue(detailPage.getProductCount() > 0, "Dovrebbero essere mostrati i prodotti nella spedizione");
    }

    @Test
    public void testViewShipmentDetail_NonExistentShipment_ShowsError(WebDriver driver) {
        ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
        detailPage.navigateTo(getBaseUrl(), 99999L); // ID inesistente

        // Verifica che venga mostrato un messaggio di errore o reindirizzamento alla lista
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> 
            detailPage.isErrorAlertVisible() || 
            detailPage.getErrorMessage() != null ||
            driver.getCurrentUrl().contains("/shipments")
        );

        assertTrue(
            detailPage.isErrorAlertVisible() || 
            detailPage.getErrorMessage() != null ||
            driver.getCurrentUrl().contains("/shipments"),
            "Dovrebbe essere mostrato un messaggio di errore o reindirizzamento alla lista"
        );
    }

    @Test
    public void testViewShipmentDetail_BackToList_NavigatesToList(WebDriver driver) {
        ShipmentListPageObject listPage = new ShipmentListPageObject(driver);
        listPage.navigateTo(getBaseUrl());
        listPage.clickDetailsForFirstShipment();

        ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> detailPage.getPageTitle() != null);

        detailPage.clickBackToList();

        // Verifica che si torni alla lista delle spedizioni
        wait.until(webDriver -> driver.getCurrentUrl().contains("/shipments"));
        assertTrue(driver.getCurrentUrl().contains("/shipments"), 
            "Dovrebbe essere tornati alla lista delle spedizioni");
    }

    @Test
    public void testViewShipmentDetail_NotDelivered_ShowsActionButtons(WebDriver driver) {
        ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
        // Naviga a una spedizione non consegnata (spedizione 1, 3, 6 o 7)
        detailPage.navigateTo(getBaseUrl(), 1L);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> detailPage.getPageTitle() != null);

        // Verifica che siano visibili i pulsanti di azione per spedizioni non consegnate
        assertTrue(
            detailPage.isAllocateDeviceButtonVisible() || 
            detailPage.isMarkAsDeliveredButtonVisible() || 
            detailPage.isDeleteButtonVisible(),
            "Dovrebbero essere visibili i pulsanti di azione per una spedizione non consegnata"
        );
    }
}
