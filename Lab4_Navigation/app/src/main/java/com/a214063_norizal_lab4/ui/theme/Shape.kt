package com.a214063_norizal_lab4.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

// Lab 3: rounded corners give the friendly, playful look of Duolingo.
// Cards use "medium", the unit banner uses "large", small chips use "small".
val LearnLeafShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp)
)
