package com.example.rest_service

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController


@RestController
class GreetingController(
    private val greetingService: GreetingService
) {

    @GetMapping("/greeting")
    fun greeting(@RequestParam(defaultValue = "World") name: String): Greeting =
        greetingService.greeting(name)
}