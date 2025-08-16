package com.learning.composepokedexapp.di

import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class) //  Validity till the App exists
class AppModule {
}