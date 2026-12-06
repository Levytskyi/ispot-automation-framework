package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class ProductDetailPage {
    private final SelenideElement titleText = $("div.rm-product-title>h1");
    private final ElementsCollection productOption = $$("div.hcol-attribute");
    private final SelenideElement increaseQuantityBtn = $("button.rm-product-quantity-btn-plus");
    private final SelenideElement productPrice = $("div.rm-product-center-price");
    private final SelenideElement cartProductName = $("div.rm-cart-products-item-info-title>a");
    private final SelenideElement addToCartBtn = $("#button-cart");
    private final SelenideElement quantityField = $("#input-quantity");
    private final SelenideElement reviewTab = $("[href='#product_reviews']");
    private final SelenideElement writeReviewBtn = $("[data-target='#rm-popup-review']");
    private final SelenideElement submitReviewBtn = $("#button-review");
    private final SelenideElement reviewNameField = $("#InputName");

    @Step("Get the Title text on the Product detail page")
    public String getTitleText() {
        return titleText
                .shouldBe(visible)
                .getText();
    }

    @Step("Get the updated Title text on the Product detail page")
    public String getTitleText(String previousValue) {
        return titleText
                .shouldNotHave(exactText(previousValue))
                .getText();
    }

    @Step("Select {option} product option")
    public void selectProductOption(String option) {
        productOption
                .findBy(exactText(option))
                .shouldBe(clickable)
                .click();
    }

    @Step("Increase the product quantity by 1")
    public void increaseProductQuantity() {
        String previousPrice = productPrice
                .shouldBe(visible)
                .getText();

        increaseQuantityBtn
                .shouldBe(clickable)
                .click();

        productPrice
                .shouldNotHave(exactText(previousPrice));
    }

    @Step("Get the Product price")
    public int getProductPrice() {
        String price = productPrice
                .shouldBe(visible)
                .getText()
                .replaceAll("\\D", "");
        return Integer.parseInt(price);
    }

    @Step("Get the Product name from the Cart")
    public String getProductNameFromCart() {
        return cartProductName
                .shouldBe(visible)
                .getText();
    }

    @Step("Add the Product to the Cart")
    public void addProductToCart() {
        addToCartBtn
                .shouldBe(clickable)
                .click();
    }

    @Step("Enter {productQuantity} into the Quantity field")
    public void setProductQuantity(String productQuantity) {
        quantityField
                .shouldBe(visible)
                .setValue(productQuantity)
                .pressEnter();
    }

    @Step("Get the Quantity field value")
    public String getQuantityFieldValue() {
        return quantityField
                .shouldBe(visible)
                .getValue();
    }

    @Step("Click the Review tab")
    public void openReviewTab() {
        reviewTab
                .shouldBe(visible)
                .scrollIntoCenter()
                .click();
    }

    @Step("Click the Write review button")
    public void openReviewModal() {
        writeReviewBtn
                .shouldBe(clickable)
                .click();
    }

    @Step("Click the Submit review button")
    public void clickSubmitReview() {
        submitReviewBtn
                .shouldBe(clickable)
                .click();
    }

    @Step("Enter {value} into the Review name field")
    public void setValueReviewNameField(String value) {
        reviewNameField
                .shouldBe(visible)
                .setValue(value);
    }

    @Step("Check that the Review name field error style is visible")
    public boolean isReviewNameFieldErrorStyleDisplayed() {
        return reviewNameField
                .shouldBe(visible)
                .has(cssClass("error_style"), Duration.ofSeconds(4));
    }
}
