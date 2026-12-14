package com.example.stockpicker.data

import android.content.Context
import com.example.stockpicker.model.Stock
import org.json.JSONArray

/**
 * 离线数据仓库：从 App 内置的 assets/stocks.json 读取股票数据。
 * 这是纯本地离线数据源，不依赖网络。后续如需接入网络/数据库，只需替换本类实现，
 * 上层 ViewModel 与 UI 无需改动。
 */
class StockRepository(private val context: Context) {

    /** 读取并解析本地股票数据 */
    fun loadStocks(): List<Stock> {
        val json = context.assets.open(ASSET_FILE).bufferedReader().use { it.readText() }
        val array = JSONArray(json)
        val result = mutableListOf<Stock>()
        for (i in 0 until array.length()) {
            val obj = array.getJSONObject(i)
            result += Stock(
                code = obj.getString("code"),
                name = obj.getString("name"),
                industry = obj.optString("industry", "-"),
                roe = obj.getDouble("roe"),
                grossMargin = obj.getDouble("grossMargin"),
                debtRatio = obj.getDouble("debtRatio"),
                netMargin = obj.getDouble("netMargin")
            )
        }
        return result
    }

    companion object {
        private const val ASSET_FILE = "stocks.json"
    }
}
