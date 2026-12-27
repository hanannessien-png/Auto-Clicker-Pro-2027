package com.autoclickerpro2027.app.ui.home

import android.os.Build
import androidx.lifecycle.ViewModel
import com.autoclickerpro2027.app.BuildConfig
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class HomeUiState(
    val deviceModel: String,
    val androidVersion: String,
    val apiLevel: Int,
    val appVersion: String,
)

class HomeViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(
        HomeUiState(
            deviceModel = "${Build.MANUFACTURER} ${Build.MODEL}",
            androidVersion = Build.VERSION.RELEASE,
            apiLevel = Build.VERSION.SDK_INT,
            appVersion = BuildConfig.VERSION_NAME,
        ),
    )
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
}
