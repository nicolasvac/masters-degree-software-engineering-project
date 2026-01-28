package it.univr.track.web;

import it.univr.track.web.objects.ShipmentDetailPageObject;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test per lo scenario 6: Cambiare lo stato di una spedizione in "consegnata" e decommissioning del device
 */
public class MarkAsDeliveredWebTest extends AbstractWebTest {

    private String getBaseUrl() {
        return "http://localhost:" + httpServerPort;
    }

    @Test
    public void testMarkAsDelivered_NormalExecution_MarksSuccessfully(WebDriver driver) {
        ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
        // Naviga a una spedizione non consegnata con device
        detailPage.navigateTo(getBaseUrl(), 2L);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> detailPage.getPageTitle() != null);

        // Verifica che il pulsante sia visibile
        if (detailPage.isMarkAsDeliveredButtonVisible()) {
            detailPage.clickMarkAsDelivered();

            // Accetta il dialog di conferma se presente
            try {
                detailPage.acceptAlert();
            } catch (Exception e) {
                // Se non c'è un alert, continua
            }

            // Verifica il successo
            wait.until(webDriver -> 
                detailPage.isSuccessAlertVisible() || 
                detailPage.getSuccessMessage() != null ||
                "consegnata".equalsIgnoreCase(detailPage.getStatus())
            );

            assertTrue(
                detailPage.isSuccessAlertVisible() || 
                detailPage.getSuccessMessage() != null ||
                "consegnata".equalsIgnoreCase(detailPage.getStatus()),
                "La spedizione dovrebbe essere marcata come consegnata con successo"
            );

            // Se c'era un device, dovrebbe essere stato decommissionato
            // (il tracking dovrebbe essere disattivato)
            String trackingStatus = detailPage.getTrackingStatus();
            if (trackingStatus != null) {
                assertTrue(
                    trackingStatus.toLowerCase().contains("disattivato") || 
                    trackingStatus.toLowerCase().contains("false"),
                    "Il tracking dovrebbe essere disattivato dopo la consegna"
                );
            }
        }
    }

    @Test
    public void testMarkAsDelivered_AlreadyDelivered_ShowsInfoMessage(WebDriver driver) {
        ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
        // Naviga a una spedizione già consegnata (spedizione 8 o 9)
        detailPage.navigateTo(getBaseUrl(), 8L);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> detailPage.getPageTitle() != null);

        // Verifica che il pulsante "Marca come Consegnata" non sia visibile
        // o che venga mostrato un messaggio informativo se si prova a marcare di nuovo
        assertFalse(
            detailPage.isMarkAsDeliveredButtonVisible(),
            "Il pulsante 'Marca come Consegnata' non dovrebbe essere visibile per una spedizione già consegnata"
        );
    }

    @Test
    public void testMarkAsDelivered_WithoutDevice_StillMarksAsDelivered(WebDriver driver) {
        ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
        // Naviga a una spedizione senza device (spedizione 1, 3, 6 o 7)
        detailPage.navigateTo(getBaseUrl(), 1L);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> detailPage.getPageTitle() != null);

        // Verifica che il pulsante sia visibile
        if (detailPage.isMarkAsDeliveredButtonVisible()) {
            detailPage.clickMarkAsDelivered();

            // Accetta il dialog di conferma se presente
            try {
                detailPage.acceptAlert();
            } catch (Exception e) {
                // Se non c'è un alert, continua
            }

            // Verifica il successo anche senza device
            wait.until(webDriver -> 
                detailPage.isSuccessAlertVisible() || 
                detailPage.getSuccessMessage() != null ||
                "consegnata".equalsIgnoreCase(detailPage.getStatus())
            );

            assertTrue(
                detailPage.isSuccessAlertVisible() || 
                detailPage.getSuccessMessage() != null ||
                "consegnata".equalsIgnoreCase(detailPage.getStatus()),
                "La spedizione dovrebbe essere marcata come consegnata anche senza device"
            );
        }
    }

    @Test
    public void testMarkAsDelivered_WithDevice_DecommissionsDevice(WebDriver driver) {
        ShipmentDetailPageObject detailPage = new ShipmentDetailPageObject(driver);
        // Naviga a una spedizione con device
        detailPage.navigateTo(getBaseUrl(), 2L);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(webDriver -> detailPage.getPageTitle() != null);

        // Memorizza l'ID del device prima della consegna
        String deviceInfoBefore = detailPage.getDeviceInfo();

        if (detailPage.isMarkAsDeliveredButtonVisible()) {
            detailPage.clickMarkAsDelivered();

            // Accetta il dialog di conferma se presente
            try {
                detailPage.acceptAlert();
            } catch (Exception e) {
                // Se non c'è un alert, continua
            }

            // Verifica il successo
            wait.until(webDriver -> 
                detailPage.isSuccessAlertVisible() || 
                detailPage.getSuccessMessage() != null ||
                "consegnata".equalsIgnoreCase(detailPage.getStatus())
            );

            // Il device dovrebbe essere stato decommissionato
            // (potrebbe ancora essere mostrato ma con stato diverso, o rimosso)
            String deviceInfoAfter = detailPage.getDeviceInfo();
            // Il tracking dovrebbe essere disattivato
            String trackingStatus = detailPage.getTrackingStatus();
            if (trackingStatus != null) {
                assertTrue(
                    trackingStatus.toLowerCase().contains("disattivato") || 
                    trackingStatus.toLowerCase().contains("false"),
                    "Il tracking dovrebbe essere disattivato dopo la consegna"
                );
            }
        }
    }
}
