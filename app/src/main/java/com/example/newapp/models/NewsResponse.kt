package com.example.newapp.models

data class NewsResponse(val status: String,
                        val totalResults: Int,
                        val articles: MutableList<Article>)