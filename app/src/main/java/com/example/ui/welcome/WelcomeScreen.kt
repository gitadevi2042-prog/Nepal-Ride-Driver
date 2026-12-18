package com.example.ui.welcome

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.i18n.AppLanguage
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.CharcoalSurface
import com.example.ui.theme.CoralPrimary
import com.example.ui.theme.CoralSoft
import com.example.ui.theme.DarkRedBorder
import com.example.ui.theme.DarkRedContainer
import com.example.ui.theme.ObsidianBackground
import com.example.ui.theme.StatusSuccess
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun WelcomeScreen(
  language: AppLanguage,
  onToggleLanguage: () -> Unit,
  onGetStarted: () -> Unit,
  onDriverLogin: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val isNepali = language == AppLanguage.NEPALI
  val scrollState = rememberScrollState()

  Box(
    modifier =
      modifier
        .fillMaxSize()
        .background(
          Brush.verticalGradient(
            colors = listOf(ObsidianBackground, Color(0xFF130E13), ObsidianBackground)
          )
        )
        .windowInsetsPadding(WindowInsets.safeDrawing)
  ) {
    Column(
      modifier =
        Modifier
          .fillMaxSize()
          .verticalScroll(scrollState)
          .padding(horizontal = 20.dp, vertical = 16.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Column(
        modifier = Modifier.fillMaxWidth().widthIn(max = 560.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
      ) {
        // Top Brand Header & Language Switcher (Matching Customer App Header Structure)
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Image(
              painter = painterResource(id = R.drawable.ic_nepal_ride_logo),
              contentDescription = stringResource(R.string.cd_brand_logo),
              modifier =
                Modifier
                  .size(44.dp)
                  .clip(CircleShape),
              contentScale = ContentScale.Fit,
            )
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
              Text(
                text = "PROJECT RIDE NEPAL",
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
              Surface(
                color = DarkRedContainer,
                shape = RoundedCornerShape(6.dp),
                border = BorderStroke(1.dp, DarkRedBorder),
              ) {
                Text(
                  text = if (isNepali) "चालक एप" else "DRIVER APP",
                  style = MaterialTheme.typography.labelSmall,
                  color = CoralSoft,
                  fontWeight = FontWeight.Bold,
                  letterSpacing = 1.sp,
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                )
              }
            }
          }

          Surface(
            onClick = onToggleLanguage,
            modifier = Modifier.testTag("language_toggle_button"),
            shape = RoundedCornerShape(14.dp),
            color = SurfaceElevated,
            border = BorderStroke(1.dp, BorderSubtle),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Icon(
                imageVector = Icons.Rounded.Language,
                contentDescription = "Switch language",
                tint = CoralPrimary,
                modifier = Modifier.size(18.dp),
              )
              Text(
                text = if (language == AppLanguage.ENGLISH) "नेपाली" else "EN",
                style = MaterialTheme.typography.labelLarge,
                color = TextPrimary,
              )
            }
          }
        }

        // Nepal City & Mountain Road Hero Illustration
        Box(
          modifier =
            Modifier
              .fillMaxWidth()
              .aspectRatio(16f / 10f)
              .clip(RoundedCornerShape(24.dp))
              .border(1.dp, BorderSubtle, RoundedCornerShape(24.dp))
        ) {
          Image(
            painter = painterResource(id = R.drawable.img_nepal_road_hero),
            contentDescription = stringResource(R.string.cd_nepal_hero),
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
          )
          Box(
            modifier =
              Modifier
                .fillMaxSize()
                .background(
                  Brush.verticalGradient(
                    colors =
                      listOf(
                        Color.Transparent,
                        Color.Transparent,
                        ObsidianBackground.copy(alpha = 0.75f),
                      )
                  )
                )
          )
          Surface(
            color = CharcoalSurface.copy(alpha = 0.9f),
            shape = RoundedCornerShape(50),
            border = BorderStroke(1.dp, DarkRedBorder),
            modifier = Modifier.align(Alignment.BottomStart).padding(14.dp),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Box(
                modifier = Modifier.size(8.dp).clip(CircleShape).background(StatusSuccess)
              )
              Text(
                text = if (isNepali) "अनलाइन ड्राइभर नेटवर्क • नेपाल" else "Live Driver Network • Nepal",
                style = MaterialTheme.typography.labelSmall,
                color = TextPrimary,
              )
            }
          }
        }

        // Main Heading & Subtitle (Strict Customer-App Aligned Layout)
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          Text(
            text = "Drive With PROJECT RIDE NEPAL",
            style = MaterialTheme.typography.displaySmall,
            color = TextPrimary,
          )
          Text(
            text = "Your journey across Nepal starts here. Go online, receive ride requests, and earn with transparency.",
            style = MaterialTheme.typography.bodyLarge,
            color = TextSecondary,
          )
        }

        // Exact Customer-App Style Route Cards (Pickup & Destination Simulation for Drivers)
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          Surface(
            color = CharcoalSurface,
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, BorderSubtle),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Row(
              modifier = Modifier.padding(16.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
              Box(
                modifier =
                  Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(DarkRedContainer),
                contentAlignment = Alignment.Center,
              ) {
                Icon(
                  imageVector = Icons.Rounded.LocationOn,
                  contentDescription = null,
                  tint = CoralPrimary,
                  modifier = Modifier.size(20.dp),
                )
              }
              Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                  text = if (isNepali) "तपाईंको हालको क्षेत्र" else "Your Operating Zone",
                  style = MaterialTheme.typography.labelSmall,
                  color = TextSecondary,
                )
                Text(
                  text = if (isNepali) "नेपालभरि सबै स्थानमा" else "All Over Nepal",
                  style = MaterialTheme.typography.titleMedium,
                  color = TextPrimary,
                  fontWeight = FontWeight.SemiBold,
                )
              }
            }
          }

          Surface(
            color = CharcoalSurface,
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, BorderSubtle),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Row(
              modifier = Modifier.padding(16.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
              Box(
                modifier =
                  Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(DarkRedContainer),
                contentAlignment = Alignment.Center,
              ) {
                Icon(
                  imageVector = Icons.Rounded.DirectionsCar,
                  contentDescription = null,
                  tint = StatusSuccess,
                  modifier = Modifier.size(20.dp),
                )
              }
              Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                  text = if (isNepali) "सवारी साधन स्थिति" else "Vehicle Authorization",
                  style = MaterialTheme.typography.labelSmall,
                  color = TextSecondary,
                )
                Text(
                  text = "Approved Bike & Car Categories",
                  style = MaterialTheme.typography.titleMedium,
                  color = TextPrimary,
                  fontWeight = FontWeight.SemiBold,
                )
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Primary Coral CTA: Get Started
        Button(
          onClick = onGetStarted,
          modifier =
            Modifier
              .fillMaxWidth()
              .height(56.dp)
              .testTag("get_started_button"),
          shape = RoundedCornerShape(16.dp),
          colors =
            ButtonDefaults.buttonColors(
              containerColor = CoralPrimary,
              contentColor = Color(0xFF1A0A09),
            ),
          contentPadding = PaddingValues(horizontal = 24.dp),
        ) {
          Text(
            text = if (isNepali) "सुरु गर्नुहोस्" else "Get Started",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
          )
          Spacer(modifier = Modifier.width(8.dp))
          Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
          )
        }

        // Secondary Action: Driver Login
        OutlinedButton(
          onClick = onDriverLogin,
          modifier =
            Modifier
              .fillMaxWidth()
              .height(54.dp)
              .testTag("driver_login_button"),
          shape = RoundedCornerShape(16.dp),
          border = BorderStroke(1.dp, DarkRedBorder),
          colors =
            ButtonDefaults.outlinedButtonColors(
              containerColor = CharcoalSurface,
              contentColor = TextPrimary,
            ),
        ) {
          Text(
            text = if (isNepali) "चालक लगइन" else "Driver Login",
            style = MaterialTheme.typography.labelLarge,
            color = CoralSoft,
          )
        }

        Spacer(modifier = Modifier.height(8.dp))
      }
    }
  }
}
