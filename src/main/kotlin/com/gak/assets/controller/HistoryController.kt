package com.gak.assets.controller

import com.gak.assets.model.AccountTotalRecord
import com.gak.assets.model.DividendRecord
import com.gak.assets.model.TransactionRecord
import com.gak.assets.repository.AccountTotalRecordRepository
import com.gak.assets.repository.DividendRecordRepository
import com.gak.assets.repository.TransactionRecordRepository
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/history")
class HistoryController(
    private val accountTotalRecordRepository: AccountTotalRecordRepository,
    private val dividendRecordRepository: DividendRecordRepository,
    private val transactionRecordRepository: TransactionRecordRepository
) {

    // --- Account Totals ---
    @GetMapping("/totals")
    fun getAllTotals(): List<AccountTotalRecord> = accountTotalRecordRepository.findAll()

    @PostMapping("/totals")
    fun createTotalRecord(@RequestBody record: AccountTotalRecord): AccountTotalRecord =
        accountTotalRecordRepository.save(record)

    @PutMapping("/totals/{id}")
    fun updateTotalRecord(@PathVariable id: String, @RequestBody record: AccountTotalRecord): AccountTotalRecord {
        record.id = id
        return accountTotalRecordRepository.save(record)
    }

    @DeleteMapping("/totals/{id}")
    fun deleteTotalRecord(@PathVariable id: String) = accountTotalRecordRepository.deleteById(id)


    // --- Dividends ---
    @GetMapping("/dividends")
    fun getAllDividends(): List<DividendRecord> = dividendRecordRepository.findAll()

    @PostMapping("/dividends")
    fun createDividendRecord(@RequestBody record: DividendRecord): DividendRecord =
        dividendRecordRepository.save(record)

    @PutMapping("/dividends/{id}")
    fun updateDividendRecord(@PathVariable id: String, @RequestBody record: DividendRecord): DividendRecord {
        record.id = id
        return dividendRecordRepository.save(record)
    }

    @DeleteMapping("/dividends/{id}")
    fun deleteDividendRecord(@PathVariable id: String) = dividendRecordRepository.deleteById(id)


    // --- Transactions ---
    @GetMapping("/transactions")
    fun getAllTransactions(): List<TransactionRecord> = transactionRecordRepository.findAll()

    @PostMapping("/transactions")
    fun createTransactionRecord(@RequestBody record: TransactionRecord): TransactionRecord =
        transactionRecordRepository.save(record)

    @PutMapping("/transactions/{id}")
    fun updateTransactionRecord(@PathVariable id: String, @RequestBody record: TransactionRecord): TransactionRecord {
        record.id = id
        return transactionRecordRepository.save(record)
    }

    @DeleteMapping("/transactions/{id}")
    fun deleteTransactionRecord(@PathVariable id: String) = transactionRecordRepository.deleteById(id)
}
