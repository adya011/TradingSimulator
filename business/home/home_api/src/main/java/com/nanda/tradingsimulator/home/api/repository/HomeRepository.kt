package com.nanda.tradingsimulator.home.api.repository

import com.nanda.tradingsimulator.core.model.ResponseResult
import com.nanda.tradingsimulator.home.api.model.HomeItemResponse
import kotlinx.coroutines.flow.Flow

interface HomeRepository {
    fun getItems(): Flow<ResponseResult<List<HomeItemResponse>>>
}
