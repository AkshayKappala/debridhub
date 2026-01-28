package com.debridhub.app.ui.screens.torrents

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.debridhub.app.data.model.Torrent
import com.debridhub.app.data.repository.TorrentRepository
import com.debridhub.app.util.Result
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class TorrentsUiState {
    data object Loading : TorrentsUiState()
    data class Success(val torrents: List<Torrent>) : TorrentsUiState()
    data class Error(val message: String) : TorrentsUiState()
}

class TorrentsViewModel(
    private val torrentRepository: TorrentRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<TorrentsUiState>(TorrentsUiState.Loading)
    val uiState: StateFlow<TorrentsUiState> = _uiState.asStateFlow()

    init {
        loadTorrents()
    }

    fun loadTorrents() {
        viewModelScope.launch {
            _uiState.value = TorrentsUiState.Loading

            when (val result = torrentRepository.getTorrents()) {
                is Result.Success -> {
                    _uiState.value = TorrentsUiState.Success(result.data)
                }
                is Result.Error -> {
                    _uiState.value = TorrentsUiState.Error(result.message)
                }
                else -> {}
            }
        }
    }

    fun deleteTorrent(torrentId: String) {
        viewModelScope.launch {
            when (torrentRepository.deleteTorrent(torrentId)) {
                is Result.Success -> {
                    loadTorrents()
                }
                is Result.Error -> {
                }
                else -> {}
            }
        }
    }
}
