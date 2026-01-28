package it.univr.track.web;

import io.github.bonigarcia.seljup.SeleniumJupiter;
import lombok.NoArgsConstructor;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.logging.Logger;

@ExtendWith(SpringExtension.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@NoArgsConstructor
public abstract class AbstractWebTest {

    private static final Logger logger = Logger.getLogger(AbstractWebTest.class.getName());

    @RegisterExtension
    static SeleniumJupiter seleniumJupiter = new SeleniumJupiter() {{
        // Abilita screenshot quando il test fallisce
        getConfig().enableScreenshotWhenFailure();
        
        // Configura il browser predefinito in base a quello disponibile nel sistema
        // Selenium-Jupiter userà questo browser quando viene usato un parametro generico WebDriver
        String defaultBrowser = detectAvailableBrowser();
        if (defaultBrowser != null) {
            System.setProperty("wdm.defaultBrowser", defaultBrowser);
            logger.info("Browser predefinito configurato: " + defaultBrowser);
        } else {
            // Fallback a Chrome se nessun browser viene rilevato
            System.setProperty("wdm.defaultBrowser", "chrome");
            logger.warning("Nessun browser rilevato, uso Chrome come fallback");
        }
    }};

    @LocalServerPort
    public int httpServerPort;

    /**
     * Rileva automaticamente quale browser è disponibile nel sistema.
     * Prova nell'ordine: Chrome, Firefox, Edge, Safari.
     * 
     * @return Il nome del browser disponibile (chrome, firefox, edge, safari) o null se nessuno è disponibile
     */
    private static String detectAvailableBrowser() {
        // Ordine di preferenza: Chrome, Firefox, Edge, Safari
        if (isBrowserAvailable("chrome")) {
            return "chrome";
        }
        if (isBrowserAvailable("firefox")) {
            return "firefox";
        }
        if (isBrowserAvailable("edge")) {
            return "edge";
        }
        if (isBrowserAvailable("safari")) {
            return "safari";
        }
        return null;
    }

    /**
     * Verifica se un browser è disponibile nel sistema
     */
    private static boolean isBrowserAvailable(String browser) {
        try {
            String os = System.getProperty("os.name").toLowerCase();
            String command;
            
            if (browser.equals("chrome")) {
                command = os.contains("win") 
                    ? "where chrome" 
                    : "which google-chrome || which chromium || which chromium-browser || which chrome";
            } else if (browser.equals("firefox")) {
                command = os.contains("win") ? "where firefox" : "which firefox";
            } else if (browser.equals("edge")) {
                if (os.contains("win")) {
                    command = "where msedge";
                } else if (os.contains("mac")) {
                    command = "which microsoft-edge";
                } else {
                    command = "which microsoft-edge || which edge";
                }
            } else if (browser.equals("safari")) {
                if (!os.contains("mac")) {
                    return false;
                }
                command = "which safari";
            } else {
                return false;
            }
            
            Process process = Runtime.getRuntime().exec(command);
            return process.waitFor() == 0;
        } catch (Exception e) {
            return false;
        }
    }
}
