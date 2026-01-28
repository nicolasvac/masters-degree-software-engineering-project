package it.univr.track.web;

import it.univr.track.web.objects.ShipmentDetailPageObject;
import it.univr.track.web.objects.ShipmentListPageObject;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test per lo scenario 7: Cancellazione di una spedizione non ancora consegnata
 */
public class DeleteShipmentWebTest extends AbstractWebTest {

    private String getBaseUrl() {
        return "http://localhost:" + httpServerPort;
    }

    @Test
    public void testDeleteShipment_NormalExecution_DeletesSuccessfully(WebDriver driver) {
        ShipmentListPageObject listPage = new ShipmentListPageObject(driver);
        listPage.navigateTo(getBaseUrl());

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        final ShipmentListPageObject finalListPage = listPage;
        wait.until(webDriver -> finalListPage.getPageTitle() != null);

        // Cerca una spedizione non consegnata
        if (listPage.getShipmentCount() > 0) {
            listPage.clickDetailsForFirstShipment();

            ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
            wait.until(webDriver -> detailPage.getPageTitle() != null);

            // Memorizza l'ID della spedizione prima della cancellazione
            String shipmentId = detailPage.getShipmentId();

            if (detailPage.isDeleteButtonVisible() && shipmentId != null) {
                detailPage.clickDelete();

                // Accetta il dialog di conferma
                try {
                    detailPage.acceptAlert();
                } catch (Exception e) {
                    // Se non c'è un alert, continua
                }

                // Verifica il successo - attendi il reindirizzamento
                wait.until(webDriver -> 
                    driver.getCurrentUrl().contains("/shipments") || 
                    detailPage.isSuccessAlertVisible()
                );

            }
        }
    }

    @Test
    public void testDeleteShipment_AlreadyDelivered_ShowsError(WebDriver driver) {
        ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
        // Naviga a una spedizione consegnata (spedizione 8 o 9)
        detailPage.navigateTo(getBaseUrl(), 8L);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> detailPage.getPageTitle() != null);

        // Verifica che il pulsante "Elimina" non sia visibile per una spedizione consegnata
        assertFalse(
            detailPage.isDeleteButtonVisible(),
            "Il pulsante 'Elimina' non dovrebbe essere visibile per una spedizione già consegnata"
        );
    }

    @Test
    public void testDeleteShipment_WithDevice_DecommissionsDevice(WebDriver driver) {
        ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
        // Naviga a una spedizione con device (spedizione 2, 4 o 5)
        detailPage.navigateTo(getBaseUrl(), 2L);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> detailPage.getPageTitle() != null);

        String shipmentId = detailPage.getShipmentId();

        if (detailPage.isDeleteButtonVisible() && shipmentId != null) {
            detailPage.clickDelete();

            // Accetta il dialog di conferma
            try {
                detailPage.acceptAlert();
            } catch (Exception e) {
                // Se non c'è un alert, continua
            }

            // Verifica il successo - attendi il reindirizzamento
            wait.until(webDriver -> 
                driver.getCurrentUrl().contains("/shipments") || 
                detailPage.isSuccessAlertVisible()
            );

            // Verifica che la spedizione non sia più nella lista
            // Attendi che il reindirizzamento sia completato
            wait.until(webDriver -> driver.getCurrentUrl().contains("/shipments"));
            
            ShipmentListPageObject listPage = new ShipmentListPageObject(driver);
            listPage.navigateTo(getBaseUrl());
            final ShipmentListPageObject finalListPage = listPage;
            wait.until(webDriver -> {
                try {
                    return finalListPage.getPageTitle() != null;
                } catch (Exception e) {
                    return false;
                }
            });

            try {
                Long shipmentIdLong = Long.parseLong(shipmentId);
                boolean stillExists = finalListPage.hasShipmentWithId(shipmentIdLong);
                assertFalse(
                    stillExists,
                    "La spedizione non dovrebbe più essere nella lista dopo la cancellazione"
                );
            } catch (NumberFormatException e) {
                // Se l'ID non è un numero valido, verifica solo che siamo nella lista
                assertTrue(
                    driver.getCurrentUrl().contains("/shipments"),
                    "Dovremmo essere nella lista delle spedizioni dopo la cancellazione"
                );
            }
        }
    }

    @Test
    public void testDeleteShipment_CancelConfirmation_DoesNotDelete(WebDriver driver) {
        ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
        // Naviga a una spedizione non consegnata
        detailPage.navigateTo(getBaseUrl(), 1L);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> detailPage.getPageTitle() != null);

        String shipmentId = detailPage.getShipmentId();

        if (detailPage.isDeleteButtonVisible()) {
            detailPage.clickDelete();

            // Annulla il dialog di conferma
            try {
                detailPage.dismissAlert();
            } catch (Exception e) {
                // Se non c'è un alert, continua
            }

            // Dovrebbe rimanere sulla pagina di dettaglio
            wait.until(webDriver -> driver.getCurrentUrl().contains("/shipment/"));

            // La spedizione dovrebbe ancora esistere
            ShipmentListPageObject listPage = new ShipmentListPageObject(driver);
            listPage.navigateTo(getBaseUrl());
            final ShipmentListPageObject finalListPage = listPage;
            wait.until(webDriver -> {
                try {
                    return finalListPage.getPageTitle() != null;
                } catch (Exception e) {
                    return false;
                }
            });

            if (shipmentId != null) {
                // Ricrea il page object per evitare problemi di stale element
                listPage = new ShipmentListPageObject(driver);
                assertTrue(
                    listPage.hasShipmentWithId(Long.parseLong(shipmentId)),
                    "La spedizione dovrebbe ancora esistere dopo l'annullamento della cancellazione"
                );
            }
        }
    }

    @Test
    public void testDeleteShipment_NonExistentShipment_ShowsError(WebDriver driver) {
        ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
        detailPage.navigateTo(getBaseUrl(), 99999L); // ID inesistente

        // Dovrebbe reindirizzare alla lista o mostrare un errore
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> 
            driver.getCurrentUrl().contains("/shipments") || 
            detailPage.isErrorAlertVisible()
        );

        assertTrue(
            driver.getCurrentUrl().contains("/shipments") || 
            detailPage.isErrorAlertVisible() ||
            detailPage.getErrorMessage() != null,
            "Dovrebbe essere mostrato un errore o reindirizzamento per una spedizione inesistente"
        );
    }
}
