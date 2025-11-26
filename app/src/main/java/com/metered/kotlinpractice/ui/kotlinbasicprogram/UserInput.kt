package com.metered.kotlinpractice.ui.kotlinbasicprogram

import kotlin.random.Random

fun main(arg : Array<String>){
   /* println("User Input")
    val userInput = readLine()
    println("Your wrote : $userInput")
*/
    println("User Input")
    val inputNum = readLine()?:"" // to check the null values
    println("Double the value ${inputNum.toInt() * 2}")

    println(Random.nextInt())
    println("Random Number : "+Random.nextInt())
    println("Random Number : "+Random.nextInt(10,20))

    //
    println("Please Enter the User Birth Year")
    val inputBirth = readLine()?:""
    val year = inputBirth.toInt()
    val estAge = 2025 - year
    println(estAge)

}