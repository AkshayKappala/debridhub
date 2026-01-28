package com.debridhub.app.ui.screens.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.debridhub.app.data.remote.dto.DeviceCodeDto
import com.debridhub.app.data.repository.AuthRepository
import com.debridhub.app.util.Result
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class LoginUiState {
    data object Initial : LoginUiState()
    data object Loading : LoginUiState()
    data class ShowDeviceCode(
        val userCode: String,
        val verificationUrl: String,
        val directUrl: String
    ) : LoginUiState()
    data object Success : LoginUiState()
    data class Error(val message: String) : LoginUiState()
}

class LoginViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Initial)
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun startDeviceCodeFlow() {
        viewModelScope.launch {
            _uiState.value = LoginUiState.Loading

            when (val result = authRepository.requestDeviceCode()) {
                is Result.Success -> {
                    val deviceCode = result.data
                    _uiState.value = LoginUiState.ShowDeviceCode(
                        userCode = deviceCode.userCode,
                        verificationUrl = deviceCode.verificationUrl,
                        directUrl = deviceCode.directVerificationUrl
                    )
                    pollForToken(deviceCode)
                }
                is Result.Error -> {
                    _uiState.value = LoginUiState.Error(
                        result.message
                    )
                }
                else -> {}
            }
        }
    }

    private fun pollForToken(deviceCodeDto: DeviceCodeDto) {
        viewModelScope.launch {
            when (val result = authRepository.pollForToken(deviceCodeDto.deviceCode)) {
                is Result.Success -> {
                    _uiState.value = LoginUiState.Success
                }
                is Result.Error -> {
                    _uiState.value = LoginUiState.Error(
                        result.message
                    )
                }
                else -> {}
            }
        }
    }

    fun resetState() {
        _uiState.value = LoginUiState.Initial
    }
}
