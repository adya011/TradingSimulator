package com.nanda.tradingsimulator.home.impl.di

import com.nanda.tradingsimulator.home.api.contract.HomeNavigator
import com.nanda.tradingsimulator.home.api.repository.HomeRepository
import com.nanda.tradingsimulator.home.impl.repository.HomeRepositoryImpl
import com.nanda.tradingsimulator.home.impl.ui.HomeNavigatorImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class HomeModule {

    @Binds
    @Singleton
    abstract fun bindRepository(impl: HomeRepositoryImpl): HomeRepository

    @Binds
    abstract fun bindNavigator(impl: HomeNavigatorImpl): HomeNavigator
}
