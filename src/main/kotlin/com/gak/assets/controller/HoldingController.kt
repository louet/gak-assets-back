package com.gak.assets.controller

import com.gak.assets.model.Holding
import com.gak.assets.repository.HoldingRepository
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/holdings")
class HoldingController(private val holdingRepository: HoldingRepository) {

    @GetMapping
    fun getAllHoldings(): List<Holding> = holdingRepository.findAll()

    @PostMapping
    fun createHolding(@RequestBody holding: Holding): Holding = holdingRepository.save(holding)

    @PutMapping("/{id}")
    fun updateHolding(@PathVariable id: String, @RequestBody holding: Holding): Holding {
        holding.id = id
        return holdingRepository.save(holding)
    }

    @DeleteMapping("/{id}")
    fun deleteHolding(@PathVariable id: String) = holdingRepository.deleteById(id)
}
