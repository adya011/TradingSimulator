package com.nanda.tradingsimulator.home.impl.mapper

import com.nanda.tradingsimulator.home.api.model.HomeItemResponse
import com.nanda.tradingsimulator.home.impl.model.HomeUiData
import javax.inject.Inject

class HomeMapper @Inject constructor() {

    /** The list uses the id as its key, so a row without one is left out. */
    fun toUiData(items: List<HomeItemResponse>): List<HomeUiData> = items.mapNotNull { item ->
        item.id?.let { id -> HomeUiData(id = id, title = item.title ?: NO_VALUE) }
    }

    private companion object {
        const val NO_VALUE = "-"
    }
}
