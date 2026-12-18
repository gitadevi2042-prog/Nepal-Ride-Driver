package com.example.data.repository

import com.example.data.firestore.RideDocument
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class RideRepository(
  private val firestore: FirebaseFirestore
) {
  private val ridesCollection = firestore.collection("rides")

  fun streamAvailableRides(): Flow<List<RideDocument>> = callbackFlow {
    val subscription =
      ridesCollection
        .whereEqualTo("status", "CREATED")
        .orderBy("createdAt", Query.Direction.DESCENDING)
        .addSnapshotListener { snapshot, error ->
          if (error != null) {
            trySend(emptyList())
            return@addSnapshotListener
          }
          if (snapshot != null) {
            val list = snapshot.toObjects(RideDocument::class.java)
            trySend(list)
          }
        }
    awaitClose { subscription.remove() }
  }

  suspend fun acceptRide(rideId: String, driverId: String, driverName: String): Result<Boolean> {
    return try {
      firestore.runTransaction { transaction ->
        val docRef = ridesCollection.document(rideId)
        val snapshot = transaction.get(docRef)
        val status = snapshot.getString("status")
        if (status == "CREATED") {
          transaction.update(
            docRef,
            mapOf(
              "status" to "ACCEPTED",
              "driverId" to driverId,
              "driverName" to driverName,
            )
          )
          true
        } else {
          false
        }
      }.await()
      Result.success(true)
    } catch (e: Exception) {
      Result.failure(e)
    }
  }

  suspend fun updateRideStatus(rideId: String, newStatus: String): Result<Boolean> {
    return try {
      ridesCollection.document(rideId).update("status", newStatus).await()
      Result.success(true)
    } catch (e: Exception) {
      Result.failure(e)
    }
  }

  suspend fun verifyAndStartRide(rideId: String, enteredPin: String): Result<Boolean> {
    return try {
      val docRef = ridesCollection.document(rideId)
      val snapshot = docRef.get().await()
      val actualPin = snapshot.getString("ridePin") ?: ""
      if (actualPin == enteredPin) {
        docRef.update("status", "RIDE_STARTED").await()
        Result.success(true)
      } else {
        Result.failure(IllegalArgumentException("Invalid Ride PIN"))
      }
    } catch (e: Exception) {
      Result.failure(e)
    }
  }

  suspend fun completeRide(rideId: String): Result<Boolean> {
    return try {
      ridesCollection.document(rideId).update("status", "RIDE_COMPLETED").await()
      Result.success(true)
    } catch (e: Exception) {
      Result.failure(e)
    }
  }

  suspend fun cancelRide(rideId: String): Result<Boolean> {
    return try {
      ridesCollection.document(rideId).update("status", "CANCELLED").await()
      Result.success(true)
    } catch (e: Exception) {
      Result.failure(e)
    }
  }
}
