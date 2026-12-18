package com.example.ui.i18n

enum class AppLanguage(val code: String, val badgeLabel: String) {
  ENGLISH("en", "EN"),
  NEPALI("ne", "नेपाली"),
}

data class WelcomeCopy(
  val brandName: String,
  val driverBadge: String,
  val heading: String,
  val description: String,
  val flexibleDriving: String,
  val secureRideSystem: String,
  val trackEarnings: String,
  val getStarted: String,
  val driverLogin: String,
)

data class OnboardingSlideCopy(
  val tag: String,
  val title: String,
  val body: String,
  val highlight: String,
)

data class OnboardingCopy(
  val headerTitle: String,
  val skip: String,
  val next: String,
  val continueToLogin: String,
  val slides: List<OnboardingSlideCopy>,
  val checklistTitle: String,
  val checklistItems: List<String>,
)

data class LoginCopy(
  val title: String,
  val subtitle: String,
  val phoneTab: String,
  val emailTab: String,
  val phoneLabel: String,
  val phoneHint: String,
  val emailLabel: String,
  val emailHint: String,
  val passwordLabel: String,
  val sendOtp: String,
  val signIn: String,
  val newDriverPrompt: String,
  val viewOnboarding: String,
  val backendNoticeTitle: String,
  val backendNoticeBody: String,
  val invalidPhoneError: String,
  val invalidEmailError: String,
  val invalidPasswordError: String,
  val otpNoticeMessage: String,
)

object RideNepalStrings {
  fun welcome(language: AppLanguage): WelcomeCopy =
    when (language) {
      AppLanguage.ENGLISH ->
        WelcomeCopy(
          brandName = "PROJECT RIDE NEPAL",
          driverBadge = "DRIVER",
          heading = "Drive With PROJECT RIDE NEPAL",
          description =
            "Join our driver community, receive ride requests, earn money and drive with confidence across Nepal.",
          flexibleDriving = "Flexible Driving",
          secureRideSystem = "Secure Ride System",
          trackEarnings = "Track Your Earnings",
          getStarted = "Get Started",
          driverLogin = "Driver Login",
        )
      AppLanguage.NEPALI ->
        WelcomeCopy(
          brandName = "PROJECT RIDE NEPAL",
          driverBadge = "चालक",
          heading = "PROJECT RIDE NEPAL सँग सवारी चलाउनुहोस्",
          description =
            "हाम्रो चालक समुदायमा आबद्ध हुनुहोस्, राइड अनुरोधहरू प्राप्त गर्नुहोस्, आम्दानी गर्नुहोस् र नेपालभर सुरक्षित यात्रा दिनुहोस्।",
          flexibleDriving = "लचिलो समयमा ड्राइभिङ",
          secureRideSystem = "सुरक्षित राइड प्रणाली",
          trackEarnings = "आफ्नो आम्दानी ट्र्याक गर्नुहोस्",
          getStarted = "सुरु गर्नुहोस्",
          driverLogin = "चालक लगइन",
        )
    }

  fun onboarding(language: AppLanguage): OnboardingCopy =
    when (language) {
      AppLanguage.ENGLISH ->
        OnboardingCopy(
          headerTitle = "Driver Onboarding",
          skip = "Skip",
          next = "Next",
          continueToLogin = "Continue to Driver Login",
          slides =
            listOf(
              OnboardingSlideCopy(
                tag = "01 • FLEXIBILITY",
                title = "Flexible Driving",
                body =
                  "Go Online whenever you are ready to accept trips and switch Offline anytime you need a break—no fixed shifts.",
                highlight = "Full control over your daily schedule across Nepal",
              ),
              OnboardingSlideCopy(
                tag = "02 • SAFETY",
                title = "Secure Ride System",
                body =
                  "Verified driver onboarding, Ride PIN confirmation before every trip start, real-time route guidance, and 24/7 SOS support.",
                highlight = "Protected trips for both drivers and passengers",
              ),
              OnboardingSlideCopy(
                tag = "03 • TRANSPARENCY",
                title = "Track Your Earnings",
                body =
                  "Review today's completed rides, cash and verified online payments, and clear trip-by-trip earnings history in one place.",
                highlight = "Clear financial records with zero guesswork",
              ),
            ),
          checklistTitle = "Required for Driver Verification",
          checklistItems =
            listOf(
              "Valid Driving License & National ID / Citizenship",
              "Vehicle Registration & Bluebook photographs",
              "Admin verification approval before accepting rides",
            ),
        )
      AppLanguage.NEPALI ->
        OnboardingCopy(
          headerTitle = "चालक अभिमुखीकरण",
          skip = "छोड्नुहोस्",
          next = "अर्को",
          continueToLogin = "चालक लगइनमा जानुहोस्",
          slides =
            listOf(
              OnboardingSlideCopy(
                tag = "०१ • लचिलोपन",
                title = "लचिलो समयमा ड्राइभिङ",
                body =
                  "तपाईं तयार हुँदा Online हुनुहोस् र विश्राम चाहिँदा जुनसुकै बेला Offline बस्नुहोस्—निश्चित समयको बाध्यता छैन।",
                highlight = "नेपालभर आफ्नो समयअनुसार काम गर्ने पूर्ण स्वतन्त्रता",
              ),
              OnboardingSlideCopy(
                tag = "०२ • सुरक्षा",
                title = "सुरक्षित राइड प्रणाली",
                body =
                  "प्रमाणित चालक दर्ता, यात्रा सुरु गर्नु अघि राइड PIN प्रमाणीकरण, मार्ग निर्देशन र SOS आपत्कालीन सहयोग।",
                highlight = "चालक र यात्रु दुवैका लागि सुरक्षित यात्रा",
              ),
              OnboardingSlideCopy(
                tag = "०३ • पारदर्शिता",
                title = "आफ्नो आम्दानी ट्र्याक गर्नुहोस्",
                body =
                  "आजका पूरा भएका राइडहरू, नगद र अनलाइन भुक्तानी विवरण तथा दैनिक आम्दानीको स्पष्ट हिसाब हेर्नुहोस्।",
                highlight = "प्रत्येक यात्राको स्पष्ट वित्तीय विवरण",
              ),
            ),
          checklistTitle = "चालक प्रमाणीकरणका लागि आवश्यक कागजात",
          checklistItems =
            listOf(
              "मान्य सवारी चालक अनुमतिपत्र र नागरिकता / परिचयपत्र",
              "सवारी दर्ता र ब्लुबुकको स्पष्ट फोटो",
              "राइड लिनु अघि एडमिन स्वीकृति आवश्यक हुनेछ",
            ),
        )
    }

