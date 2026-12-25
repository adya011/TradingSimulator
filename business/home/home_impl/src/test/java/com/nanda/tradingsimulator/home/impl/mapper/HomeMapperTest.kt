package com.nanda.tradingsimulator.home.impl.mapper

import com.nanda.tradingsimulator.home.api.model.HomeItemResponse
import com.nanda.tradingsimulator.home.impl.model.HomeUiData
import org.junit.Assert.assertEquals
import org.junit.Test

class HomeMapperTest {

    @Test
    fun `toUiData - missing title - shows a dash`() {
        val result = HomeMapper().toUiData(listOf(HomeItemResponse(id = "1", title = null)))
        assertEquals(listOf(HomeUiData(id = "1", title = "-")), result)
    }

    @Test
    fun `toUiData - rows without an id - are left out, because a repeated key crashes the list`() {
        val noId = HomeItemResponse(id = null, title = "Example")
        val result = HomeMapper().toUiData(listOf(noId, noId, HomeItemResponse(id = "1", title = "Example")))
        assertEquals(listOf(HomeUiData(id = "1", title = "Example")), result)
    }
}
