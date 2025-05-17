package com.example.sdmenswear.di

import android.content.Context
import com.example.sdmenswear.Model.database.AppDatabase
import com.example.sdmenswear.Model.repository.AppRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext app: Context): AppDatabase {
        return AppDatabase.getDatabase(app)
    }

    @Provides
    @Singleton
    fun provideRepository(db: AppDatabase): AppRepository {
        return AppRepository(db)
    }
}
