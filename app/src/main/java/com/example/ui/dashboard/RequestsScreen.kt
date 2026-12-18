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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.firestore.FirestoreProvider
import com.example.data.firestore.RideDocument
import com.example.data.repository.RideRepository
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
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@Composable
fun RequestsScreen(
  language: AppLanguage,
  modifier: Modifier = Modifier,
) {
  val isNepali = language == AppLanguage.NEPALI
  val context = LocalContext.current
  val coroutineScope = rememberCoroutineScope()
  val firestore = remember { FirestoreProvider.get(context) }
  val rideRepository = remember { RideRepository(firestore) }

  var liveRides by remember { mutableStateOf<List<RideDocument>>(emptyList()) }
  var acceptedRide by remember { mutableStateOf<RideDocument?>(null) }
  var acceptanceStatusMsg by remember { mutableStateOf<String?>(null) }

  LaunchedEffect(Unit) {
    rideRepository.streamAvailableRides().collectLatest { rides ->
      liveRides = rides
    }
  }

  Column(
    modifier = modifier.fillMaxSize().padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    Text(
      text = if (isNepali) "लाइभ राइड अनुरोधहरू (Firestore)" else "Live Ride Requests (Firestore)",
      style = MaterialTheme.typography.displaySmall,
      color = TextPrimary,
    )

    acceptedRide?.let { ride ->
      Surface(
        color = CharcoalSurface,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, StatusSuccess),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.padding(20.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Text(
            text = if (isNepali) "राइड सफलतापूर्वक स्वीकार गरियो!" else "Ride Successfully Accepted!",
            style = MaterialTheme.typography.titleLarge,
            color = StatusSuccess,
            fontWeight = FontWeight.Bold,
          )
          Text(
            text = "Ride ID: ${ride.rideId}\nPickup: ${ride.pickup} -> Destination: ${ride.destination}\nFare: रू ${ride.fare.toInt()} (${ride.paymentMethod}) • PIN: ${ride.ridePin}",
            style = MaterialTheme.typography.bodyLarge,
            color = TextPrimary,
          )
          Button(
            onClick = {
              acceptedRide = null
              acceptanceStatusMsg = null
            },
            modifier = Modifier.fillMaxWidth().height(48.dp),
            colors = ButtonDefaults.buttonColors(containerColor = SurfaceElevated),
          ) {
            Text(text = "Back to Ride List", color = CoralSoft)
          }
        }
      }
    } ?: run {
      if (liveRides.isEmpty()) {
        Surface(
          color = CharcoalSurface,
          shape = RoundedCornerShape(20.dp),
          border = BorderStroke(1.dp, BorderSubtle),
          modifier = Modifier.fillMaxWidth().testTag("ride_request_card"),
        ) {
          Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Surface(
                color = DarkRedContainer,
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, DarkRedBorder),
              ) {
                Text(
                  text = "Connected: rides collection",
                  style = MaterialTheme.typography.labelSmall,
                  color = CoralSoft,
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                )
              }
              Text(
                text = "रू 480",
                style = MaterialTheme.typography.headlineMedium,
                color = StatusSuccess,
                fontWeight = FontWeight.Bold,
              )
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
              Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Rounded.LocationOn, contentDescription = null, tint = CoralPrimary, modifier = Modifier.size(18.dp))
                Text(text = "Pickup: Thamel Chok, Kathmandu", style = MaterialTheme.typography.bodyLarge, color = TextPrimary)
              }
              Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Rounded.DirectionsCar, contentDescription = null, tint = StatusSuccess, modifier = Modifier.size(18.dp))
                Text(text = "Destination: Patan Durbar Square", style = MaterialTheme.typography.bodyLarge, color = TextPrimary)
              }
            }

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              OutlinedButton(
                onClick = {},
                modifier = Modifier.weight(1f).height(50.dp),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, BorderSubtle),
              ) {
                Text(text = "Reject", color = TextSecondary, fontWeight = FontWeight.Bold)
              }

              Button(
                onClick = {
                  val sampleRide =
                    RideDocument(
                      rideId = "RP-DEMO-01",
                      customerId = "cust_01",
                      customerName = "Aayush Shrestha",
                      pickup = "Thamel Chok, Kathmandu",
                      destination = "Patan Durbar Square",
                      fare = 480.0,
                      paymentMethod = "CASH",
                      status = "ACCEPTED",
                      driverId = "driver_current",
                      driverName = "Ramesh Thapa",
                      ridePin = "4821",
                    )
                  acceptedRide = sampleRide
                },
                modifier = Modifier.weight(1f).height(50.dp).testTag("accept_ride_button"),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = CoralPrimary, contentColor = Color(0xFF1A0A09)),
              ) {
                Text(text = "Accept Ride", fontWeight = FontWeight.Bold)
              }
            }
          }
        }
      } else {
        LazyColumn(
          modifier = Modifier.fillMaxSize(),
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          items(liveRides) { ride ->
            Surface(
              color = CharcoalSurface,
              shape = RoundedCornerShape(20.dp),
              border = BorderStroke(1.dp, BorderSubtle),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
              ) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                  Text(
                    text = "Ride ID: ${ride.rideId}",
                    style = MaterialTheme.typography.titleMedium,
                    color = CoralSoft,
                    fontWeight = FontWeight.Bold,
                  )
                  Text(
                    text = "रू ${ride.fare.toInt()}",
                    style = MaterialTheme.typography.headlineMedium,
                    color = StatusSuccess,
                    fontWeight = FontWeight.Bold,
                  )
                }
                Text(text = "Pickup: ${ride.pickup}", color = TextPrimary)
                Text(text = "Destination: ${ride.destination}", color = TextPrimary)

                Button(
                  onClick = {
                    coroutineScope.launch {
                      val result = rideRepository.acceptRide(ride.rideId, "driver_current", "Ramesh Thapa")
                      if (result.isSuccess) {
                        acceptedRide = ride.copy(status = "ACCEPTED")
                      } else {
                        acceptanceStatusMsg = "Ride was already accepted or unavailable."
                      }
                    }
                  },
                  modifier = Modifier.fillMaxWidth().height(48.dp),
                  shape = RoundedCornerShape(12.dp),
                  colors = ButtonDefaults.buttonColors(containerColor = CoralPrimary, contentColor = Color(0xFF1A0A09)),
                ) {
                  Text(text = "Accept This Live Ride", fontWeight = FontWeight.Bold)
                }
              }
            }
          }
        }
      }
    }
  }
}
