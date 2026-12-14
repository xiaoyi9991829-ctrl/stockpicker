package com.example.stockpicker.model

/**
 * 股票实体，包含基础信息与四项选股指标。
 * 指标均为百分数数值，例如 roe = 15.2 表示净资产收益率为 15.2%。
 */
data class Stock(
    val code: String,          // 股票代码
    val name: String,          // 股票名称
    val industry: String,      // 所属行业
    val roe: Double,           // 净资产收益率 ROE (%)
    val grossMargin: Double,   // 销售毛利率 (%)
    val debtRatio: Double,     // 资产负债率 (%)
    val netMargin: Double      // 净利率 (%)
)
