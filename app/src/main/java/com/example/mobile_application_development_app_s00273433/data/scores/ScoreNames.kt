package com.example.mobile_application_development_app_s00273433.data.scores

const val DEFAULT_NAME = "AAA"

const val MAX_NAME_LENGTH = 16

fun cleanScoreName(raw: String): String = raw.trim().take(MAX_NAME_LENGTH).ifEmpty { DEFAULT_NAME }