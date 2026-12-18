package com.example

import android.graphics.Color as AndroidGraphicsColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalanceWallet
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color as ComposeColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ui.auth.DriverLoginScreen
import com.example.ui.dashboard.DriverHomeDashboard
import com.example.ui.dashboard.EarningsScreen
import com.example.ui.dashboard.HistoryScreen
import com.example.ui.dashboard.ProfileScreen
import com.example.ui.dashboard.RequestsScreen
import com.example.ui.i18n.AppLanguage
import com.example.ui.onboarding.OnboardingScreen
import com.example.ui.theme.CharcoalSurface
import com.example.ui.theme.CoralPrimary
import com.example.ui.theme.CoralSoft
import com.example.ui.theme.RideNepalDriverTheme
import com.example.ui.theme.TextSecondary
import com.example.ui.welcome.WelcomeScreen

const val ROUTE_WELCOME = "welcome"
const val ROUTE_ONBOARDING = "onboarding"
const val ROUTE_DRIVER_LOGIN = "driver_login"
const val ROUTE_MAIN_APP = "main_app"

// Bottom Nav tabs
const val TAB_HOME = "tab_home"
const val TAB_REQUESTS = "tab_requests"
const val TAB_EARNINGS = "tab_earnings"
const val TAB_HISTORY = "tab_history"
const val TAB_PROFILE = "tab_profile"

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge(
      statusBarStyle = SystemBarStyle.dark(AndroidGraphicsColor.TRANSPARENT),
      navigationBarStyle = SystemBarStyle.dark(AndroidGraphicsColor.TRANSPARENT),
    )
    setContent {
      RideNepalDriverTheme {
        RideNepalDriverApp()
      }
    }
  }
}

data class BottomNavTab(
  val route: String,
  val labelEn: String,
  val labelNe: String,
  val icon: ImageVector,
)

@Composable
fun RideNepalDriverApp() {
  val navController = rememberNavController()
  var language by rememberSaveable { mutableStateOf(AppLanguage.ENGLISH) }

  NavHost(navController = navController, startDestination = ROUTE_WELCOME) {
    composable(ROUTE_WELCOME) {
      WelcomeScreen(
        language = language,
        onToggleLanguage = {
          language = if (language == AppLanguage.ENGLISH) AppLanguage.NEPALI else AppLanguage.ENGLISH
        },
        onGetStarted = { navController.navigate(ROUTE_ONBOARDING) },
        onDriverLogin = { navController.navigate(ROUTE_DRIVER_LOGIN) },
      )
    }
    composable(ROUTE_ONBOARDING) {
      OnboardingScreen(
        language = language,
        onBack = { navController.popBackStack() },
        onFinishToLogin = {
          navController.navigate(ROUTE_DRIVER_LOGIN) {
            popUpTo(ROUTE_WELCOME)
          }
        },
      )
    }
    composable(ROUTE_DRIVER_LOGIN) {
      DriverLoginScreen(
        language = language,
        onBack = { navController.popBackStack() },
        onOpenOnboarding = { navController.navigate(ROUTE_ONBOARDING) },
      )
    }
    composable(ROUTE_MAIN_APP) {
      DriverMainDashboard(
        language = language,
        onToggleLanguage = {
          language = if (language == AppLanguage.ENGLISH) AppLanguage.NEPALI else AppLanguage.ENGLISH
        },
        onLogout = {
          navController.navigate(ROUTE_WELCOME) {
            popUpTo(0) { inclusive = true }
          }
        },
      )
    }
  }
}

@Composable
fun DriverMainDashboard(
  language: AppLanguage,
  onToggleLanguage: () -> Unit,
  onLogout: () -> Unit,
) {
  val innerNavController = rememberNavController()
  val navBackStackEntry by innerNavController.currentBackStackEntryAsState()
  val currentRoute = navBackStackEntry?.destination?.route ?: TAB_HOME
  val isNepali = language == AppLanguage.NEPALI

  val tabs =
    listOf(
      BottomNavTab(TAB_HOME, "Home", "गृह", Icons.Rounded.Home),
      BottomNavTab(TAB_REQUESTS, "Requests", "अनुरोध", Icons.Rounded.DirectionsCar),
      BottomNavTab(TAB_EARNINGS, "Earnings", "आम्दानी", Icons.Rounded.AccountBalanceWallet),
      BottomNavTab(TAB_HISTORY, "History", "इतिहास", Icons.Rounded.History),
      BottomNavTab(TAB_PROFILE, "Profile", "प्रोफाइल", Icons.Rounded.Person),
    )

  Scaffold(
    modifier = Modifier.fillMaxSize(),
    containerColor = MaterialTheme.colorScheme.background,
    bottomBar = {
      Surface(
        color = CharcoalSurface,
        tonalElevation = 8.dp,
      ) {
        NavigationBar(
          containerColor = CharcoalSurface,
          contentColor = CoralSoft,
        ) {
          tabs.forEach { tab ->
            val selected = currentRoute == tab.route
            NavigationBarItem(
              icon = { Icon(imageVector = tab.icon, contentDescription = null) },
              label = { Text(text = if (isNepali) tab.labelNe else tab.labelEn) },
              selected = selected,
              onClick = {
                if (!selected) {
                  innerNavController.navigate(tab.route) {
                    popUpTo(innerNavController.graph.findStartDestination().id) {
                      saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                  }
                }
              },
              colors =
                NavigationBarItemDefaults.colors(
                  selectedIconColor = ComposeColor(0xFF1A0A09),
                  selectedTextColor = CoralPrimary,
                  indicatorColor = CoralPrimary,
                  unselectedIconColor = TextSecondary,
                  unselectedTextColor = TextSecondary,
                ),
              modifier = Modifier.testTag("nav_tab_${tab.route}"),
            )
          }
        }
      }
    },
  ) { innerPadding ->
    NavHost(
      navController = innerNavController,
      startDestination = TAB_HOME,
      modifier = Modifier.padding(innerPadding),
    ) {
      composable(TAB_HOME) { DriverHomeDashboard(language = language) }
      composable(TAB_REQUESTS) { RequestsScreen(language = language) }
      composable(TAB_EARNINGS) { EarningsScreen(language = language) }
      composable(TAB_HISTORY) { HistoryScreen(language = language) }
      composable(TAB_PROFILE) {
        ProfileScreen(
          language = language,
          onToggleLanguage = onToggleLanguage,
          onLogout = onLogout,
        )
      }
    }
  }
}
