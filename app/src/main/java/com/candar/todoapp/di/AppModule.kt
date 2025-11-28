package com.candar.todoapp.di

import android.app.Application
import androidx.room.Room
import com.candar.todoapp.data.local.TodoDao
import com.candar.todoapp.data.local.TodoDatabase
import com.candar.todoapp.domain.repository.TodoRepository
import com.candar.todoapp.domain.use_case.AddTodo
import com.candar.todoapp.domain.use_case.DeleteTodo
import com.candar.todoapp.domain.use_case.GetTodo
import com.candar.todoapp.domain.use_case.GetTodos
import com.candar.todoapp.domain.use_case.TodoUseCases
import com.candar.todoapp.domain.use_case.UpdateTodo
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideTodoDatabase(app: Application): TodoDatabase {
        return Room.databaseBuilder(app, TodoDatabase::class.java, "todo_db").build()
    }

    @Provides
    @Singleton
    fun provideTodoDao(db: TodoDatabase): TodoDao {
        return db.todoDao
    }

    @Provides
    @Singleton
    fun provideTodoUseCases(repository: TodoRepository): TodoUseCases {
        return TodoUseCases(
            getTodos = GetTodos(repository),
            getTodo = GetTodo(repository),
            addTodo = AddTodo(repository),
            updateTodo = UpdateTodo(repository),
            deleteTodo = DeleteTodo(repository)
        )
    }
}