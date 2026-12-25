package com.nanda.tradingsimulator.home.impl.repository

import com.nanda.tradingsimulator.core.model.ResponseResult
import com.nanda.tradingsimulator.core.network.apiFlow
import com.nanda.tradingsimulator.home.api.model.HomeItemResponse
import com.nanda.tradingsimulator.home.api.repository.HomeRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

internal class HomeRepositoryImpl @Inject constructor() : HomeRepository {

    // TODO: call the real data source here. Until then the screen shows its empty state.
    override fun getItems(): Flow<ResponseResult<List<HomeItemResponse>>> = apiFlow { emptyList() }
}
