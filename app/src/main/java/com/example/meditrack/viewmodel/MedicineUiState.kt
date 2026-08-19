package com.example.meditrack.viewmodel

import com.example.meditrack.model.Medicine

sealed class MedicineUiState {

    data object Loading : MedicineUiState()

    data class Success(
        val medicines: List<Medicine>
    ) : MedicineUiState()

    data class Error(
        val message: String
    ) : MedicineUiState()
}