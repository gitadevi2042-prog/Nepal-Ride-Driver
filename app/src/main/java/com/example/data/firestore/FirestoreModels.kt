package com.example.data.firestore

import com.google.firebase.firestore.PropertyName

data class RideDocument(
  @get:PropertyName("rideId") @set:PropertyName("rideId") var rideId: String = "",
  @get:PropertyName("customerId") @set:PropertyName("customerId") var customerId: String = "",
  @get:PropertyName("customerName") @set:PropertyName("customerName") var customerName: String = "",
  @get:PropertyName("pickup") @set:PropertyName("pickup") var pickup: String = "",
  @get:PropertyName("destination") @set:PropertyName("destination") var destination: String = "",
  @get:PropertyName("fare") @set:PropertyName("fare") var fare: Double = 0.0,
  @get:PropertyName("paymentMethod") @set:PropertyName("paymentMethod") var paymentMethod: String = "CASH",
  @get:PropertyName("paymentStatus") @set:PropertyName("paymentStatus") var paymentStatus: String = "PENDING",
  @get:PropertyName("status") @set:PropertyName("status") var status: String = "CREATED",
  @get:PropertyName("driverId") @set:PropertyName("driverId") var driverId: String? = null,
  @get:PropertyName("driverName") @set:PropertyName("driverName") var driverName: String? = null,
  @get:PropertyName("ridePin") @set:PropertyName("ridePin") var ridePin: String = "",
  @get:PropertyName("createdAt") @set:PropertyName("createdAt") var createdAt: Long = System.currentTimeMillis(),
  @get:PropertyName("completedAt") @set:PropertyName("completedAt") var completedAt: Long? = null,
)

data class DriverDocument(
  @get:PropertyName("driverId") @set:PropertyName("driverId") var driverId: String = "",
  @get:PropertyName("fullName") @set:PropertyName("fullName") var fullName: String = "",
  @get:PropertyName("mobile") @set:PropertyName("mobile") var mobile: String = "",
  @get:PropertyName("email") @set:PropertyName("email") var email: String = "",
  @get:PropertyName("status") @set:PropertyName("status") var status: String = "APPROVED",
  @get:PropertyName("isOnline") @set:PropertyName("isOnline") var isOnline: Boolean = true,
  @get:PropertyName("rating") @set:PropertyName("rating") var rating: Double = 4.88,
  @get:PropertyName("totalRides") @set:PropertyName("totalRides") var totalRides: Int = 142,
  @get:PropertyName("currentLat") @set:PropertyName("currentLat") var currentLat: Double? = 27.7172,
  @get:PropertyName("currentLng") @set:PropertyName("currentLng") var currentLng: Double? = 85.3240,
)

data class VehicleDocument(
  @get:PropertyName("vehicleId") @set:PropertyName("vehicleId") var vehicleId: String = "",
  @get:PropertyName("driverId") @set:PropertyName("driverId") var driverId: String = "",
  @get:PropertyName("vehicleType") @set:PropertyName("vehicleType") var vehicleType: String = "BIKE",
  @get:PropertyName("brandModel") @set:PropertyName("brandModel") var brandModel: String = "",
  @get:PropertyName("registrationNumber") @set:PropertyName("registrationNumber") var registrationNumber: String = "",
  @get:PropertyName("approvalStatus") @set:PropertyName("approvalStatus") var approvalStatus: String = "APPROVED",
)

data class ChatMessage(
  @get:PropertyName("messageId") @set:PropertyName("messageId") var messageId: String = "",
  @get:PropertyName("rideId") @set:PropertyName("rideId") var rideId: String = "",
  @get:PropertyName("senderId") @set:PropertyName("senderId") var senderId: String = "",
  @get:PropertyName("senderRole") @set:PropertyName("senderRole") var senderRole: String = "DRIVER",
  @get:PropertyName("text") @set:PropertyName("text") var text: String = "",
  @get:PropertyName("timestamp") @set:PropertyName("timestamp") var timestamp: Long = System.currentTimeMillis(),
)

data class WalletTransactionDocument(
  @get:PropertyName("transactionId") @set:PropertyName("transactionId") var transactionId: String = "",
  @get:PropertyName("driverId") @set:PropertyName("driverId") var driverId: String = "",
  @get:PropertyName("rideId") @set:PropertyName("rideId") var rideId: String = "",
  @get:PropertyName("amount") @set:PropertyName("amount") var amount: Double = 0.0,
  @get:PropertyName("type") @set:PropertyName("type") var type: String = "FARE_CREDIT",
  @get:PropertyName("status") @set:PropertyName("status") var status: String = "SETTLED",
  @get:PropertyName("timestamp") @set:PropertyName("timestamp") var timestamp: Long = System.currentTimeMillis(),
)
