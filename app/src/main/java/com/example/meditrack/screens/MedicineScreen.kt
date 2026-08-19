package com.example.meditrack.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.LocalPharmacy
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.meditrack.viewmodel.MedicineUiState
import com.example.meditrack.viewmodel.MedicineViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MedicineScreen(
    medicineViewModel: MedicineViewModel = viewModel()
) {

    val uiState by medicineViewModel.uiState.collectAsState()

    Scaffold(
        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = "MediTrack"
                    )
                },

                navigationIcon = {

                    IconButton(
                        onClick = {}
                    ) {

                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Menu"
                        )
                    }
                },

                actions = {

                    Icon(
                        imageVector =
                            Icons.Default.LocalPharmacy,
                        contentDescription = "MediTrack"
                    )
                }
            )
        }
    ) { paddingValues ->

        when (val state = uiState) {

            is MedicineUiState.Loading -> {

                LoadingScreen(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                )
            }

            is MedicineUiState.Success -> {

                SuccessScreen(
                    medicines = state.medicines,
                    onShowError = {
                        medicineViewModel.showErrorForDemo()
                    },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                )
            }

            is MedicineUiState.Error -> {

                ErrorScreen(
                    message = state.message,
                    onRetry = {
                        medicineViewModel.retry()
                    },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                )
            }
        }
    }
}