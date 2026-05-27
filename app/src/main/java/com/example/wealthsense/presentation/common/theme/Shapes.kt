package com.example.wealthsense.presentation.common.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small      = RoundedCornerShape(10.dp),
    medium     = RoundedCornerShape(16.dp),
    large      = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
)

object AppRadius {
    val xs   = RoundedCornerShape(6.dp)
    val sm   = RoundedCornerShape(10.dp)
    val md   = RoundedCornerShape(16.dp)
    val lg   = RoundedCornerShape(20.dp)
    val xl   = RoundedCornerShape(24.dp)
    val full = RoundedCornerShape(50.dp)
    val sheet = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
}