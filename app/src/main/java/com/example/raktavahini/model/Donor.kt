package com.example.raktavahini.model

data class Donor(
    var name: String = "",
    var bloodGroup: String = "",
    var location: String = "",
    var lastDonationDate: Long = 0L,
    var phone: String = ""
)