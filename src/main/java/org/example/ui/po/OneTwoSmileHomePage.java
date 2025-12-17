package org.example.ui.po;

import lombok.extern.slf4j.Slf4j;
import org.example.DriverPool;
import org.example.ui.po.wrapper.ButtonnWrapper;
import org.example.ui.po.wrapper.MyFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

@Slf4j
public class OneTwoSmileHomePage {

    @FindBy(xpath = "//a[contains(@href, '/shop/product')]")
    WebElement firstProduct;

    @FindBy(xpath = "//nav//input")
    WebElement findProductInput;

    @FindBy(css = "button[class*='likeButton']")
    private ButtonnWrapper likeButton;

    @FindBy(xpath = "//button[.//img[@alt='Search button']]")
    private ButtonnWrapper findButton;
    @FindBy(css = "button[class*='likeButton'] img")
    WebElement likeImage;

    @FindBy(css = ".page-module__DXfODG__productCard")
    private java.util.List<WebElement> productCards;

    @FindBy(xpath = "//div[contains(@class,'quantityControl')]//button[2]")
    WebElement increaseQuantityButton;

    @FindBy(xpath = "//div[contains(@class, 'quantityControl')]/span")
    WebElement quantitySpan;

    public OneTwoSmileHomePage() {
        PageFactory.initElements(new MyFieldDecorator(DriverPool.getDriver()), this );
    }

    public WebElement waitForVisible(WebElement element) {
        WebDriverWait wait = new WebDriverWait(DriverPool.getDriver(), Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void openPage() {
        DriverPool.getDriver().get("http://localhost:3000/shop");
    }

    public void goToProductPage() {
        waitForVisible(firstProduct).click();
    }

    public void pressLikeButton() {
        likeButton.click();
    }

    public boolean isProductLiked() {
        WebDriverWait wait = new WebDriverWait(DriverPool.getDriver(), Duration.ofSeconds(10));

        WebElement img = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        org.openqa.selenium.By.cssSelector("button[class*='likeButton'] img")
                )
        );

        String src = img.getAttribute("src");
        return src.contains("likeRed.png");
    }

    public void setTextIntoFindProductInput(String query){
        waitForVisible(findProductInput).clear();
        waitForVisible(findProductInput).sendKeys(query);
    }

    public void pressFindProductButton(){
        if (findButton.isEnabled()) {
            findButton.click();
        } else {
            log.info("Find product button is disabled");
        }
    }

    public boolean isProductFound() {
        WebDriverWait wait = new WebDriverWait(DriverPool.getDriver(), Duration.ofSeconds(10));

        try {
            wait.until(ExpectedConditions.visibilityOfAllElements(productCards));
            return !productCards.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public void pressIncreaseQuantityButton() {
        waitForVisible(increaseQuantityButton).click();
    }

    public int getQuantity() {
        waitForVisible(quantitySpan);
        return Integer.parseInt(quantitySpan.getText());
    }
}
