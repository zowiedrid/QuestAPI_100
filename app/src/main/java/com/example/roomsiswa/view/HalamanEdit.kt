package com.example.roomsiswa.view

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.roomsiswa.ui.theme.RoomSiswaTheme
import com.example.roomsiswa.uicontroller.route.DestinasiEdit
import com.example.roomsiswa.viewmodel.DetailSiswa
import com.example.roomsiswa.viewmodel.EditViewModel
import com.example.roomsiswa.viewmodel.PenyediaViewModel
import com.example.roomsiswa.viewmodel.UIStateSiswa
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditSiswaScreen(
    navigateBack: () -> Unit,
    onNavigateUp: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EditViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    Scaffold(
        topBar = {
            SiswaTopAppBar(
                title = stringResource(DestinasiEdit.titleRes),
                canNavigateBack = true,
                navigateUp = onNavigateUp
            )
        },
        modifier = modifier
    ) { innerPadding ->
        val coroutineScope = rememberCoroutineScope()
        EntrySiswaBody(
            uiStateSiswa = viewModel.uiStateSiswa,
            onSiswaValueChange = viewModel::updateUiState,
            onSaveClick = {
                coroutineScope.launch {
                    viewModel.editSatuSiswa()
                    navigateBack()
                }
            },
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .fillMaxWidth()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun EditSiswaPreview() {
    RoomSiswaTheme {
        EntrySiswaBody(
            uiStateSiswa = UIStateSiswa(
                detailSiswa = DetailSiswa(
                    id = 1,
                    nama = "Budi Santoso",
                    alamat = "Yogyakarta",
                    telpon = "081234567890"
                ),
                isEntryValid = true
            ),
            onSiswaValueChange = {},
            onSaveClick = {}
        )
    }
}
