package com.example.oceanx.model

data class Order(
    val id: String,
    val vehicleName: String,
    val dateTime: String,
    val pickupAddress: String,
    val dropAddress: String,
    val amount: String,
    val status: String

)