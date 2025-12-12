package testBase;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

public class BaseClass {

    public static WebDriver dr;   // ⭐ FIX: Driver must be static for static screenshot
    public Properties properties;

    @BeforeClass()
    @Parameters("browser")
    public void Setup(String br) throws IOException {


        FileReader file = new FileReader("src/test/java/Utilities/config.properties");
        properties = new Properties();
        properties.load(file);


        switch (br.toLowerCase()) {
            case "chrome":
                dr = new ChromeDriver();
                break;

            case "edge":
                dr = new EdgeDriver();
                break;

            case "firefox":
                dr = new FirefoxDriver();
                break;

            default:
                System.out.println("Invalid Browser name");
                return;
        }




        dr.manage().deleteAllCookies();
        dr.manage().window().maximize();
        dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        dr.get(properties.getProperty("baseURL"));

    }

@AfterClass
    public static void quitDriver() {
            dr.quit();
            System.out.println("Driver quit successfully.");
    }

    public static void CaptureScreenshot(String fileName) {
        TakesScreenshot tScreenshot=(TakesScreenshot)dr;
        File srcFile=tScreenshot.getScreenshotAs(OutputType.FILE);

        String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());

        String targetFilePath = System.getProperty("user.dir") +
                "\\screenshots\\" + "ScreenshotAt" + timestamp + ".png";
        File desFile=new File(targetFilePath);
//    	srcFile.renameTo(desFile);
        try {
            FileUtils.copyFile(srcFile, desFile);
            System.out.println("Screenshot saved successfully.");
        } catch (IOException e) {
            System.out.println("Failed to save screenshot: " + e.getMessage());
        }

    }
}
