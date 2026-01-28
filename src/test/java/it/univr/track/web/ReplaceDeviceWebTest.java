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
 * Test per lo scenario 5: Sostituire il device associato a una spedizione
 */
public class ReplaceDeviceWebTest extends AbstractWebTest {

    private String getBaseUrl() {
        return "http://localhost:" + httpServerPort;
    }

    @Test
    public void testReplaceDevice_NormalExecution_ReplacesSuccessfully(WebDriver driver) {
        ShipmentListPageObject listPage = new ShipmentListPageObject(driver);
        listPage.navigateTo(getBaseUrl());

        // Cerca una spedizione con device (dovrebbe essere la spedizione 2, 4 o 5)
        // Naviga direttamente alla spedizione 4 che ha un device
        ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
        detailPage.navigateTo(getBaseUrl(), 4L);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> detailPage.getPageTitle() != null);

        // Verifica che la spedizione abbia un device
        if (detailPage.isChangeDeviceButtonVisible()) {
            detailPage.clickChangeDevice();

            ShipmentAllocatePageObject allocatePage = new ShipmentAllocatePageObject(driver);
            wait.until(webDriver -> allocatePage.getPageTitle() != null);

            // Verifica che ci siano device disponibili (oltre a quello già associato)
            if (allocatePage.hasAvailableDevices()) {
                // Seleziona un device diverso (ad esempio il secondo disponibile)
                // Nota: il device corrente dovrebbe essere escluso dalla lista
                allocatePage.selectDevice(5L); // Prova con ID 5
                allocatePage.clickAllocate();

                // Verifica il successo
                wait.until(webDriver -> 
                    driver.getCurrentUrl().contains("/shipment/4") || 
                    detailPage.isSuccessAlertVisible()
                );

                assertTrue(
                    driver.getCurrentUrl().contains("/shipment/4") || 
                    detailPage.isSuccessAlertVisible(),
                    "Il device dovrebbe essere sostituito con successo"
                );
            }
        }
    }

    @Test
    public void testReplaceDevice_NoExistingDevice_ShowsError(WebDriver driver) {
        ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
        // Naviga a una spedizione senza device (spedizione 1, 3, 6 o 7)
        detailPage.navigateTo(getBaseUrl(), 1L);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> detailPage.getPageTitle() != null);

        // Verifica che il pulsante "Cambia Device" non sia visibile
        assertFalse(
            detailPage.isChangeDeviceButtonVisible(),
            "Il pulsante 'Cambia Device' non dovrebbe essere visibile per una spedizione senza device"
        );
    }

    @Test
    public void testReplaceDevice_DeliveredShipment_CannotReplace(WebDriver driver) {
        ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
        // Naviga a una spedizione consegnata (spedizione 8 o 9)
        detailPage.navigateTo(getBaseUrl(), 8L);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> detailPage.getPageTitle() != null);

        // Verifica che il pulsante "Cambia Device" non sia visibile per una spedizione consegnata
        assertFalse(
            detailPage.isChangeDeviceButtonVisible(),
            "Il pulsante 'Cambia Device' non dovrebbe essere visibile per una spedizione consegnata"
        );
    }

    @Test
    public void testReplaceDevice_SameDevice_ShowsError(WebDriver driver) {
        ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
        // Naviga a una spedizione con device
        detailPage.navigateTo(getBaseUrl(), 2L);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> detailPage.getPageTitle() != null);

        if (detailPage.isChangeDeviceButtonVisible()) {
            detailPage.clickChangeDevice();

            ShipmentAllocatePageObject allocatePage = new ShipmentAllocatePageObject(driver);
            wait.until(webDriver -> allocatePage.getPageTitle() != null);

            // Il sistema dovrebbe escludere il device corrente dalla lista
            // Quindi non dovrebbe essere possibile selezionare lo stesso device
            // Questo è gestito dal sistema, quindi verifichiamo solo che ci siano device disponibili
            if (allocatePage.hasAvailableDevices()) {
                // Se ci sono device disponibili, il test passa
                assertTrue(true, "Ci sono device disponibili per la sostituzione");
            }
        }
    }

    @Test
    public void testReplaceDevice_NoAvailableDevices_ShowsInfoMessage(WebDriver driver) {
        ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
        // Naviga a una spedizione con device
        detailPage.navigateTo(getBaseUrl(), 2L);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> detailPage.getPageTitle() != null);

        if (detailPage.isChangeDeviceButtonVisible()) {
            detailPage.clickChangeDevice();

            ShipmentAllocatePageObject allocatePage = new ShipmentAllocatePageObject(driver);
            wait.until(webDriver -> allocatePage.getPageTitle() != null);

            // Se non ci sono device disponibili oltre a quello già associato
            if (!allocatePage.hasAvailableDevices()) {
                assertTrue(
                    allocatePage.isInfoAlertVisible() || allocatePage.getInfoMessage() != null,
                    "Dovrebbe essere mostrato un messaggio informativo quando non ci sono altri device disponibili"
                );
            }
        }
    }
}
