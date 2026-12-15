package aoc2026

import math.Vec2
import readInputLines


fun main() {
    val grid = readInputLines(false, 2026, 3)
    println(countSquares(grid))
    println(countSquaresAtAnyRotation(grid))
}

private fun parse(grid: List<String>): Set<Vec2> {
    val trees = mutableSetOf<Vec2>()

    grid.forEachIndexed { y, line ->
        line.forEachIndexed { x, char ->
            if (char == '#') {
                trees.add(Vec2(x, y))
            }
        }
    }

    return trees
}

fun countSquaresAtAnyRotation(grid: List<String>): Int {
    val trees = parse(grid)

    var count = 0
    for ((ax, ay) in trees) {
        for ((bx, by) in trees) {
            if (ax == bx && ay == by) continue

            val dx = bx - ax
            val dy = by - ay

            val isSquare = Vec2(ax + dx - dy, ay + dy + dx) in trees
                    && Vec2(bx - dx - dy, by - dy + dx) in trees
            if (isSquare) count++
        }
    }

    return count / 4
}

fun countSquares(grid: List<String>): Int {
    val trees = parse(grid)

    var count = 0
    for ((x, y) in trees) {
        for (d in 1 until grid.size) {
            val isSquare = Vec2(x, y + d) in trees
                    && Vec2(x + d, y) in trees
                    && Vec2(x + d, y + d) in trees
            if (isSquare) count++
        }
    }

    return count
}
