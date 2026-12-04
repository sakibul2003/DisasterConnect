
package com.disasterconnect.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.disasterconnect.app.data.repository.EmergencyReportRepository

class EmergencyReportViewModelFactory(
    private val repository: EmergencyReportRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(EmergencyReportViewModel::class.java)) {
            return EmergencyReportViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
