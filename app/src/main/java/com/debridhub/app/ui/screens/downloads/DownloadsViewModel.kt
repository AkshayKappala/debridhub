package com.debridhub.app.ui.screens.downloads

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.debridhub.app.data.model.Download
import com.debridhub.app.data.repository.DownloadRepository
import com.debridhub.app.util.Result
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class DownloadsUiState {
    data object Loading : DownloadsUiState()
    data class Success(val downloads: List<Download>) : DownloadsUiState()
    data class Error(val message: String) : DownloadsUiState()
}

class DownloadsViewModel(
    private val downloadRepository: DownloadRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<DownloadsUiState>(DownloadsUiState.Loading)
    val uiState: StateFlow<DownloadsUiState> = _uiState.asStateFlow()

    init {
        loadDownloads()
    }

    fun loadDownloads() {
        viewModelScope.launch {
            _uiState.value = DownloadsUiState.Loading

            when (val result = downloadRepository.getDownloads()) {
                is Result.Success -> {
                    _uiState.value = DownloadsUiState.Success(result.data)
                }
                is Result.Error -> {
                    _uiState.value = DownloadsUiState.Error(result.message)
                }
                else -> {}
            }
        }
    }
}
