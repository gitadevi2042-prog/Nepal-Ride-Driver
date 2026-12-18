package com.example.data.repository

import com.example.data.firestore.WalletTransactionDocument
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class WalletRepository(
  private val firestore: FirebaseFirestore
) {
  private val transactionsCollection = firestore.collection("wallet_transactions")

  fun streamDriverTransactions(driverId: String): Flow<List<WalletTransactionDocument>> = callbackFlow {
    val subscription =
      transactionsCollection
        .whereEqualTo("driverId", driverId)
        .orderBy("timestamp", Query.Direction.DESCENDING)
        .addSnapshotListener { snapshot, error ->
          if (error != null) {
            trySend(emptyList())
            return@addSnapshotListener
          }
          if (snapshot != null) {
            val list = snapshot.toObjects(WalletTransactionDocument::class.java)
            trySend(list)
          }
        }
    awaitClose { subscription.remove() }
  }

  suspend fun recordRidePayment(
    driverId: String,
    rideId: String,
    fare: Double,
    commissionRate: Double = 0.10
  ): Result<Boolean> {
    return try {
      val now = System.currentTimeMillis()
      val fareTx =
        WalletTransactionDocument(
          transactionId = "TX_FARE_${rideId}_${now}",
          driverId = driverId,
          rideId = rideId,
          amount = fare,
          type = "FARE_CREDIT",
          status = "SETTLED",
          timestamp = now,
        )

      val commissionAmount = fare * commissionRate
      val commTx =
        WalletTransactionDocument(
          transactionId = "TX_COMM_${rideId}_${now}",
          driverId = driverId,
          rideId = rideId,
          amount = -commissionAmount,
          type = "COMMISSION_DEBIT",
          status = "SETTLED",
          timestamp = now + 1,
        )

      firestore.runBatch { batch ->
        batch.set(transactionsCollection.document(fareTx.transactionId), fareTx)
        batch.set(transactionsCollection.document(commTx.transactionId), commTx)
      }.await()

      Result.success(true)
    } catch (e: Exception) {
      Result.failure(e)
    }
  }
}
