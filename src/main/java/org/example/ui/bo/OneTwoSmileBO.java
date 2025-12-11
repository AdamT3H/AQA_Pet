package org.example.ui.bo;

import org.example.ui.po.OneTwoSmileHomePage;

public class OneTwoSmileBO {
    public OneTwoSmileHomePage oneTwoSmileHomePage = new OneTwoSmileHomePage();

    public OneTwoSmileBO openProduct() {
        oneTwoSmileHomePage.openPage();
        oneTwoSmileHomePage.goToProductPage();

        return this;
    }

    public OneTwoSmileBO likeProduct() {
        oneTwoSmileHomePage.pressLikeButton();
        return this;
    }

    public boolean isLiked() {
        return oneTwoSmileHomePage.isProductLiked();
    }

    public OneTwoSmileBO findProduct(String query) {
        oneTwoSmileHomePage.setTextIntoFindProductInput(query);
        oneTwoSmileHomePage.pressFindProductButton();
        return this;
    }

    public boolean isProductFound() {
        return oneTwoSmileHomePage.isProductFound();
    }

    public OneTwoSmileBO increaseQuantity() {
        oneTwoSmileHomePage.pressIncreaseQuantityButton();
        return this;
    }

    public boolean isIncreasedQuantity() {
        int before = oneTwoSmileHomePage.getQuantity();
        oneTwoSmileHomePage.pressIncreaseQuantityButton();

        int after = oneTwoSmileHomePage.getQuantity();

        return after == before + 1;
    }
}
