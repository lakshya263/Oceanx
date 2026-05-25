package com.example.oceanx.ui

import com.example.oceanx.model.Order

object DummyData {
    val orders = listOf(
        Order(
            id = "#ORD12345",
            vehicleName = "Four Wheeler",
            dateTime = "05 Feb, 4:46 PM",
            pickupAddress = "741, Gumanwara",
            dropAddress = "00, Main Rd, Shivaji Nagar, Jhansi, Uttar Pradesh 284001, India",
            amount = "₹ 229.0",
            status = "CANCELLED"
        ),
        Order(
            id = "#ORD12346",
            vehicleName = "Four Wheeler",
            dateTime = "05 Feb, 4:46 PM",
            pickupAddress = "741, Gumanwara",
            dropAddress = "00, Main Rd, Shivaji Nagar, Jhansi, Uttar Pradesh 284001, India",
            amount = "₹ 229.0",
            status = "CANCELLED"
        ),
        Order(
            id = "#ORD12347",
            vehicleName = "Four Wheeler",
            dateTime = "05 Feb, 4:46 PM",
            pickupAddress = "332, Gumanwara",
            dropAddress = "GC72+GGV, Kamrari, Madhya Pradesh 475661, India",
            amount = "₹ 1515.0",
            status = "CANCELLED"
        ),
        Order(
            id = "#ORD12348",
            vehicleName = "Four Wheeler",
            dateTime = "05 Feb, 4:46 PM",
            pickupAddress = "332, Gumanwara",
            dropAddress = "GC72+GGV, Kamrari, Madhya Pradesh 475661, India",
            amount = "₹ 1634.0",
            status = "CANCELLED"
        )
    )
}