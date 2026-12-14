package com.example.stockpicker.model

/**
 * 单个指标的筛选区间，采用闭区间 [min, max]。
 * min / max 为 null 表示该侧不设限，例如 min=null, max=30 表示「负债率不高于 30%」。
 */
data class Range(
    val min: Double? = null,
    val max: Double? = null
) {
    fun matches(value: Double): Boolean =
        (min == null || value >= min) && (max == null || value <= max)

    val isSet: Boolean get() = min != null || max != null
}

/**
 * 选股条件：对四项指标分别设定区间，全部满足的股票才会被筛出。
 */
data class FilterCriteria(
    val roe: Range = Range(),
    val grossMargin: Range = Range(),
    val debtRatio: Range = Range(),
    val netMargin: Range = Range()
) {
    /** 是否至少设置了一个条件 */
    val hasAnyFilter: Boolean
        get() = roe.isSet || grossMargin.isSet || debtRatio.isSet || netMargin.isSet
}
