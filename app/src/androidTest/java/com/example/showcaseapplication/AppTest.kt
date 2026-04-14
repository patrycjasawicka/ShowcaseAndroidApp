package com.example.showcaseapplication

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AppTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun testRefreshButtonUpdatesUI() {
        composeTestRule.onNodeWithTag("timestamp_text").assertIsDisplayed()
        composeTestRule.onNodeWithTag("device_model_text").assertIsDisplayed()

        // TODO: Dodaj do testu kliknięcie w przycisk 'refresh' i sprawdź czy tekst z timestampem się zupdatował i nie jest pusty
    }

}
