package com.metered.kotlinpractice.ui

class Samples {
    val name = "Naveen"
    val last = "Raj G"
    val display = name + last
    init {
        println(display.jointToString())
    }
}

private fun String.jointToString(): String {
   return this
}



fun main(){
    Samples()
}