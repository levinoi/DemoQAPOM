package com.demoqa.tests;

import com.demoqa.core.TestBase;
import com.demoqa.pages.HomePage;
import com.demoqa.pages.PracticeFormPage;
import com.demoqa.pages.SidePanel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

public class PracticeFormTests extends TestBase {
    PracticeFormPage practiceForm;

    @BeforeEach

    public void precondition() {
        practiceForm = new PracticeFormPage(driver);
        new HomePage(driver).getForms();
        new SidePanel(driver).clickOnForms();
    }

    @Test
    public void createStudentAccountTest() {
        practiceForm.enterPersonalData("Steffi", "Chaikali", "stef@gmail.com", "1234567890")
                .selectGender("Male") // radiobutton element
                .typeOfDate("15 Aug 1990")
                .addSubjects(new String[]{"Maths", "Chemistry", "Physics"})
                .selectHobbies(new String[]{"Sports", "Reading"})
                .uploadFile("/Users/chaikalis/Tools/pic.jpg")
                .inputState("NCR")
                .inputCity("Delhi")
                .submitForm()
               .verifySuccessRegistration("Thanks for submitting the form") ;
    }

    @RepeatedTest(value = 3,failureThreshold = 2,name ="{displayName}{currentRepetition}/{totalRepetitions}") // value количество раз
    public void createStudentAccountWithSelectDateTest() {
        practiceForm.enterPersonalData("Steffi", "Chaikali", "stef@gmail.com", "1234567890")
                .selectGender("Male") // radiobutton element
                .selectDate("July","1985","25")
                .addSubjects(new String[]{"Maths", "Chemistry", "Physics"})
                .selectHobbies(new String[]{"Sports", "Reading"})
                .uploadFile("/Users/chaikalis/Tools/pic.jpg")
                .inputState("NCR")
                .inputCity("Delhi")
                .submitForm()
                .verifySuccessRegistration("Thanks for submitting the form") ;
    }

}
