package com.example.stockpicker.domain

import com.example.stockpicker.model.FilterCriteria
import com.example.stockpicker.model.Stock

/**
 * 选股用例：按用户设定的指标区间过滤股票。
 * 四项指标同时满足（AND 关系）的股票才会返回；未设置的指标不参与过滤。
 */
class StockFilterUseCase {

    operator fun invoke(stocks: List<Stock>, criteria: FilterCriteria): List<Stock> {
        // 未设置任何条件时返回全部股票
        if (!criteria.hasAnyFilter) return stocks

        return stocks.filter { stock ->
            criteria.roe.matches(stock.roe) &&
                criteria.grossMargin.matches(stock.grossMargin) &&
                criteria.debtRatio.matches(stock.debtRatio) &&
                criteria.netMargin.matches(stock.netMargin)
        }
    }
}
