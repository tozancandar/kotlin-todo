package com.candar.todoapp.di

import com.candar.todoapp.data.repository.TodoRepositoryImpl
import com.candar.todoapp.domain.repository.TodoRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindTodoRepository(repositoryImpl: TodoRepositoryImpl): TodoRepository
}