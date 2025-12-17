package ui;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.testng.AllureTestNg;
import org.example.CustomAllureListener;
import org.example.DriverPool;
import org.example.ui.bo.OneTwoSmileBO;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import io.qameta.allure.Attachment;

@Listeners({AllureTestNg.class, CustomAllureListener.class})
public class OneTwoSmileProductTest {

    @DataProvider
    public Object[][] findProductDataProvider() {
        return new Object[][]{
                {"CURAPROX"}
        };
    }

    @Test
    @Description("Product like test on the OneTwoSmile page")
    public void oneTwoSmileLikeProductTest() {
        OneTwoSmileBO bo = new OneTwoSmileBO();
        likeProductStep(bo);
        Assert.assertTrue(bo.isLiked(), "Product wasn't liked");
    }

    @Step("Like the product")
    private void likeProductStep(OneTwoSmileBO bo) {
        bo.openProduct();
        bo.likeProduct();
    }

    @Test(dataProvider = "findProductDataProvider")
    @Description("Test of product search on the OneTwoSmile page")
    public void oneTwoSmileFindProductTest(String productName) {
        OneTwoSmileBO bo = new OneTwoSmileBO();
        findProductStep(bo, productName);
        Assert.assertTrue(bo.isProductFound(), "Product was not found");
    }

    @Step("Search for product: {productName}")
    private void findProductStep(OneTwoSmileBO bo, String productName) {
        bo.openProduct();
        bo.findProduct(productName);
    }

    @Test
    @Description("Test for increasing product quantity on OneTwoSmile page")
    public void oneTwoSmileIncreaseQuantityOfProductOnProductPageTest() {
        OneTwoSmileBO bo = new OneTwoSmileBO();
        increaseQuantityStep(bo);
        Assert.assertTrue(bo.isIncreasedQuantity(), "Quantity was not increased!");
    }

    @Step("Increase product quantity")
    private void increaseQuantityStep(OneTwoSmileBO bo) {
        bo.openProduct();
        bo.increaseQuantity();
    }


}
