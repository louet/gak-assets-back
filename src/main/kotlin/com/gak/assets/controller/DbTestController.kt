package com.gak.assets.controller

import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/test")
class DbTestController(private val jdbcTemplate: JdbcTemplate) {

    @GetMapping("/db")
    fun testDbConnection(): Map<String, Any> {
        return try {
            // Run a simple query to fetch PostgreSQL version
            val version = jdbcTemplate.queryForObject("SELECT version()", String::class.java)
            mapOf(
                "status" to "success",
                "message" to "Successfully connected to the database!",
                "database_version" to (version ?: "unknown")
            )
        } catch (e: Exception) {
            mapOf(
                "status" to "error",
                "message" to "Failed to connect to the database",
                "error" to (e.message ?: "Unknown error")
            )
        }
    }
}
