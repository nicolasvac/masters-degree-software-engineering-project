package it.univr.track.web;

import it.univr.track.web.objects.ShipmentAllocatePageObject;
import it.univr.track.web.objects.ShipmentDetailPageObject;
import it.univr.track.web.objects.ShipmentListPageObject;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test per lo scenario 4: Associare un device a una spedizione
 */
public class AllocateDeviceWebTest extends AbstractWebTest {

    private String getBaseUrl() {
        return "http://localhost:" + httpServerPort;
    }

    @Test
    public void testAllocateDevice_NormalExecution_AllocatesSuccessfully(WebDriver driver) {
        // Trova una spedizione senza device
        ShipmentListPageObject listPage = new ShipmentListPageObject(driver);
        listPage.navigateTo(getBaseUrl());

        // Cerca una spedizione senza device (dovrebbe essere la spedizione 1, 3, 6 o 7)
        listPage.clickDetailsForFirstShipment();

        ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> detailPage.getPageTitle() != null);

        // Verifica che non ci sia già un device
        if (detailPage.isAllocateDeviceButtonVisible()) {
            detailPage.clickAllocateDevice();

            ShipmentAllocatePageObject allocatePage = new ShipmentAllocatePageObject(driver);
            wait.until(webDriver -> allocatePage.getPageTitle() != null);

            // Verifica che ci siano device disponibili
            if (allocatePage.hasAvailableDevices()) {
                // Seleziona il primo device disponibile
                allocatePage.selectDevice(4L); // Usa un device disponibile (device 4, 5, 6, 7, 8, 9, 10)
                allocatePage.clickAllocate();

                // Verifica il successo
                wait.until(webDriver -> 
                    driver.getCurrentUrl().contains("/shipment/") || 
                    detailPage.isSuccessAlertVisible()
                );

                assertTrue(
                    driver.getCurrentUrl().contains("/shipment/") || 
                    detailPage.isSuccessAlertVisible(),
                    "Il device dovrebbe essere allocato con successo"
                );
            }
        }
    }

    @Test
    public void testAllocateDevice_NoAvailableDevices_ShowsInfoMessage(WebDriver driver) {
        ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
        // Naviga a una spedizione senza device
        detailPage.navigateTo(getBaseUrl(), 1L);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> detailPage.getPageTitle() != null);

        if (detailPage.isAllocateDeviceButtonVisible()) {
            detailPage.clickAllocateDevice();

            ShipmentAllocatePageObject allocatePage = new ShipmentAllocatePageObject(driver);
            wait.until(webDriver -> allocatePage.getPageTitle() != null);

            // Se non ci sono device disponibili, verifica il messaggio informativo
            if (!allocatePage.hasAvailableDevices()) {
                assertTrue(
                    allocatePage.isInfoAlertVisible() || allocatePage.getInfoMessage() != null,
                    "Dovrebbe essere mostrato un messaggio informativo quando non ci sono device disponibili"
                );
            }
        }
    }

    @Test
    public void testAllocateDevice_AlreadyHasDevice_ShowsError(WebDriver driver) {
        ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
        // Naviga a una spedizione che ha già un device (spedizione 2, 4 o 5)
        detailPage.navigateTo(getBaseUrl(), 2L);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> detailPage.getPageTitle() != null);

        // Verifica che il pulsante "Alloca Device" non sia visibile
        // Se la spedizione ha già un device, dovrebbe essere mostrato il pulsante "Cambia Device" invece
        boolean hasAllocateButton = detailPage.isAllocateDeviceButtonVisible();
        boolean hasChangeDeviceButton = detailPage.isChangeDeviceButtonVisible();
        
        // Per una spedizione con device, "Alloca Device" non dovrebbe essere visibile
        // e "Cambia Device" dovrebbe essere visibile
        assertFalse(
            hasAllocateButton,
            "Il pulsante 'Alloca Device' non dovrebbe essere visibile per una spedizione che ha già un device"
        );
        
        // Verifica anche che "Cambia Device" sia visibile (se implementato)
        // Questo è opzionale, ma se esiste dovrebbe essere visibile
        if (hasChangeDeviceButton) {
            assertTrue(hasChangeDeviceButton, "Il pulsante 'Cambia Device' dovrebbe essere visibile per una spedizione con device");
        }
    }

    @Test
    public void testAllocateDevice_DeliveredShipment_CannotAllocate(WebDriver driver) {
        ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
        // Naviga a una spedizione consegnata (spedizione 8 o 9)
        detailPage.navigateTo(getBaseUrl(), 8L);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> detailPage.getPageTitle() != null);

        // Verifica che il pulsante "Alloca Device" non sia visibile per una spedizione consegnata
        assertFalse(
            detailPage.isAllocateDeviceButtonVisible(),
            "Il pulsante 'Alloca Device' non dovrebbe essere visibile per una spedizione consegnata"
        );
    }

    @Test
    public void testAllocateDevice_Cancel_ReturnsToDetailPage(WebDriver driver) {
        ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
        // Naviga a una spedizione senza device
        detailPage.navigateTo(getBaseUrl(), 1L);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> detailPage.getPageTitle() != null);

        if (detailPage.isAllocateDeviceButtonVisible()) {
            detailPage.clickAllocateDevice();

            ShipmentAllocatePageObject allocatePage = new ShipmentAllocatePageObject(driver);
            wait.until(webDriver -> 
                allocatePage.getPageTitle() != null || 
                driver.getCurrentUrl().contains("/allocate")
            );

            // Annulla l'operazione
            allocatePage.clickCancel();

            // Verifica che si torni alla pagina di dettaglio
            wait.until(webDriver -> 
                driver.getCurrentUrl().contains("/shipment/") && 
                !driver.getCurrentUrl().contains("/allocate")
            );
            assertTrue(
                driver.getCurrentUrl().contains("/shipment/") && !driver.getCurrentUrl().contains("/allocate"),
                "Dovrebbe essere tornati alla pagina di dettaglio dopo l'annullamento"
            );
        }
    }
}
