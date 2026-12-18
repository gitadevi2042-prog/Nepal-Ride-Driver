package com.example.service

import android.annotation.SuppressLint
import android.content.Context
import android.os.Looper
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

data class DriverLocation(
  val latitude: Double,
  val longitude: Double,
  val accuracyMeters: Float,
  val speedMps: Float,
  val timestampMs: Long,
)

class LocationTracker(context: Context) {
  private val fusedClient: FusedLocationProviderClient =
    LocationServices.getFusedLocationProviderClient(context)

  @SuppressLint("MissingPermission")
  fun streamLiveLocation(intervalMs: Long = 5000L): Flow<DriverLocation> = callbackFlow {
    val request =
      LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, intervalMs)
        .setMinUpdateIntervalMillis(intervalMs / 2)
        .setMaxUpdateDelayMillis(intervalMs * 2)
        .build()

    val callback =
      object : LocationCallback() {
        override fun onLocationResult(result: LocationResult) {
          result.lastLocation?.let { loc ->
            trySend(
              DriverLocation(
                latitude = loc.latitude,
                longitude = loc.longitude,
                accuracyMeters = loc.accuracy,
                speedMps = loc.speed,
                timestampMs = loc.time,
              )
            )
          }
        }
      }

    try {
      fusedClient.requestLocationUpdates(request, callback, Looper.getMainLooper())
    } catch (e: Exception) {
      // Fallback default coordinates for Kathmandu if GPS throws error
      trySend(
        DriverLocation(
          latitude = 27.7172,
          longitude = 85.3240,
          accuracyMeters = 10f,
          speedMps = 0f,
          timestampMs = System.currentTimeMillis(),
        )
      )
    }

    awaitClose {
      fusedClient.removeLocationUpdates(callback)
    }
  }
}
