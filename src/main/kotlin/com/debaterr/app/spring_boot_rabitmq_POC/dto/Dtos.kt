package com.debaterr.app.spring_boot_rabitmq_POC.dto

data class Course(
    val id: Int,
    val courseName: String,
    val student: List<Student>
)

data class Student(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phone: List<PhoneNumber>
) {
    data class PhoneNumber(
        val number: String,
        val type: PhoneType
    )

    enum class PhoneType {
        MOBILE,
        LANDLINE
    }
}