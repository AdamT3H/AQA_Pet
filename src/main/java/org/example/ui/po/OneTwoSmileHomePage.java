package org.example.ui.po;

import org.example.DriverPool;
import org.example.ui.po.wrapper.ButtonnWrapper;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OneTwoSmileHomePage {

    @FindBy(xpath = "/html/body/div[5]/div/div[2]/div/div/div[2]/div/div/a")
    WebElement firstProduct;

    @FindBy(css = "button[class*='likeButton']")
    private WebElement likeButtonElement;

    @FindBy(xpath = "/html/body/nav/div/div[2]/div/div/input")
    WebElement findProductInput;

    @FindBy(xpath = "/html/body/nav/div/div[2]/div/div/button")
    private WebElement findProductButtonElement;

    private ButtonnWrapper findButton;

    private ButtonnWrapper likeButton;

    @FindBy(css = "button[class*='likeButton'] img")
    WebElement likeImage;

    @FindBy(css = ".page-module__DXfODG__productCard")
    private java.util.List<WebElement> productCards;

    @FindBy(xpath = "/html/body/div[5]/div/div/div/div/div[1]/div[2]/div/div[1]/div/div/div/button[2]")
    WebElement increaseQuantityButton;

    @FindBy(xpath = "//div[contains(@class, 'quantityControl')]/span")
    WebElement quantitySpan;

    public OneTwoSmileHomePage() {
        PageFactory.initElements(DriverPool.getDriver(), this);
        likeButton = new ButtonnWrapper(likeButtonElement);
        findButton = new ButtonnWrapper(findProductButtonElement);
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
        WebDriverWait wait = new WebDriverWait(
                DriverPool.getDriver(),
                Duration.ofSeconds(10)
        );

        if (likeButtonElement.isEnabled()) {
            likeButton.waitForClickable(wait);
            likeButton.click();
        }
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
            System.out.println("Find product button is disabled");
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
