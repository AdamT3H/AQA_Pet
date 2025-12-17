package org.example.ui.po.wrapper;

import org.openqa.selenium.WebElement;

public abstract class BaseWrapper {

    protected WebElement webElement;

    public BaseWrapper(WebElement webElement) {
        this.webElement = webElement;
    }
}