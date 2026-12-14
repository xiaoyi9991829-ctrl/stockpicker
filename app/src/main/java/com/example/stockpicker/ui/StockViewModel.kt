package com.example.stockpicker.ui

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import com.example.stockpicker.data.StockRepository
import com.example.stockpicker.domain.StockFilterUseCase
import com.example.stockpicker.model.FilterCriteria
import com.example.stockpicker.model.Range
import com.example.stockpicker.model.Stock

/**
 * 选股界面 ViewModel：持有全部离线股票、筛选条件的输入，以及筛选结果。
 * 使用 Compose 的 mutableStateOf 驱动 UI 刷新。
 */
class StockViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = StockRepository(application)
    private val filterUseCase = StockFilterUseCase()

    /** 全部离线股票（App 启动时一次性加载） */
    private val allStocks: List<Stock> = repository.loadStocks()

    /** 当前展示的股票列表 */
    var visibleStocks by mutableStateOf(allStocks)
        private set

    // 四项指标的输入框文本，空字符串表示不限制该侧
    var roeMin by mutableStateOf("")
    var roeMax by mutableStateOf("")
    var grossMin by mutableStateOf("")
    var grossMax by mutableStateOf("")
    var debtMin by mutableStateOf("")
    var debtMax by mutableStateOf("")
    var netMin by mutableStateOf("")
    var netMax by mutableStateOf("")

    /** 应用筛选条件 */
    fun applyFilter() {
        val criteria = FilterCriteria(
            roe = Range(roeMin.toDoubleOrNull(), roeMax.toDoubleOrNull()),
            grossMargin = Range(grossMin.toDoubleOrNull(), grossMax.toDoubleOrNull()),
            debtRatio = Range(debtMin.toDoubleOrNull(), debtMax.toDoubleOrNull()),
            netMargin = Range(netMin.toDoubleOrNull(), netMax.toDoubleOrNull())
        )
        visibleStocks = filterUseCase(allStocks, criteria)
    }

    /** 重置所有条件，恢复显示全部股票 */
    fun resetFilter() {
        roeMin = ""; roeMax = ""
        grossMin = ""; grossMax = ""
        debtMin = ""; debtMax = ""
        netMin = ""; netMax = ""
        visibleStocks = allStocks
    }
}
