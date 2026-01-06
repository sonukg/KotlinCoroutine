package org.sonukg

import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun SimpleCoroutine() = runBlocking(){
    launch {
        println("Hello from Coroutine")
    }
    println("Hello from Main")
}

fun main(args: Array<String>){
    SimpleCoroutine()
}