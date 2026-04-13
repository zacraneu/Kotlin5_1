package com.example.prac6_1.domain.model

data class DiaryEntry(
    val filename: String,
    val title: String,
    val text: String,
    val timestamp: Long,
    val preview: String
)