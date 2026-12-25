package com.nanda.tradingsimulator.home

interface HomeRepository {
    suspend fun load(): Result<List<HomeItem>>
}

class DefaultHomeRepository : HomeRepository {
    // TODO: load real data. Until then the screen shows its empty state.
    override suspend fun load(): Result<List<HomeItem>> = Result.success(emptyList())
}
