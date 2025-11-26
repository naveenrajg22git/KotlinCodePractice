package com.metered.kotlinpractice.ui.kotlinbasicprogram

import androidx.compose.ui.text.capitalize
import androidx.compose.ui.text.decapitalize
import java.util.Locale

fun main(arg : Array<String>)  {
    //A string is a chain of zero or more characters 	surrounded by double quotes
    //and string is composed  of characters
    //If a string contains double quotes, they need to be escaped
    //	A character is escaped with a backslash \
    /*
    A char is a single character  and surrounded by single quotes
    */
    println("i want print \"yes \" ")
    //
    val strlen = "tiya priya"
    println("length of the string ${strlen.length}")
    println(strlen.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() })

    val decapital = "Naveen"
    println(decapital.replaceFirstChar { it.lowercase(Locale.getDefault()) })

    val trimstr = "     naveen kotlin   program learn"
    println(trimstr.trim())

    println("middle letter capital "+strlen.get(5).toString().capitalize())
    println("middle letter capital "+strlen[5].uppercase())
    val strCap = strlen.substring(5,6)
    val final = strCap.capitalize()
    print("upper case "+final)
    println(strlen.uppercase())
    println(strlen.contains("p"))
    println(strlen.startsWith("ti"))
    println(strlen.endsWith("ya4"))
    println(strlen.indexOf("y"))
    println(strlen.lastIndexOf("i"))
    println(strlen.replace("priya","naveen"))
    val list = strlen.split(" ")
    println(list.joinToString(" | "))

    //count the number of words
    val countNum = " Naveen Priya Tiya Raj Govinda Raj Shanmuga anitha "
    val res = countNum.trim().split("\\s+".toRegex()).size
    println(res)

    val longNum = "AndroidDeveloper naveen raj g seniorsoftwaredeveloper"
    val res1 = longNum.trim().split(" ").maxByOrNull { it.length }
    println(res1)

    val spLet = " K o t l i n "
    val trimSpace = spLet.replace(" ", "")
    println("trim space : $trimSpace")

    val name = "naveenn"
    val freq = mutableMapOf<Char,Int>()
    for (ch in name){
        freq[ch] = freq.getOrDefault(ch,0) + 1
    }
    println(freq)

    val wife = "my wife is \"cute\" "
    println("length of my ${wife.length}")

    val sent = "My life"
    println("priya is $sent")


}

/**
 * Let’s break down
 *
 * "\\s+".toRegex()
 * step-by-step 👇
 * 🔍 1️⃣ "\\s+" — This is a Regular Expression (Regex) pattern string
 * It’s not a normal string; it represents a regex rule.
 * \\ — escapes the backslash inside a Kotlin string (because \ alone isn’t allowed).
 * So "\\s+" becomes the regex pattern \s+ (after escaping).
 * 🔠 2️⃣ \s — means whitespace in regex
 * It matches any whitespace character:
 * space (' ')
 * tab (\t)
 * newline (\n)
 * etc.
 * ➕ 3️⃣ + — means one or more of the previous pattern
 * So, \s+ means:
 * “Match one or more whitespace characters in a row.”
 * ⚙️ 4️⃣ .toRegex() — converts the pattern string into a Regex object
 * Kotlin functions like split(), replace(), or matches() can take a Regex instead of a normal string.
 * So:
 * "\\s+".toRegex()
 * creates a Regex object that detects 1 or more spaces/tabs/newlines.
 * ✅ Example:
 * fun main() {
 *     val sentence = "Kotlin   is   fun"
 *     val words = sentence.split("\\s+".toRegex())
 *     println(words)
 * }
 * Output:
 * [Kotlin, is, fun]
 * 👉 It splits by any number of spaces, not just one.
 * If you used " " (a normal space string) instead:
 * sentence.split(" ")
 * You’d get:
 * [Kotlin, , , is, , , fun]
 * (because multiple spaces make empty elements)
 * 🧠 Summary
 * Part	Meaning
 * \\s	whitespace character
 * +	one or more occurrences
 * .toRegex()	converts to a Regex object
 * "\\s+".toRegex()	matches one or more whitespace characters
 */