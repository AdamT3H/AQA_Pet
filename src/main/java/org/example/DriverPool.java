package org.example;

import io.github.bonigarcia.wdm.managers.ChromeDriverManager;
import io.github.bonigarcia.wdm.managers.SafariDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.safari.SafariDriver;

public class DriverPool {
    public static WebDriver driver;

    public static synchronized WebDriver getDriver() {
        String browserType = ConfPropReader.getConfProp("browserType");
        if (driver == null) {
            switch (browserType) {
                case "Chrome": {
                    ChromeDriverManager.getInstance().setup();

                    driver = new ChromeDriver();

                    break;
                }

//                case "Safari": {
//                    SafariDriverManager.getInstance().setup();
//
//                    driver = new SafariDriver();
//                }
            }
        }

        return driver;
    }

    public static void main(String[] args) {
        getDriver().get("http://google.com");
        System.out.println(driver.getTitle());
    }
}
