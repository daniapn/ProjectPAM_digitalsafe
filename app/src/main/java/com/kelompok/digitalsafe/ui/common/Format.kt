package com.kelompok.digitalsafe.ui.common

fun formatDate(raw: String?): String =
    raw?.take(16)?.replace('T', ' ') ?: "-"
