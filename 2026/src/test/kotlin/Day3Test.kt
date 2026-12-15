package aoc2026

import kotlin.test.Test
import kotlin.test.assertEquals

class Day3Test {

    @Test
    fun `should count squares in small map`() {
        val grid = """
            #..#
            .##.
            .##.
            #..#
        """.trimIndent().lines()

        assertEquals(2, countSquares(grid))
    }

    @Test
    fun `should count squares in full map`() {
        val grid = """
            #####
            #####
            #####
            #####
            #####
        """.trimIndent().lines()

        assertEquals(30, countSquares(grid))
    }

    @Test
    fun `should count squares at any rotation in small map`() {
        val grid = """
            .#...
            ....#
            .....
            #....
            ...#.
        """.trimIndent().lines()

        assertEquals(1, countSquaresAtAnyRotation(grid))
    }

    @Test
    fun `should count squares at any rotation in full map`() {
        val grid = """
            #######
            #######
            #######
            #######
            #######
            #######
            #######
        """.trimIndent().lines()

        assertEquals(196, countSquaresAtAnyRotation(grid))
    }
}
