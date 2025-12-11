//package org.example.task12;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//
//public class TextAreasWrapper {
//    WebDriver driver;
//    WebElement element;
//    String name;
//
//    public TextAreasWrapper(WebDriver driver, WebElement element, String name){
//        this.driver = driver;
//        this.element = element;
//        this.name = name;
//    }
//
//    public void setText(String text){
//        System.out.println("[" + name + "] setText: " + text);
//        element.clear();
//        element.sendKeys(text);
//    }
//
//    public String getText(){
//        String text = element.getAttribute("value");
//        System.out.println("[" + name + "] getText: " + text);
//        return text;
//    }
//
//    public void waitForText(String expectedText, int timeoutSeconds) {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
//        wait.until(ExpectedConditions.textToBePresentInElementValue(element, expectedText));
//    }
//
//}

package org.example.ui.po.wrapper;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ButtonnWrapper extends Element {

    public ButtonnWrapper(WebElement webElement) {
        super(webElement);
    }

    public void click(){
        System.out.println("[Element] click()");
        webElement.click();
    }

    public void waitForClickable(WebDriverWait wait){
        System.out.println("[Element]  waitForClickable()");
        wait.until(ExpectedConditions.elementToBeClickable(webElement));
    }

    public boolean isEnabled(){
        System.out.println("[Element]  isEnabled()");
        return webElement.isEnabled();
    }
}
