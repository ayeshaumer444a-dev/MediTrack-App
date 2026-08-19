package com.example.meditrack.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.meditrack.model.Medicine
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MedicineViewModel : ViewModel() {

    private val _uiState =
        MutableStateFlow<MedicineUiState>(
            MedicineUiState.Loading
        )

    val uiState: StateFlow<MedicineUiState> =
        _uiState.asStateFlow()

    init {
        loadMedicines()
    }

    fun loadMedicines() {

        viewModelScope.launch {

            _uiState.value = MedicineUiState.Loading

            delay(2000)

            try {

                val medicines = listOf(

                    Medicine(
                        id = 1,
                        medicineName = "Panadol",
                        dosage = "500 mg",
                        time = "9:00 AM",
                        day = "Monday",
                        status = "Taken",
                        category = "Morning"
                    ),

                    Medicine(
                        id = 2,
                        medicineName = "Vitamin D",
                        dosage = "1000 IU",
                        time = "1:00 PM",
                        day = "Monday",
                        status = "Pending",
                        category = "Afternoon"
                    ),

                    Medicine(
                        id = 3,
                        medicineName = "Amoxicillin",
                        dosage = "500 mg",
                        time = "8:00 PM",
                        day = "Monday",
                        status = "Upcoming",
                        category = "Night"
                    ),

                    Medicine(
                        id = 4,
                        medicineName = "Ibuprofen",
                        dosage = "400 mg",
                        time = "10:00 PM",
                        day = "Monday",
                        status = "Upcoming",
                        category = "Night"
                    )
                )

                _uiState.value =
                    MedicineUiState.Success(medicines)

            } catch (e: Exception) {

                _uiState.value =
                    MedicineUiState.Error(
                        e.message
                            ?: "Unable to load medicines"
                    )
            }
        }
    }

    fun retry() {
        loadMedicines()
    }

    fun showErrorForDemo() {

        _uiState.value =
            MedicineUiState.Error(
                "There was a problem loading your medicines."
            )
    }
}