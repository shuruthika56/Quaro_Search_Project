package utilities;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverSetup {

    private static WebDriver driver;


    private static final String EXCEL_PATH =
            System.getProperty("user.dir") +
                    "/src/test/resources/testData.xlsx";

    private static final String SHEET_NAME = "dataSheet";

    private static String baseUrl;


    static {
        try {
            baseUrl = "https://www.quora.com/profile/Quora";
            System.out.println("Base URL loaded: " + baseUrl);
        } catch (Exception e) {
            throw new RuntimeException("Failed to read URL from Excel file", e);
        }
    }

    public WebDriver initializeDriver(String browser) {

        switch (browser.toLowerCase()) {
            case "chrome":
                driver = new ChromeDriver();
                break;

            case "edge":
                driver = new EdgeDriver();
                break;

            case "firefox":
                driver = new FirefoxDriver();
                break;

            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser);
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));


        driver.get(baseUrl);

        return driver;
    }

    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
