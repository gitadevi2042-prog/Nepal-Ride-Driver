package com.example.ui.dashboard

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.Logout
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.i18n.AppLanguage
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.CharcoalSurface
import com.example.ui.theme.CoralPrimary
import com.example.ui.theme.CoralSoft
import com.example.ui.theme.DarkRedBorder
import com.example.ui.theme.DarkRedContainer
import com.example.ui.theme.StatusSuccess
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun ProfileScreen(
  language: AppLanguage,
  onToggleLanguage: () -> Unit,
  onLogout: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val isNepali = language == AppLanguage.NEPALI

  Column(
    modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    Text(
      text = if (isNepali) "चालक प्रोफाइल र सवारी" else "Driver Profile & Vehicle",
      style = MaterialTheme.typography.displaySmall,
      color = TextPrimary,
    )

    Surface(
      color = CharcoalSurface,
      shape = RoundedCornerShape(20.dp),
      border = BorderStroke(1.dp, BorderSubtle),
      modifier = Modifier.fillMaxWidth(),
    ) {
      Column(
        modifier = Modifier.padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(text = "Ramesh Thapa", style = MaterialTheme.typography.titleLarge, color = TextPrimary, fontWeight = FontWeight.Bold)
            Text(text = "+977 9812345678", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
          }
          Surface(
            color = DarkRedContainer,
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, DarkRedBorder),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = StatusSuccess, modifier = Modifier.size(14.dp))
              Text(text = "Approved", style = MaterialTheme.typography.labelSmall, color = CoralSoft)
            }
          }
        }
      }
    }

    Surface(
      color = CharcoalSurface,
      shape = RoundedCornerShape(20.dp),
      border = BorderStroke(1.dp, BorderSubtle),
      modifier = Modifier.fillMaxWidth(),
    ) {
      Column(
        modifier = Modifier.padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        Text(text = if (isNepali) "सवारी विवरण" else "Vehicle Details", style = MaterialTheme.typography.titleMedium, color = TextPrimary, fontWeight = FontWeight.Bold)
        Text(text = "Bajaj Pulsar 150cc • Black & Red", style = MaterialTheme.typography.bodyLarge, color = TextSecondary)
        Text(text = "Registration Plate: BA 2 CHA 1234", style = MaterialTheme.typography.bodyLarge, color = TextPrimary, fontWeight = FontWeight.SemiBold)
        Text(text = "Bluebook & Insurance: Verified by Admin", style = MaterialTheme.typography.bodyMedium, color = StatusSuccess)
      }
    }

    // Language & Settings
    Surface(
      color = CharcoalSurface,
      shape = RoundedCornerShape(20.dp),
      border = BorderStroke(1.dp, BorderSubtle),
      modifier = Modifier.fillMaxWidth(),
    ) {
      Column(
        modifier = Modifier.padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        Text(text = if (isNepali) "भाषा र सेटिंग्स" else "Language & Preferences", style = MaterialTheme.typography.titleMedium, color = TextPrimary, fontWeight = FontWeight.Bold)
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(Icons.Rounded.Language, contentDescription = null, tint = CoralPrimary)
            Text(text = if (isNepali) "भाषा (Language)" else "App Language", style = MaterialTheme.typography.bodyLarge, color = TextPrimary)
          }
          TextButton(onClick = onToggleLanguage) {
            Text(text = if (isNepali) "नेपाली (Switch to EN)" else "English (नेपालीमा बदल्नुहोस्)", color = CoralSoft, fontWeight = FontWeight.Bold)
          }
        }
      }
    }

    Button(
      onClick = onLogout,
      modifier = Modifier.fillMaxWidth().height(52.dp),
      shape = RoundedCornerShape(16.dp),
      colors = ButtonDefaults.buttonColors(containerColor = SurfaceElevated, contentColor = CoralSoft),
      border = BorderStroke(1.dp, DarkRedBorder),
    ) {
      Icon(Icons.Rounded.Logout, contentDescription = null, modifier = Modifier.size(18.dp))
      Text(text = if (isNepali) "लग आउट गर्नुहोस्" else "Log Out", fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 8.dp))
    }
  }
}
