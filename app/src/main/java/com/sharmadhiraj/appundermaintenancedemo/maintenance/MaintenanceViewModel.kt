package com.sharmadhiraj.appundermaintenancedemo.maintenance

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sharmadhiraj.appundermaintenancedemo.data.FirebaseMaintenanceRepository
import com.sharmadhiraj.appundermaintenancedemo.data.Maintenance
import com.sharmadhiraj.appundermaintenancedemo.data.MaintenanceRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class MaintenanceViewModel(
    repository: MaintenanceRepository = FirebaseMaintenanceRepository(),
) : ViewModel() {

    val maintenance: StateFlow<Maintenance> = repository.observe()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), Maintenance())

    private companion object {
        const val STOP_TIMEOUT_MS = 5_000L
    }
}
