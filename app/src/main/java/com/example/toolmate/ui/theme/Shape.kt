package com.example.toolmate.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val Shapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

object CustomShapes {
    val ButtonShape = RoundedCornerShape(12.dp)
    val CardShape = RoundedCornerShape(16.dp)
    val InputFieldShape = RoundedCornerShape(8.dp)
    val BottomSheetShape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    val ChipShape = RoundedCornerShape(20.dp)
    val BadgeShape = RoundedCornerShape(12.dp)
}