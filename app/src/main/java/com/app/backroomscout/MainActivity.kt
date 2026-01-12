package com.app.backroomscout

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.app.backroomscout.ui.BrScoutNavGraph
import com.app.backroomscout.ui.theme.BackRoomScoutTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BackRoomScoutTheme {
                // This is the entry point of your UI
                BrScoutNavGraph()
            }
        }
    }
}