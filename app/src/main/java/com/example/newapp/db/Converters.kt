package com.example.newapp.db

import androidx.room.TypeConverter
import com.example.newapp.models.Source

class Converters {

    @TypeConverter
    fun fromSource(source: Source): String{
        return source.name
    }

    @TypeConverter
    fun toSource(name: String): Source{
        return Source(null,name)
    }

}