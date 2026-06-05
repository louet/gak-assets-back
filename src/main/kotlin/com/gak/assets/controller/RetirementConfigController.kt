package com.gak.assets.controller

import com.gak.assets.model.RetirementConfig
import com.gak.assets.repository.RetirementConfigRepository
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/configs/retirement")
class RetirementConfigController(private val retirementConfigRepository: RetirementConfigRepository) {

    @GetMapping
    fun getRetirementConfig(): RetirementConfig {
        return retirementConfigRepository.findById("default").orElseGet {
            RetirementConfig("default", 0, 0, 0, 0)
        }
    }

    @PutMapping
    fun updateRetirementConfig(@RequestBody config: RetirementConfig): RetirementConfig {
        config.id = "default"
        return retirementConfigRepository.save(config)
    }
}
