package com.app.backroomscout.ui.components

// enum, რომლითაც განვსაზღვრავთ, რომელი Card არის ამჟამად "წინა მხარეს"
enum class CardFace(val angle: Float) {
    Front(0f),
    Back(180f)
}