package com.example.rest_service

import org.springframework.stereotype.Service
import java.util.concurrent.atomic.AtomicLong

private const val TEMPLATE = "Hello, %s!"

@Service
class GreetingService {
    private val counter = AtomicLong()

    fun greeting(name: String): Greeting {
        return Greeting(counter.incrementAndGet(), TEMPLATE.format(name))
    }
}