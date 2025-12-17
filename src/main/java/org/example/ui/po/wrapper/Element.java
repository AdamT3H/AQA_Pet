package org.example.ui.po.wrapper;

import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.WebElement;

@Slf4j
public class Element extends BaseWrapper{
    public Element(WebElement webElement) {
        super(webElement);
    }

    public void click() {
        log.info("[Element] click()");
        webElement.click();
    }
}