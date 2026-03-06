package com.dialog.myapplication

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform