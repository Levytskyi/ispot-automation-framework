package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import java.util.List;

import static com.codeborne.selenide.CollectionCondition.*;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class ProductSearchPage {
    private final ElementsCollection productCard = $$("div.product-layout");
    private final ElementsCollection productName = $$("div.rm-module-title>a");
    private final ElementsCollection productPrice = $$("span.rm-module-price");
    private final SelenideElement sort = $("#input-sort");
    private final ElementsCollection addToWishlist = $$("button.wishlist");
    private final SelenideElement wishlistCounter = $("span.oct-fixed-bar-wishlist-quantity");
    private final ElementsCollection quickView = $$("button.popup-view");
    private final SelenideElement quickViewTitle = $("#rm-quickview");
    private final SelenideElement loadMoreBtn = $("button.oct-load-more-button");

    public enum SortingOption {
        CHEAPER_FIRST("Бюджетні спочатку"),
        EXPENSIVE_FIRST("Дорожчі"),
        POPULAR_FIRST("Популярні"),
        NEWER_FIRST("Нові");

        private final String sortingOption;

        SortingOption(String sortingOption) {
            this.sortingOption = sortingOption;
        }

        public String getSortingOption() {
            return sortingOption;
        }
    }

    @Step("Get Product names list")
    public List<String> getProductNamesList() {
        return productName
                .shouldHave(sizeGreaterThan(0))
                .texts();
    }

    @Step("Get the name text of product {productIndex}")
    public String getProductName(int productIndex) {
        return productName
                .shouldHave(sizeGreaterThan(productIndex - 1))
                .get(productIndex - 1)
                .getText();
    }

    @Step("Get Product prices list")
    public List<Integer> getProductsPrices() {
        return productPrice
                .shouldHave(sizeGreaterThan(0))
                .texts()
                .stream()
                .map(price -> price.replaceAll("\\D", ""))
                .map(price -> Integer.parseInt(price))
                .toList();
    }

    @Step("Select {option} sorting option")
    public void selectSortOption(SortingOption option) {
        sort
                .shouldBe(clickable)
                .selectOption(option.getSortingOption());
    }

    @Step("Add product {productIndex} to the Wishlist")
    public void addProductToWishlist(int productIndex) {
        addToWishlist
                .shouldHave(sizeGreaterThan(productIndex - 1))
                .get(productIndex - 1)
                .hover()
                .click();
    }

    @Step("Get the Wishlist counter value")
    public int getWishlistCounterValue() {
        return wishlistCounter
                .shouldBe(visible)
                .getText()
                .transform(e -> Integer.parseInt(e));
    }

    @Step("Get the updated Wishlist counter value")
    public int getWishlistCounterValue(int previousValue) {
        return wishlistCounter
                .shouldNotHave(exactText(String.valueOf(previousValue)))
                .getText()
                .transform(e -> Integer.parseInt(e));
    }

    @Step("Open the Quick view pop-up for product {productIndex}")
    public void openSelectedProductQuickView(int productIndex) {
        quickView
                .shouldHave(sizeGreaterThan(productIndex - 1))
                .get(productIndex - 1)
                .hover()
                .click();
    }

    @Step("Get the Quick view pop-up title text")
    public String getQuickViewTitle() {
        return quickViewTitle
                .should(visible)
                .getText();
    }

    @Step("Get the Quantity of visible products")
    public int getVisibleProductQuantity() {
        return productCard
                .shouldHave(sizeGreaterThan(0))
                .size();
    }

    @Step("Get the updated Quantity of visible products")
    public int getVisibleProductQuantity(int previousQuantity) {
        return productCard
                .shouldHave(sizeGreaterThan(previousQuantity))
                .size();
    }

    @Step("Click the Load more products button")
    public void loadMoreProducts() {
        loadMoreBtn
                .shouldBe(visible)
                .scrollIntoCenter()
                .shouldBe(clickable)
                .click();
    }

    @Step("Open the Product detail page for product {productIndex}")
    public void openSelectedProductDetailPage(int productIndex) {
        productName
                .shouldHave(sizeGreaterThan(productIndex - 1))
                .get(productIndex - 1)
                .scrollIntoCenter()
                .click();
    }
}