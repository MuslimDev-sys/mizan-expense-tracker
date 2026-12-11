package com.finflow.expensetracker

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.getValue
import androidx.core.view.WindowCompat
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.finflow.expensetracker.presentation.MainViewModel
import com.finflow.expensetracker.presentation.navigation.FinFlowNavGraph
import com.finflow.expensetracker.presentation.theme.FinFlowTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, true)
        setContent {
            val viewModel: MainViewModel = hiltViewModel()
            val settings by viewModel.uiState.collectAsStateWithLifecycle()
            FinFlowTheme(
                themeMode = settings.themeMode,
                appTheme = settings.appTheme
            ) {
                FinFlowNavGraph()
            }
        }
    }
}