  fun login(language: AppLanguage): LoginCopy =
    when (language) {
      AppLanguage.ENGLISH ->
        LoginCopy(
          title = "Driver Login",
          subtitle = "Sign in to your verified PROJECT RIDE NEPAL driver account.",
          phoneTab = "Mobile OTP",
          emailTab = "Email & Password",
          phoneLabel = "Nepal Mobile Number",
          phoneHint = "98XXXXXXXX",
          emailLabel = "Driver Email",
          emailHint = "driver@ridenepal.com",
          passwordLabel = "Password",
          sendOtp = "Request Verification OTP",
          signIn = "Sign In as Driver",
          newDriverPrompt = "New to PROJECT RIDE NEPAL?",
          viewOnboarding = "View Driver Onboarding",
          backendNoticeTitle = "Shared Firebase Backend Required",
          backendNoticeBody =
            "Connect the PROJECT RIDE NEPAL Firebase configuration (google-services.json) to enable live OTP, driver authentication, and verification checks.",
          invalidPhoneError = "Enter a valid 10-digit Nepal mobile number starting with 97 or 98.",
          invalidEmailError = "Enter a valid email address.",
          invalidPasswordError = "Password must be at least 6 characters.",
          otpNoticeMessage =
            "Mobile format validated. Live OTP delivery requires connecting the shared PROJECT RIDE NEPAL Firebase Auth backend.",
        )
      AppLanguage.NEPALI ->
        LoginCopy(
          title = "चालक लगइन",
          subtitle = "आफ्नो प्रमाणित PROJECT RIDE NEPAL चालक खातामा लगइन गर्नुहोस्।",
          phoneTab = "मोबाइल OTP",
          emailTab = "इमेल र पासवर्ड",
          phoneLabel = "नेपाल मोबाइल नम्बर",
          phoneHint = "98XXXXXXXX",
          emailLabel = "चालक इमेल",
          emailHint = "driver@ridenepal.com",
          passwordLabel = "पासवर्ड",
          sendOtp = "प्रमाणीकरण OTP पठाउनुहोस्",
          signIn = "चालकको रूपमा लगइन गर्नुहोस्",
          newDriverPrompt = "PROJECT RIDE NEPAL मा नयाँ हुनुहुन्छ?",
          viewOnboarding = "चालक अभिमुखीकरण हेर्नुहोस्",
          backendNoticeTitle = "साझा Firebase ब्याकएन्ड आवश्यक छ",
          backendNoticeBody =
            "लाइभ OTP, चालक लगइन र कागजात प्रमाणीकरण सक्रिय गर्न PROJECT RIDE NEPAL को google-services.json जडान गर्नुहोस्।",
          invalidPhoneError = "९७ वा ९८ बाट सुरु हुने १० अङ्कको सही मोबाइल नम्बर राख्नुहोस्।",
          invalidEmailError = "सही इमेल ठेगाना राख्नुहोस्।",
          invalidPasswordError = "पासवर्ड कम्तीमा ६ अक्षरको हुनुपर्छ।",
          otpNoticeMessage =
            "मोबाइल नम्बर जाँच भयो। लाइभ OTP पठाउन साझा Firebase Auth जडान आवश्यक छ।",
        )
    }
}
