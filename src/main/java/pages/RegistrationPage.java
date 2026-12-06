package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;

public class RegistrationPage {
    private final SelenideElement passwordStrengthIndicator = $("#strengthIndicator");
    private final SelenideElement showPasswordBtn = $("button.button-show");
    private final SelenideElement passwordGeneratorBtn = $("button.rm-btn.secondary.w-100");
    private final SelenideElement submitBtn = $("#button-reg");
    private final SelenideElement agreementCheckbox = $("#registerAgree");
    private final SelenideElement agreementCheckboxBtn = $("form.form-horizontal span.check-box");

    public enum Field {
        FIRSTNAME("#firstname"),
        LASTNAME("#lastname"),
        PHONE("#telephone"),
        EMAIL("#email"),
        PASSWORD("#password");

        private final String selector;

        Field(String selector) {
            this.selector = selector;
        }

        public String getSelector() {
            return selector;
        }
    }

    @Step("Click the Generate password button")
    public void clickGeneratePassword() {
        passwordGeneratorBtn
                .shouldBe(clickable)
                .click();
    }

    @Step("Click the Show password button")
    public void clickShowPassword() {
        showPasswordBtn
                .shouldBe(clickable)
                .click();
    }

    @Step("Get the {field} field value")
    public String getFieldValue(Field field) {
        return $(field.getSelector())
                .shouldNotBe(empty)
                .getValue();
    }

    @Step("Get the updated {field} field value")
    public String getFieldValue(Field field, String previousValue) {
        return $(field.getSelector())
                .shouldNotHave(value(previousValue))
                .getValue();
    }

    @Step("Enter {value} into the {field} field")
    public void setFieldValue(Field field, String value) {
        $(field.getSelector())
                .shouldBe(visible)
                .setValue(value);
    }

    @Step("Click the Submit form button")
    public void clickSubmit() {
        submitBtn
                .shouldBe(clickable)
                .click();
    }

    @Step("Get the {selector} field {attribute} attribute value")
    public String getPasswordStrengthIndicatorAttribute(String attribute) {
        return passwordStrengthIndicator
                .shouldBe(visible)
                .getAttribute(attribute);
    }

    @Step("Get the {selector} field {attribute} attribute value")
    public String getPasswordFieldAttribute(String attribute) {
        return $(Field.PASSWORD.getSelector())
                .shouldBe(visible)
                .getAttribute(attribute);
    }

    @Step("Check that the {field} field error style is visible")
    public boolean isFieldErrorStyleDisplayed(Field field) {
        return $(field.getSelector())
                .shouldBe(visible)
                .has(cssClass("error_style"), Duration.ofSeconds(4));
    }

    @Step("Check that the Registration agreement checkbox is checked")
    public boolean isRegisterAgreementSelected() {
        return agreementCheckbox
                .shouldBe(visible)
                .isSelected();
    }

    @Step("Check that the updated Registration agreement checkbox is checked")
    public boolean isRegisterAgreementSelected(boolean previousState) {
        if (previousState) {
            return agreementCheckbox
                    .shouldNotBe(checked)
                    .isSelected();
        } else {
            return agreementCheckbox
                    .shouldBe(checked)
                    .isSelected();
        }
    }

    @Step("Select the Registration agreement checkbox")
    public void clickRegisterAgreement() {
        agreementCheckboxBtn
                .shouldBe(exist)
                .click();
    }
}
