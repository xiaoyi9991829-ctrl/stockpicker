package com.example.stockpicker.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

/** 筛选条件界面：为四项指标分别设置最小/最大值，留空表示不限制。 */
@Composable
fun FilterScreen(viewModel: StockViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "设置选股条件（区间为闭区间，留空不限制）",
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(Modifier.height(12.dp))

        MetricRangeInput("净资产收益率 ROE (%)", viewModel.roeMin, viewModel.roeMax,
            { viewModel.roeMin = it }, { viewModel.roeMax = it })
        MetricRangeInput("销售毛利率 (%)", viewModel.grossMin, viewModel.grossMax,
            { viewModel.grossMin = it }, { viewModel.grossMax = it })
        MetricRangeInput("资产负债率 (%)", viewModel.debtMin, viewModel.debtMax,
            { viewModel.debtMin = it }, { viewModel.debtMax = it })
        MetricRangeInput("净利率 (%)", viewModel.netMin, viewModel.netMax,
            { viewModel.netMin = it }, { viewModel.netMax = it })

        Spacer(Modifier.height(20.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Button(onClick = { viewModel.applyFilter() }, modifier = Modifier.weight(1f)) {
                Text("应用筛选")
            }
            Spacer(Modifier.padding(8.dp))
            OutlinedButton(onClick = { viewModel.resetFilter() }, modifier = Modifier.weight(1f)) {
                Text("重置条件")
            }
        }
    }
}

/** 单个指标的区间输入组件 */
@Composable
private fun MetricRangeInput(
    label: String,
    minValue: String,
    maxValue: String,
    onMinChange: (String) -> Unit,
    onMaxChange: (String) -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = label, style = MaterialTheme.typography.bodyLarge)
            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = minValue,
                    onValueChange = onMinChange,
                    label = { Text("最小") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.weight(1f)
                )
                Text("  ~  ", modifier = Modifier.padding(horizontal = 4.dp))
                OutlinedTextField(
                    value = maxValue,
                    onValueChange = onMaxChange,
                    label = { Text("最大") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}
