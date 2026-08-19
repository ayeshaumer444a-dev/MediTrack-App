package com.example.meditrack.model

data class Medicine(
    val id: Int,
    val medicineName: String,
    val dosage: String,
    val time: String,
    val day: String,
    val status: String,
    val category: String
)