package com.example.stockpicker.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.stockpicker.model.Stock

/** 选股结果界面：展示符合条件的股票及其四项指标。 */
@Composable
fun StockListScreen(viewModel: StockViewModel) {
    val stocks = viewModel.visibleStocks
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "共筛选出 ${stocks.size} 只股票",
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(Modifier.height(12.dp))
        if (stocks.isEmpty()) {
            Text("没有符合条件的股票，试试放宽筛选条件。", style = MaterialTheme.typography.bodyMedium)
        } else {
            LazyColumn {
                items(stocks, key = { it.code }) { stock ->
                    StockItem(stock)
                }
            }
        }
    }
}

@Composable
private fun StockItem(stock: Stock) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp)) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row {
                Text(
                    text = "${stock.name}  ${stock.code}",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.weight(1f))
                Text(text = stock.industry, style = MaterialTheme.typography.bodySmall)
            }
            Spacer(Modifier.height(8.dp))
            MetricText("ROE", stock.roe)
            MetricText("毛利率", stock.grossMargin)
            MetricText("负债率", stock.debtRatio)
            MetricText("净利率", stock.netMargin)
        }
    }
}

@Composable
private fun MetricText(label: String, value: Double) {
    Row(modifier = Modifier.padding(vertical = 1.dp)) {
        Text(text = "$label：", style = MaterialTheme.typography.bodyMedium)
        Text(text = String.format("%.2f%%", value), style = MaterialTheme.typography.bodyMedium)
    }
}
