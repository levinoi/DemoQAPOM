package com.demoqa.tests.elements;

import com.demoqa.core.TestBase;
import com.demoqa.pages.HomePage;
import com.demoqa.pages.SidePanel;
import com.demoqa.pages.elements.TextBoxPage;
import com.demoqa.utils.MyArgumentsProvider;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.CsvFileSource;

public class TextBoxTest extends TestBase {

    TextBoxPage textBox;

    @BeforeEach

    public void precondition() {
        textBox = new TextBoxPage(driver);
        new HomePage(driver).getElements();
        new SidePanel(driver).clickOnTextBox();
    }

    @Tag("demo")
    @Test
    public void autoCompleteTest() {
        textBox.autocomplete("The life is good!!")
                .clickOnSubmit()
                .verifyAddress();
    }

    @ParameterizedTest
    @ArgumentsSource(MyArgumentsProvider.class)
    public void textBoxWIthParameterTest(String name, String email, String address) {
        textBox.enterPersonalData(name, email, address)
                .clickOnSubmit()
                .verifyAddress();
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/data.csv")
    public void textBoxWIthCsvFileTest(String name, String email, String address) {
        textBox.enterPersonalData(name, email, address)
                .clickOnSubmit()
                .verifyAddress();
    }

}
