package com.example.mandatoryassignment
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LoginFlowTest {


    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun verifyLoginInterfaceAndInput() {

        composeTestRule.onNodeWithText("Velkommen").assertExists()


        composeTestRule.onNodeWithTag("email_field")
            .performTextInput("samira123@gmail.com")


        composeTestRule.onNodeWithTag("password_field")
            .performTextInput("sams123")


        composeTestRule.onNodeWithTag("login_button")
            .assertIsDisplayed()
            .performClick()
    }
}
