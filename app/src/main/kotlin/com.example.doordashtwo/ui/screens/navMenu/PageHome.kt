package com.example.doordashtwo.ui.screens.navMenu

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.doordashtwo.viewmodels.navPages.HomeViewModel
import com.example.doordashtwo.viewmodels.navPages.SearchViewModel


@Preview(showBackground = true)
@Composable
fun PageHome(modifier: Modifier = Modifier, vm: HomeViewModel = viewModel()) {
    Text("Test")
}

