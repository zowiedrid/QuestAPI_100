package com.example.roomsiswa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.roomsiswa.modeldata.DataSiswa
import com.example.roomsiswa.ui.theme.RoomSiswaTheme
import com.example.roomsiswa.uicontroller.DataSiswaApp
import com.example.roomsiswa.view.HomeBody
import com.example.roomsiswa.viewmodel.StatusUiSiswa

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RoomSiswaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DataSiswaApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainActivityPreview() {
    RoomSiswaTheme {
        HomeBody(
            statusUiSiswa = StatusUiSiswa.Success(
                siswa = listOf(
                    DataSiswa(1, "Budi Santoso", "Yogyakarta", "081234567890"),
                    DataSiswa(2, "Siti Aminah", "Sleman", "089876543210")
                )
            ),
            retryAction = {}
        )
    }
}
