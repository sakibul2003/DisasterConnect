
package com.disasterconnect.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.disasterconnect.app.data.local.entity.EmergencyReport
import com.disasterconnect.app.data.repository.EmergencyReportRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class EmergencyReportViewModel(
    private val repository: EmergencyReportRepository
) : ViewModel() {

    val reports = repository.getAllReports().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun addReport(
        category: String,
        location: String,
        description: String
    ) {
        viewModelScope.launch {
            repository.insertReport(
                EmergencyReport(
                    category = category,
                    location = location,
                    description = description
                )
            )
        }
    }

    fun deleteReport(report: EmergencyReport) {
        viewModelScope.launch {
            repository.deleteReport(report)
        }
    }
}
