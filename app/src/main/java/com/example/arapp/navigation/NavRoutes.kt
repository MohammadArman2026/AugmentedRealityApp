package com.example.arapp.navigation

import kotlinx.serialization.Serializable

@Serializable
data class descriptionScreen(val drill: String)

@Serializable
data class  arScreen(val drill: String)

@Serializable
object homeScreen