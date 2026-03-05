package com.example.tesalgoritma

fun findMaxManual(arr: List<Int>): Int {
    var max = arr[0]
    if(max<=0) {
        return 0
    }
    for (i in 1 until arr.size) {
        if (arr[i] > max) max = arr[i]
    }
    return max
}

fun findMinManual(arr: List<Int>): Int {
    var min = arr[0]
    if (min>=0) {
        return 0
    }
    for (i in 1 until arr.size) {
        if (arr[i] < min) min = arr[i]
    }
    return min
}