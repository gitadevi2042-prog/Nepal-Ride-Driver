package com.example.ui.dashboard

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.service.DriverLocation
import com.example.service.LocationTracker
import com.example.ui.i18n.AppLanguage
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.CharcoalSurface
import com.example.ui.theme.CoralPrimary
import com.example.ui.theme.CoralSoft
import com.example.ui.theme.DarkRedBorder
import com.example.ui.theme.DarkRedContainer
import com.example.data.firestore.FirestoreProvider
import com.example.data.repository.DriverRepository
import com.example.ui.theme.StatusSuccess
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlinx.coroutines.flow.collectLatest

enum class DriverStatus { OFFLINE, ONLINE, BUSY }

@Composable
fun DriverHomeDashboard(
  language: AppLanguage,
  modifier: Modifier = Modifier,
) {
  var driverStatus by remember { mutableStateOf<DriverStatus>(DriverStatus.ONLINE) }
  val isNepali = language == AppLanguage.NEPALI
  val context = LocalContext.current

  var hasLocationPermission by remember {
    mutableStateOf(
      ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) ==
        PackageManager.PERMISSION_GRANTED
    )
  }

  var currentLoc by remember {
    mutableStateOf(DriverLocation(27.7172, 85.3240, 5f, 0f, System.currentTimeMillis()))
  }

  val permissionLauncher =
    rememberLauncherForActivityResult(
      contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
      hasLocationPermission = granted
    }

  LaunchedEffect(Unit) {
    if (!hasLocationPermission) {
      permissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
    }
  }

  val firestore = remember { FirestoreProvider.get(context) }
  val driverRepo = remember { DriverRepository(firestore) }

  LaunchedEffect(driverStatus) {
    driverRepo.updateDriverOnlineStatus("driver_current", driverStatus == DriverStatus.ONLINE)
  }

  LaunchedEffect(driverStatus, hasLocationPermission) {
    if (driverStatus == DriverStatus.ONLINE && hasLocationPermission) {
      val tracker = LocationTracker(context)
      tracker.streamLiveLocation().collectLatest { loc ->
        currentLoc = loc
        driverRepo.updateDriverLocation("driver_current", loc.latitude, loc.longitude)
      }
    }
  }

  Column(
    modifier = modifier.fillMaxSize().padding(horizontal = 16.dp, vertical = 12.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    // Top Driver Profile & Notification Bar
    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween,
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Box(
          modifier =
            Modifier
              .size(50.dp)
              .clip(CircleShape)
              .background(DarkRedContainer)
              .border(2.dp, CoralPrimary, CircleShape),
          contentAlignment = Alignment.Center,
        ) {
          Text(
            text = "RT",
            style = MaterialTheme.typography.titleLarge,
            color = CoralSoft,
            fontWeight = FontWeight.Bold,
          )
        }

        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
          Text(
            text = if (isNepali) "नमस्कार, रमेश थापा" else "Namaste, Ramesh Thapa",
            style = MaterialTheme.typography.titleLarge,
            color = TextPrimary,
            fontWeight = FontWeight.Bold,
          )
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Icon(
              imageVector = Icons.Rounded.CheckCircle,
              contentDescription = null,
              tint = StatusSuccess,
              modifier = Modifier.size(14.dp),
            )
            Text(
              text = if (isNepali) "प्रमाणित चालक • BA 2 CHA 1234" else "Verified Driver • BA 2 CHA 1234",
              style = MaterialTheme.typography.labelSmall,
              color = TextSecondary,
            )
          }
        }
      }

      IconButton(
        onClick = {},
        modifier =
          Modifier
            .size(44.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(CharcoalSurface)
            .border(1.dp, BorderSubtle, RoundedCornerShape(12.dp)),
      ) {
        Icon(
          imageVector = Icons.Rounded.Notifications,
          contentDescription = "Notifications",
          tint = CoralPrimary,
          modifier = Modifier.size(20.dp),
        )
      }
    }

    // Online / Offline Availability Control Card
    Surface(
      color = CharcoalSurface,
      shape = RoundedCornerShape(20.dp),
      border =
        BorderStroke(
          1.dp,
          when (driverStatus) {
            DriverStatus.ONLINE -> StatusSuccess.copy(alpha = 0.6f)
            DriverStatus.BUSY -> CoralPrimary.copy(alpha = 0.6f)
            DriverStatus.OFFLINE -> BorderSubtle
          }
        ),
      modifier = Modifier.fillMaxWidth().testTag("availability_card"),
    ) {
      Row(
        modifier = Modifier.padding(18.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Text(
            text =
              when (driverStatus) {
                DriverStatus.ONLINE -> if (isNepali) "तपाईं अनलाइन हुनुहुन्छ (GPS लाइभ)" else "You are ONLINE (Live GPS)"
                DriverStatus.BUSY -> if (isNepali) "राइडमा व्यस्त हुनुहुन्छ" else "Currently on Ride (BUSY)"
                DriverStatus.OFFLINE -> if (isNepali) "तपाईं अफलाइन हुनुहुन्छ" else "You are OFFLINE"
              },
            style = MaterialTheme.typography.titleMedium,
            color =
              when (driverStatus) {
                DriverStatus.ONLINE -> StatusSuccess
                DriverStatus.BUSY -> CoralPrimary
                DriverStatus.OFFLINE -> TextSecondary
              },
            fontWeight = FontWeight.Bold,
          )
          Text(
            text =
              when (driverStatus) {
                DriverStatus.ONLINE -> if (isNepali) "सक्रिय GPS मार्फत नजिकैका राइडहरू प्राप्त हुँदैछन्" else "Broadcasting live GPS location for nearby rides"
                DriverStatus.BUSY -> if (isNepali) "सक्रिय राइड पूरा भएपछि अर्को आउनेछ" else "Completing active trip"
                DriverStatus.OFFLINE -> if (isNepali) "राइडहरू प्राप्त गर्न अनलाइन जानुहोस्" else "Go online to start broadcasting location"
              },
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary,
          )
        }

        Switch(
          checked = driverStatus != DriverStatus.OFFLINE,
          onCheckedChange = { checked ->
            driverStatus = if (checked) DriverStatus.ONLINE else DriverStatus.OFFLINE
            if (!hasLocationPermission && checked) {
              permissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
            }
          },
          colors =
            SwitchDefaults.colors(
              checkedThumbColor = Color.White,
              checkedTrackColor = StatusSuccess,
              uncheckedThumbColor = TextSecondary,
              uncheckedTrackColor = SurfaceElevated,
            ),
          modifier = Modifier.testTag("online_offline_switch"),
        )
      }
    }

    // Today's Earnings & Stats Row
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      StatCard(
        title = if (isNepali) "आजको आम्दानी" else "Today's Earnings",
        value = "रू 2,450",
        subtitle = "8 rides completed",
        modifier = Modifier.weight(1f),
      )
      StatCard(
        title = if (isNepali) "चालक रेटिङ" else "Driver Rating",
        value = "4.88 ★",
        subtitle = "142 reviews",
        modifier = Modifier.weight(1f),
      )
    }

    // Live GPS & Map Radar Card with Real Coordinates
    Surface(
      color = CharcoalSurface,
      shape = RoundedCornerShape(20.dp),
      border = BorderStroke(1.dp, BorderSubtle),
      modifier = Modifier.fillMaxWidth().weight(1f),
    ) {
      Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Icon(
              imageVector = Icons.Rounded.LocationOn,
              contentDescription = null,
              tint = if (driverStatus == DriverStatus.ONLINE) StatusSuccess else CoralPrimary,
              modifier = Modifier.size(20.dp),
            )
            Text(
              text = if (isNepali) "लाइभ GPS ट्र्याकिङ र म्याप" else "Live GPS & Map Integration",
              style = MaterialTheme.typography.titleMedium,
              color = TextPrimary,
              fontWeight = FontWeight.Bold,
            )
          }
          Surface(
            color = if (driverStatus == DriverStatus.ONLINE) DarkRedContainer else SurfaceElevated,
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, if (driverStatus == DriverStatus.ONLINE) StatusSuccess else DarkRedBorder),
          ) {
            Text(
              text = if (driverStatus == DriverStatus.ONLINE) "GPS Tracking Active" else "Paused (Offline)",
              style = MaterialTheme.typography.labelSmall,
              color = if (driverStatus == DriverStatus.ONLINE) StatusSuccess else TextSecondary,
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            )
          }
        }

        Box(
          modifier =
            Modifier
              .fillMaxWidth()
              .height(130.dp)
              .clip(RoundedCornerShape(14.dp))
              .background(
                Brush.linearGradient(
                  colors = listOf(SurfaceElevated, DarkRedContainer.copy(alpha = 0.6f), SurfaceElevated)
                )
              ),
          contentAlignment = Alignment.Center,
        ) {
          Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Icon(
              imageVector = Icons.Rounded.DirectionsCar,
              contentDescription = null,
              tint = CoralPrimary,
              modifier = Modifier.size(36.dp),
            )
            Text(
              text = "Lat: %.4f, Lng: %.4f".format(currentLoc.latitude, currentLoc.longitude),
              style = MaterialTheme.typography.bodyMedium,
              color = TextPrimary,
              fontWeight = FontWeight.SemiBold,
            )
            Text(
              text = "Accuracy: %.1fm • Speed: %.1f m/s".format(currentLoc.accuracyMeters, currentLoc.speedMps),
              style = MaterialTheme.typography.labelSmall,
              color = CoralSoft,
            )
          }
        }

        Button(
          onClick = { driverStatus = DriverStatus.BUSY },
          modifier = Modifier.fillMaxWidth().height(48.dp),
          shape = RoundedCornerShape(12.dp),
          colors = ButtonDefaults.buttonColors(containerColor = SurfaceElevated),
        ) {
          Text(
            text = if (isNepali) "सिमुलेटेड राइड अनुरोध परीक्षण गर्नुहोस्" else "Simulate Incoming Ride Request",
            style = MaterialTheme.typography.labelLarge,
            color = CoralSoft,
          )
        }
      }
    }
  }
}

@Composable
private fun StatCard(
  title: String,
  value: String,
  subtitle: String,
  modifier: Modifier = Modifier,
) {
  Surface(
    color = CharcoalSurface,
    shape = RoundedCornerShape(18.dp),
    border = BorderStroke(1.dp, BorderSubtle),
    modifier = modifier,
  ) {
    Column(
      modifier = Modifier.padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
      Text(
        text = title,
        style = MaterialTheme.typography.bodyMedium,
        color = TextSecondary,
      )
      Text(
        text = value,
        style = MaterialTheme.typography.headlineMedium,
        color = TextPrimary,
        fontWeight = FontWeight.Bold,
      )
      Text(
        text = subtitle,
        style = MaterialTheme.typography.labelSmall,
        color = CoralSoft,
      )
    }
  }
}
