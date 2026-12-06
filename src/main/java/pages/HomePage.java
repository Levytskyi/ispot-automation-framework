package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;

public class HomePage {
    private final SelenideElement authModal = $("div.top-nav-account-links-item span.d-flex");
    private final SelenideElement authEmailTab = $("#email-login-tab");
    private final SelenideElement authRegistrationPage = $("a.login-popup-register");
    private final SelenideElement searchField = $("#input_search");
    private final SelenideElement searchButton = $("#rm-search-button");

    @Step("Click the Authorization button")
    public void clickAuthModalOpen() {
        authModal
                .shouldBe(clickable)
                .click();
    }

    @Step("Click the Email authorization tab")
    public void clickEmailAuth() {
        authEmailTab
                .shouldBe(clickable)
                .click();
    }

    @Step("Click the Registration page link")
    public void clickRegPage() {
        authRegistrationPage
                .shouldBe(clickable)
                .click();
    }

    @Step("Enter {productToSearch} into the Search field")
    public void setSearchText(String productToSearch) {
        searchField
                .shouldBe(visible)
                .setValue(productToSearch);
    }

    @Step("Click the Search button")
    public void clickSearchButton() {
        searchButton
                .shouldBe(clickable)
                .click();
    }
}
