package com.gak.assets.controller

import com.gak.assets.model.AccountConfig
import com.gak.assets.repository.AccountConfigRepository
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/configs/accounts")
class AccountConfigController(private val accountConfigRepository: AccountConfigRepository) {

    @GetMapping
    fun getAllConfigs(): List<AccountConfig> = accountConfigRepository.findAll()

    @PostMapping
    fun saveConfig(@RequestBody config: AccountConfig): AccountConfig = accountConfigRepository.save(config)

    @PutMapping("/{accountName}")
    fun updateConfig(@PathVariable accountName: String, @RequestBody config: AccountConfig): AccountConfig {
        config.accountName = accountName
        return accountConfigRepository.save(config)
    }
}
