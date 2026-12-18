package com.example.data.repository

import com.example.data.firestore.DriverDocument
import com.example.data.firestore.VehicleDocument
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class DriverRepository(
  private val firestore: FirebaseFirestore
) {
  private val driversCollection = firestore.collection("drivers")
  private val vehiclesCollection = firestore.collection("vehicles")

  suspend fun getDriverProfile(driverId: String): Result<DriverDocument?> {
    return try {
      val doc = driversCollection.document(driverId).get().await()
      val driver = doc.toObject(DriverDocument::class.java)
      Result.success(driver)
    } catch (e: Exception) {
      Result.failure(e)
    }
  }

  suspend fun updateDriverOnlineStatus(driverId: String, isOnline: Boolean): Result<Boolean> {
    return try {
      driversCollection.document(driverId).update("isOnline", isOnline).await()
      Result.success(true)
    } catch (e: Exception) {
      Result.failure(e)
    }
  }

  suspend fun updateDriverLocation(driverId: String, lat: Double, lng: Double): Result<Boolean> {
    return try {
      driversCollection.document(driverId).update(
        mapOf(
          "currentLat" to lat,
          "currentLng" to lng,
        )
      ).await()
      Result.success(true)
    } catch (e: Exception) {
      Result.failure(e)
    }
  }

  suspend fun registerDriverProfile(driver: DriverDocument): Result<Boolean> {
    return try {
      driversCollection.document(driver.driverId).set(driver).await()
      Result.success(true)
    } catch (e: Exception) {
      Result.failure(e)
    }
  }

  suspend fun registerVehicle(vehicle: VehicleDocument): Result<Boolean> {
    return try {
      vehiclesCollection.document(vehicle.vehicleId).set(vehicle).await()
      Result.success(true)
    } catch (e: Exception) {
      Result.failure(e)
    }
  }
}
