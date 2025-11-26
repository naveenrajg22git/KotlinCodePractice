package com.metered.kotlinpractice.ui.kotlinbasicprogram

import kotlin.random.Random

fun main(arg : Array<String>){
  val intVal = 2
    println(intVal::class.java)
    val byteVal : Byte = 3
    println(byteVal::class.java)
    //explicit
    val flotaVal = 3.33F
    println(flotaVal::class.java)

    println("Enter the number multiply by given value ")
    val userInput = readLine()?:""
    val piVal = 3.1468
    val res = userInput.toDouble() * piVal
    println("$res pi value of type ${res::class.java}")
}