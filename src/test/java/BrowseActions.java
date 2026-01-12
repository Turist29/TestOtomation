import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class BrowseActions {

    WebDriver driver;

    @Test
    public void firstTest() {
        driver = new ChromeDriver();
        driver.get("https://www.google.com");
        navigation("https://www.apple.com");
        IphoneDimension();
        FullScreen();
        //close();
        quit();
    }

    public void navigation(String url) {
        driver.navigate().to(url);
    }

    public void navigateBack() {
        driver.navigate().back();
    }

    public void navigateForward() {
        driver.navigate().forward();
    }

    public void navigateRefresh() {
        driver.navigate().refresh();
    }

    public void maximize() {
        driver.manage().window().maximize();
    }

    public void minimize() {
        driver.manage().window().minimize();
    }

    public void IphoneDimension() {
        driver.manage().window().setSize(new Dimension(390, 844));
    }

    public void FullScreen() {
        driver.manage().window().fullscreen();
    }

    public void close() {
        driver.close();
    }

    public void quit() {
        driver.quit();
    }
}
