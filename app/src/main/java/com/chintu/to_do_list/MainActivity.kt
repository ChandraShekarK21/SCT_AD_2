package com.chintu.to_do_list

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chintu.to_do_list.ui.screens.TodoScreen
import com.chintu.to_do_list.ui.theme.To_Do_ListTheme
import com.chintu.to_do_list.viewmodel.TodoViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val viewModel: TodoViewModel = viewModel()

            var darkMode by remember {
                mutableStateOf(false)
            }

            To_Do_ListTheme(
                darkTheme = darkMode
            ) {
                TodoScreen(
                    viewModel = viewModel,
                    isDarkMode = darkMode,
                    onThemeToggle = {
                        darkMode = !darkMode
                    }
                )
            }
        }
    }
}