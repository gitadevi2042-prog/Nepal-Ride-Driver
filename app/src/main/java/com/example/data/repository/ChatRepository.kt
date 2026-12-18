package com.example.data.repository

import com.example.data.firestore.ChatMessage
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class ChatRepository(
  private val firestore: FirebaseFirestore
) {
  fun streamMessages(rideId: String): Flow<List<ChatMessage>> = callbackFlow {
    val subscription =
      firestore
        .collection("rides")
        .document(rideId)
        .collection("messages")
        .orderBy("timestamp", Query.Direction.ASCENDING)
        .addSnapshotListener { snapshot, error ->
          if (error != null) {
            trySend(emptyList())
            return@addSnapshotListener
          }
          if (snapshot != null) {
            val list = snapshot.toObjects(ChatMessage::class.java)
            trySend(list)
          }
        }
    awaitClose { subscription.remove() }
  }

  suspend fun sendMessage(rideId: String, message: ChatMessage): Result<Boolean> {
    return try {
      val docRef =
        firestore
          .collection("rides")
          .document(rideId)
          .collection("messages")
          .document(message.messageId.ifBlank { System.currentTimeMillis().toString() })
      docRef.set(message).await()
      Result.success(true)
    } catch (e: Exception) {
      Result.failure(e)
    }
  }
}
