package aoc2026

import readInputLines

fun main() {
    val lines: List<String> = readInputLines(false, 2026, 8)
    val (seed, passwordStart, passwordLength) = parse(lines)
    val required = passwordStart + passwordLength - 1
    val n = extensionsNeeded(required, seed.length)
    val extendedSeed = extendString(seed, n)

    println(n)
    println(extendedSeed)
    println(extendedSeed.substring(passwordStart - 1, passwordStart - 1 + passwordLength))
}

private fun parse(lines: List<String>): Triple<String, Int, Int> {
    require(lines.size == 3)
    require(lines[0].startsWith("Seed"))
    require(lines[1].startsWith("Password start"))
    require(lines[2].startsWith("Password length"))

    val seed: String = lines[0].substringAfter(":").trim()
    val passwordStart: Int = lines[1].substringAfter(":").trim().toInt()
    val passwordLength: Int = lines[2].substringAfter(":").trim().toInt()
    return Triple(seed, passwordStart, passwordLength)
}

fun extensionsNeeded(required: Int, seedLength: Int): Int {
    var length = seedLength
    var n = 0
    while (length < required) {
        n++
        length += n
    }
    return n
}

fun extendString(seed: String, times: Int): String {
    val extendedSeed = StringBuilder(seed)

    for (i in 1..times) {
        val firstNChars = extendedSeed.substring(i - 1, i - 1 + i)
        extendedSeed.append(firstNChars.reversed())
    }

    return extendedSeed.toString()
}
