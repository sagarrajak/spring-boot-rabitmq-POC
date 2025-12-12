package com.debaterr.app.spring_boot_rabitmq_POC.controller

import com.debaterr.app.spring_boot_rabitmq_POC.dto.Course
import com.debaterr.app.spring_boot_rabitmq_POC.dto.Student
import com.debaterr.app.spring_boot_rabitmq_POC.publisher.RabbitMqProducer
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1")
class MessageController(
private val producer: RabbitMqProducer
) {
    @GetMapping("/publish")
    public fun sendMessage(@RequestParam("message") message: String): ResponseEntity<String> {
        return try {
            producer.sendMessage(message)
            ResponseEntity.ok("Send")
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.BAD_REQUEST).body("something went wrong!");
        }
    }

    @PostMapping("course")
    fun createCourse(@RequestBody course: Course): ResponseEntity<Course> {
        // You can process, save to DB, publish to RabbitMQ etc.
        println("Received course: $course")

        var build = com.debaterr.app.spring_boot_rabitmq_POC.models.Course.newBuilder()
            .setCourseName(course.courseName)
            .setId(course.id)
            .addAllStudent(course.student.map { s ->
                com.debaterr.app.spring_boot_rabitmq_POC.models.Student.newBuilder()
                    .setId(s.id)
                    .setEmail(s.email)
                    .setFirstName(s.firstName)
                    .setLastName(s.lastName)
                    .build();
            })
            .build()
        producer.sendCourse(build);
        // returning same payload for now
        return ResponseEntity.ok(course)
    }
}