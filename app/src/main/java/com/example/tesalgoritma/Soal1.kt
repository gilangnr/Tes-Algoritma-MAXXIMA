package com.example.tesalgoritma

fun reverseStringRecursive(s: String): String {
    if (s.isEmpty()) return ""
    return reverseStringRecursive(s.substring(1)) + s[0]
}

