package com.example.stockpicker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.stockpicker.ui.FilterScreen
import com.example.stockpicker.ui.StockListScreen
import com.example.stockpicker.ui.StockViewModel
import com.example.stockpicker.ui.theme.StockPickerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StockPickerTheme {
                val viewModel: StockViewModel = viewModel()
                StockPickerApp(viewModel)
            }
        }
    }
}

/** 应用主界面：顶部两个标签在「筛选条件」与「选股结果」之间切换。 */
@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun StockPickerApp(viewModel: StockViewModel) {
    var tab by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("指标选股（离线数据）") })
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                if (tab == 0) {
                    Button(onClick = {}, modifier = Modifier.weight(1f)) { Text("筛选条件") }
                    OutlinedButton(onClick = { tab = 1 }, modifier = Modifier.weight(1f)) { Text("选股结果") }
                } else {
                    OutlinedButton(onClick = { tab = 0 }, modifier = Modifier.weight(1f)) { Text("筛选条件") }
                    Button(onClick = {}, modifier = Modifier.weight(1f)) { Text("选股结果") }
                }
            }

            when (tab) {
                0 -> FilterScreen(viewModel)
                1 -> StockListScreen(viewModel)
            }
        }
    }
}
