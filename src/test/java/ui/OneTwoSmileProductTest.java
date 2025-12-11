package ui;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.example.DriverPool;
import org.example.ui.bo.OneTwoSmileBO;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import io.qameta.allure.Attachment;

public class OneTwoSmileProductTest {

    @DataProvider
    public Object[][] findProductDataProvider() {
        return new Object[][]{
                {"CURAPROX"}
        };
    }

    @Test
    @Description("Тест лайку продукту на сторінці OneTwoSmile")
    public void oneTwoSmileLikeProductTest() {
        OneTwoSmileBO bo = new OneTwoSmileBO();
        likeProductStep(bo);
        Assert.assertTrue(bo.isLiked(), "Product wasn't liked");
    }

    @Step("Лайк продукту")
    private void likeProductStep(OneTwoSmileBO bo) {
        bo.openProduct();
        takeScreenshot("Відкрито сторінку продукту"); // скрін сторінки продукту
        bo.likeProduct();
        takeScreenshot("Поставлено лайк продукту"); // скрін після лайку
    }

    @Test(dataProvider = "findProductDataProvider")
    @Description("Тест пошуку продукту на сторінці OneTwoSmile")
    public void oneTwoSmileFindProductTest(String productName) {
        OneTwoSmileBO bo = new OneTwoSmileBO();
        findProductStep(bo, productName);
        Assert.assertTrue(bo.isProductFound(), "Product was not found");
    }

    @Step("Пошук продукту: {productName}")
    private void findProductStep(OneTwoSmileBO bo, String productName) {
        bo.openProduct();
        takeScreenshot("Відкрито сторінку продукту перед пошуком");
        bo.findProduct(productName);
        takeScreenshot("Результат пошуку продукту: " + productName);
    }

    @Test
    @Description("Тест збільшення кількості продукту на сторінці OneTwoSmile")
    public void oneTwoSmileIncreaseQuantityOfProductOnProductPageTest() {
        OneTwoSmileBO bo = new OneTwoSmileBO();
        increaseQuantityStep(bo);
        Assert.assertTrue(bo.isIncreasedQuantity(), "Quantity was not increased!");
    }

    @Step("Збільшення кількості продукту")
    private void increaseQuantityStep(OneTwoSmileBO bo) {
        bo.openProduct();
        takeScreenshot("Відкрито сторінку продукту перед збільшенням кількості");
        bo.increaseQuantity();
        takeScreenshot("Кількість продукту збільшена");
    }

    @Attachment(value = "{description}", type = "image/png")
    public byte[] takeScreenshot(String description) {
        WebDriver driver = DriverPool.getDriver();
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }
}
