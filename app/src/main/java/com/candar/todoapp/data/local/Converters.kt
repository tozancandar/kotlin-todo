package com.candar.todoapp.data.local

import androidx.room.TypeConverter
import com.candar.todoapp.domain.model.TodoStatus
import java.util.Date

class Converters {
    @TypeConverter
    fun fromTodoStatus(status: TodoStatus): String {
        return status.name
    }
    @TypeConverter
    fun toTodoStatus(status: String): TodoStatus {
        return TodoStatus.valueOf(status)
    }

    @TypeConverter
    fun fromTimestamp(value: Long?): Date? {
        return value?.let { Date(it) }
    }
    @TypeConverter
    fun dateToTimestamp(date: Date?): Long? {
        return date?.time
    }
}