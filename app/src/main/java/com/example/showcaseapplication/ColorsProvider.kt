package com.example.showcaseapplication

class ColorsProvider {
    private val colors = listOf(
        0xE1E1E1EE,
        0xD4D4D4EE,
        0xBFBDBDEE,
        0xABAAAAEE,
        0x989898EE,
    )
    private var currentIdx = 0

    fun getColor(): Long =
        colors[currentIdx.mod(colors.size)].also {
            currentIdx++
        }
}