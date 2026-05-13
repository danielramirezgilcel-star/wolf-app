package com.example.wolfapp

import androidx.compose.runtime.Composable

@Composable
fun PetScreen() {

    PetUI(
        animalName = "Lobo Gris",
        description = "El lobo gris es un animal fuerte, inteligente y conocido por su gran instinto de supervivencia."
    )
}