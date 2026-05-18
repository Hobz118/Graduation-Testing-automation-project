package Utils;

import org.openqa.selenium.WebDriver;

import java.util.Set;

public class WindowManager {
    private WebDriver driver;


    public WindowManager(WebDriver driver) {
        this.driver = driver;

    }
    public void switchWindow(String tabTitle) {
        Set<String> windowHandles = driver.getWindowHandles();
        System.out.println("Number of opened tabs: " + windowHandles.size());
        for (String windowHandle : windowHandles) {
            System.out.println("Switching to window: " + windowHandle);
            driver.switchTo().window(windowHandle);
            if (driver.getTitle().contains(tabTitle)) {
                break;
            }
        }

    }

}
