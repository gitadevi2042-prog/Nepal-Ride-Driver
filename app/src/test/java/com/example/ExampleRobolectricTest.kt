package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.core.app.ApplicationProvider
import com.example.ui.theme.RideNepalDriverTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @get:Rule val composeTestRule = createComposeRule()

  @Test
  fun appName_matchesRideNepalDriver() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    assertEquals("Nepal Ride Driver", context.getString(R.string.app_name))
  }

  @Test
  fun welcomeScreen_andDashboardFlow() {
    composeTestRule.setContent {
      RideNepalDriverTheme {
        RideNepalDriverApp()
      }
    }

    composeTestRule.onNodeWithText("PROJECT RIDE NEPAL").assertIsDisplayed()
    composeTestRule.onNodeWithText("Drive With PROJECT RIDE NEPAL").assertIsDisplayed()

    // Click Driver Login or navigate directly to test Dashboard
    // Let's test bottom nav in DriverMainDashboard
    composeTestRule.setContent {
      RideNepalDriverTheme {
        DriverMainDashboard(
          language = com.example.ui.i18n.AppLanguage.ENGLISH,
          onToggleLanguage = {},
          onLogout = {},
        )
      }
    }

    composeTestRule.onNodeWithText("Namaste, Ramesh Thapa").assertIsDisplayed()
    composeTestRule.onNodeWithTag("nav_tab_tab_requests").performClick()
    composeTestRule.onNodeWithText("Live Ride Requests").assertIsDisplayed()
  }
}
