package com.github.hainesensei.rpnaas

fun rpn(expression: String): String {
    val out = expression.split(" ").fold<String,ArrayDeque<Int>?>(ArrayDeque<Int>()) { acc, string ->
        when (string) {
            "+" -> {
                val last = acc?.removeLastOrNull()
                var out: ArrayDeque<Int>? = null
                if (last != null) {
                    val pen = acc.removeLastOrNull()
                    if (pen != null) {
                       acc.add(pen + last)
                       out = acc
                    }
                }
                out
            }
            "-" -> {
                val last = acc?.removeLastOrNull()
                var out: ArrayDeque<Int>? = null
                if (last != null) {
                    val pen = acc.removeLastOrNull()
                    if (pen != null) {
                       acc.add(pen - last)
                       out = acc
                    }
                }
                out
            }
            "*" -> {
                val last = acc?.removeLastOrNull()
                var out: ArrayDeque<Int>? = null
                if (last != null) {
                    val pen = acc.removeLastOrNull()
                    if (pen != null) {
                       acc.add(pen * last)
                       out = acc
                    }
                }
                out
            }
            "/" -> {
                val last = acc?.removeLastOrNull()
                var out: ArrayDeque<Int>? = null
                if (last != null) {
                    val pen = acc.removeLastOrNull()
                    if (pen != null) {
                       acc.add(pen / last)
                       out = acc
                    }
                }
                out
            }
            "%" -> {
                val last = acc?.removeLastOrNull()
                var out: ArrayDeque<Int>? = null
                if (last != null) {
                    val pen = acc.removeLastOrNull()
                    if (pen != null) {
                       acc.add(pen % last)
                       out = acc
                    }
                }
                out
            }
            else -> {
                val next = string.toIntOrNull()
                var out: ArrayDeque<Int>? = null
                if (next != null) {
                    if (acc?.add(next) != null) {
                        out = acc
                    }
                }
                out
            }
            
        }
    }?.last()
    return out?.toString() ?: "Invalid expression"
}