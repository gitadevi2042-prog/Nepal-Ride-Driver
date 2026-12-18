package com.example.ui.dashboard

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.i18n.AppLanguage
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.CharcoalSurface
import com.example.ui.theme.CoralSoft
import com.example.ui.theme.StatusSuccess
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

data class RideHistoryItem(
  val id: String,
  val date: String,
  val route: String,
  val fare: String,
  val paymentMethod: String,
  val status: String,
)

@Composable
fun HistoryScreen(
  language: AppLanguage,
  modifier: Modifier = Modifier,
) {
  val isNepali = language == AppLanguage.NEPALI
  val mockRides =
    listOf(
      RideHistoryItem("#RP-9842", "Today, 11:30 AM", "Thamel -> Patan Durbar Square", "रू 480", "Cash", "Completed"),
      RideHistoryItem("#RP-9839", "Today, 09:15 AM", "Boudhanath -> Durbar Marg", "रू 620", "Online", "Completed"),
      RideHistoryItem("#RP-9821", "Yesterday, 04:45 PM", "Jawalakhel -> Thamel", "रू 550", "Cash", "Completed"),
      RideHistoryItem("#RP-9810", "Yesterday, 02:10 PM", "Koteswor -> Airport", "रू 350", "Online", "Completed"),
    )

  Column(
    modifier = modifier.fillMaxSize().padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    Text(
      text = if (isNepali) "राइड इतिहास" else "Ride History",
      style = MaterialTheme.typography.displaySmall,
      color = TextPrimary,
    )

    LazyColumn(
      verticalArrangement = Arrangement.spacedBy(12.dp),
      modifier = Modifier.fillMaxSize(),
    ) {
      items(mockRides) { ride ->
        Surface(
          color = CharcoalSurface,
          shape = RoundedCornerShape(16.dp),
          border = BorderStroke(1.dp, BorderSubtle),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
              Text(text = ride.id, style = MaterialTheme.typography.titleMedium, color = CoralSoft, fontWeight = FontWeight.Bold)
              Text(text = ride.fare, style = MaterialTheme.typography.titleMedium, color = StatusSuccess, fontWeight = FontWeight.Bold)
            }
            Text(text = ride.route, style = MaterialTheme.typography.bodyLarge, color = TextPrimary)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
              Text(text = ride.date, style = MaterialTheme.typography.labelSmall, color = TextSecondary)
              Text(text = "${ride.paymentMethod} • ${ride.status}", style = MaterialTheme.typography.labelSmall, color = CoralSoft)
            }
          }
        }
      }
    }
  }
}
