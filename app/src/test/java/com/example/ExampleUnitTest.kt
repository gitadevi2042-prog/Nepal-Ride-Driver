package com.example

import com.example.ui.i18n.AppLanguage
import com.example.ui.i18n.RideNepalStrings
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
  @Test
  fun welcomeCopy_matchesRequiredBrandAndFeatures() {
    val copy = RideNepalStrings.welcome(AppLanguage.ENGLISH)
    assertEquals("PROJECT RIDE NEPAL", copy.brandName)
    assertEquals("Drive With PROJECT RIDE NEPAL", copy.heading)
    assertEquals("Flexible Driving", copy.flexibleDriving)
    assertEquals("Secure Ride System", copy.secureRideSystem)
    assertEquals("Track Your Earnings", copy.trackEarnings)
    assertEquals("Get Started", copy.getStarted)
    assertEquals("Driver Login", copy.driverLogin)
  }

  @Test
  fun onboardingAndLoginCopy_supportEnglishAndNepali() {
    val enOnboarding = RideNepalStrings.onboarding(AppLanguage.ENGLISH)
    val neOnboarding = RideNepalStrings.onboarding(AppLanguage.NEPALI)
    assertEquals(3, enOnboarding.slides.size)
    assertEquals(3, neOnboarding.slides.size)

    val neLogin = RideNepalStrings.login(AppLanguage.NEPALI)
    assertTrue(neLogin.title.isNotBlank())
    assertTrue(neLogin.backendNoticeBody.isNotBlank())
  }
}
