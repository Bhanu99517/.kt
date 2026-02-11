/*
================================================================================
                         COMPLETE KOTLIN LANGUAGE COURSE
                     BASIC → INTERMEDIATE → ADVANCED
                 (Learn by reading COMMENTS + CODE)

 HOW TO RUN:
 - Install Kotlin
 - Compile: kotlinc Kotlin_Full_Course.kt -include-runtime -d course.jar
 - Run: java -jar course.jar
================================================================================
*/

// =============================================================================
//                              MAIN FUNCTION
// =============================================================================
fun main() {

    println("========= KOTLIN FULL COURSE START =========\n")

    // -------------------------------------------------------------------------
    // 1️⃣ VARIABLES & DATA TYPES
    // -------------------------------------------------------------------------

    // val → immutable (cannot be changed)
    val name: String = "Bhanu"

    // var → mutable
    var age: Int = 20

    val marks: Double = 88.75
    val grade: Char = 'A'
    val isStudent: Boolean = true

    println("Name: $name")
    println("Age: $age")
    println("Marks: $marks")
    println("Grade: $grade")
    println("Is Student: $isStudent")

    // -------------------------------------------------------------------------
    // 2️⃣ TYPE INFERENCE
    // -------------------------------------------------------------------------
    val city = "Hyderabad"   // Kotlin automatically infers type
    println("\nCity: $city")

    // -------------------------------------------------------------------------
    // 3️⃣ OPERATORS
    // -------------------------------------------------------------------------
    val a = 10
    val b = 3

    println("\nOperators:")
    println(a + b)
    println(a - b)
    println(a * b)
    println(a / b)
    println(a > b)

    // -------------------------------------------------------------------------
    // 4️⃣ CONDITIONAL STATEMENTS
    // -------------------------------------------------------------------------
    if (marks >= 90) {
        println("Excellent")
    } else if (marks >= 60) {
        println("Good")
    } else {
        println("Fail")
    }

    // When expression (replacement for switch)
    when (grade) {
        'A' -> println("Top Grade")
        'B' -> println("Average")
        else -> println("Needs Improvement")
    }

    // -------------------------------------------------------------------------
    // 5️⃣ LOOPS
    // -------------------------------------------------------------------------
    println("\nFor Loop:")
    for (i in 1..5) {
        print("$i ")
    }

    println("\n\nWhile Loop:")
    var i = 1
    while (i <= 3) {
        println(i)
        i++
    }

    println("\nDo-While Loop:")
    var j = 1
    do {
        println(j)
        j++
    } while (j <= 2)

    // -------------------------------------------------------------------------
    // 6️⃣ ARRAYS & LISTS
    // -------------------------------------------------------------------------
    val numbers = arrayOf(10, 20, 30, 40)
    println("\nArray:")
    for (n in numbers) println(n)

    // Mutable list
    val list = mutableListOf("Java", "Kotlin", "C++")
    list.add("Go")

    println("\nList:")
    list.forEach { println(it) }

    // -------------------------------------------------------------------------
    // 7️⃣ FUNCTIONS
    // -------------------------------------------------------------------------
    println("\nAdd: ${add(5, 10)}")
    println("Overloaded Add: ${add(1, 2, 3)}")

    // -------------------------------------------------------------------------
    // 8️⃣ NULL SAFETY (VERY IMPORTANT IN KOTLIN)
    // -------------------------------------------------------------------------
    var email: String? = null   // nullable type

    // Safe call
    println("\nEmail length: ${email?.length}")

    // Elvis operator
    println("Email value: ${email ?: "Not Provided"}")

    // -------------------------------------------------------------------------
    // 9️⃣ CLASS & OBJECT
    // -------------------------------------------------------------------------
    val s1 = Student("Bhanu", 20)
    s1.display()

    // -------------------------------------------------------------------------
    // 🔟 DATA CLASS
    // -------------------------------------------------------------------------
    val s2 = StudentData("Alex", 21)
    println("\nData Class: $s2")

    // -------------------------------------------------------------------------
    // 1️⃣1️⃣ INHERITANCE & POLYMORPHISM
    // -------------------------------------------------------------------------
    val p: Person = CollegeStudent("Bhanu", 20, "GIOE")
    p.display()

    // -------------------------------------------------------------------------
    // 1️⃣2️⃣ INTERFACES
    // -------------------------------------------------------------------------
    val pay1: Payment = UPI()
    pay1.pay(1000)

    val pay2: Payment = Card()
    pay2.pay(2000)

    // -------------------------------------------------------------------------
    // 1️⃣3️⃣ LAMBDA EXPRESSIONS
    // -------------------------------------------------------------------------
    val multiply: (Int, Int) -> Int = { x, y -> x * y }
    println("\nLambda Result: ${multiply(3, 4)}")

    // -------------------------------------------------------------------------
    // 1️⃣4️⃣ COLLECTION FUNCTIONS
    // -------------------------------------------------------------------------
    val filtered = list.filter { it.startsWith("K") }
    println("\nFiltered List:")
    filtered.forEach { println(it) }

    // -------------------------------------------------------------------------
    // 1️⃣5️⃣ EXCEPTION HANDLING
    // -------------------------------------------------------------------------
    try {
        val result = 10 / 0
        println(result)
    } catch (e: Exception) {
        println("\nException: ${e.message}")
    } finally {
        println("Finally block executed")
    }

    // -------------------------------------------------------------------------
    // 1️⃣6️⃣ FILE HANDLING (BASIC)
    // -------------------------------------------------------------------------
    val fileName = "demo.txt"
    java.io.File(fileName).writeText("Hello from Kotlin file handling")

    val fileData = java.io.File(fileName).readText()
    println("\nFile Content:")
    println(fileData)

    // -------------------------------------------------------------------------
    // 1️⃣7️⃣ COROUTINES (INTRO)
    // -------------------------------------------------------------------------
    println("\nCoroutines:")
    kotlinx.coroutines.runBlocking {
        kotlinx.coroutines.launch {
            kotlinx.coroutines.delay(500)
            println("Coroutine running")
        }
    }

    println("\n========= KOTLIN FULL COURSE END =========")
}

// =============================================================================
//                              FUNCTIONS
// =============================================================================
fun add(a: Int, b: Int): Int {
    return a + b
}

// Function overloading
fun add(a: Int, b: Int, c: Int): Int {
    return a + b + c
}

// =============================================================================
//                              CLASSES & OOP
// =============================================================================
class Student(val name: String, var age: Int) {

    fun display() {
        println("Student: $name, $age")
    }
}

// Data class (auto generates toString, equals, hashCode)
data class StudentData(val name: String, val age: Int)

// =============================================================================
//                              INHERITANCE
// =============================================================================
open class Person(val name: String, val age: Int) {

    open fun display() {
        println("Person: $name")
    }
}

class CollegeStudent(
    name: String,
    age: Int,
    private val college: String
) : Person(name, age) {

    override fun display() {
        println("$name studies at $college")
    }
}

// =============================================================================
//                              INTERFACES
// =============================================================================
interface Payment {
    fun pay(amount: Int)
}

class UPI : Payment {
    override fun pay(amount: Int) {
        println("Paid via UPI: $amount")
    }
}

class Card : Payment {
    override fun pay(amount: Int) {
        println("Paid via Card: $amount")
    }
}
