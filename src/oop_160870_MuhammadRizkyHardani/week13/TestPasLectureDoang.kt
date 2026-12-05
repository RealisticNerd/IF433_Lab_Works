package oop_160870_MuhammadRizkyHardani.week13

import java.io.File

data class Student(val name: String, val major: String,val money: Double, val sleepHours: Int, val numberAbsent: Int)

fun Student.toCsv() = "$name, $major, $money, $sleepHours, $numberAbsent"

fun fromCsv(line: String): Student {
    val parts = line.split(",")
    return Student(parts[0],parts[1],parts[2].toDouble(),parts[3].toInt(),parts[4].toInt())
}

fun saveStudent(students: List<Student>, path: String) {
    File(path).writeText(students.joinToString("\n"){it.toCsv()})
}

fun loadStudents(path: String): List<Student> {
    return try{
        File(path).readLines().map { fromCsv(it) }
    } catch (e: Exception){emptyList()}
}

fun main(){
    val students = listOf(
        Student("Abraham","Teknik Komputer",800000.0,3,1),
        Student("Azi","Arsitektur",22000.0,8,3),
        Student("Vito","Ilmu Komunikasi",120000.0,12,2),
        Student("Kappa","Sistem Informasi",10000.0,9,1),
        Student("Anakin","Informatika",900000.0,6,2)
    )
    saveStudent(students,"students.csv")

    val loaded = loadStudents("students.csv")
    loaded.forEach { println(it) }
}