package com.example.stockpicker.domain

import com.example.stockpicker.model.FilterCriteria
import com.example.stockpicker.model.Range
import com.example.stockpicker.model.Stock
import org.junit.Assert.assertEquals
import org.junit.Test

class StockFilterUseCaseTest {

    private val useCase = StockFilterUseCase()

    private val samples = listOf(
        Stock("000001", "测试A", "银行", roe = 18.0, grossMargin = 40.0, debtRatio = 25.0, netMargin = 20.0),
        Stock("000002", "测试B", "制造", roe = 8.0, grossMargin = 15.0, debtRatio = 70.0, netMargin = 5.0),
        Stock("000003", "测试C", "消费", roe = 22.0, grossMargin = 55.0, debtRatio = 35.0, netMargin = 15.0)
    )

    @Test
    fun `无筛选条件时返回全部`() {
        val result = useCase(samples, FilterCriteria())
        assertEquals(3, result.size)
    }

    @Test
    fun `按ROE下限筛选`() {
        val criteria = FilterCriteria(roe = Range(min = 15.0))
        val result = useCase(samples, criteria)
        assertEquals(listOf("000001", "000003"), result.map { it.code })
    }

    @Test
    fun `多指标组合筛选为AND关系`() {
        val criteria = FilterCriteria(
            roe = Range(min = 15.0),
            debtRatio = Range(max = 30.0),
            netMargin = Range(min = 18.0)
        )
        val result = useCase(samples, criteria)
        assertEquals(listOf("000001"), result.map { it.code })
    }

    @Test
    fun `区间为闭区间边界包含`() {
        val criteria = FilterCriteria(grossMargin = Range(min = 40.0, max = 55.0))
        val result = useCase(samples, criteria)
        assertEquals(listOf("000001", "000003"), result.map { it.code })
    }
}
