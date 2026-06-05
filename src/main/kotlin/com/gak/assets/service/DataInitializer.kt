package com.gak.assets.service

import com.gak.assets.model.*
import com.gak.assets.repository.*
import org.springframework.boot.CommandLineRunner
import org.springframework.stereotype.Component

@Component
class DataInitializer(
    private val holdingRepository: HoldingRepository,
    private val accountConfigRepository: AccountConfigRepository,
    private val retirementConfigRepository: RetirementConfigRepository,
    private val accountTotalRecordRepository: AccountTotalRecordRepository,
    private val dividendRecordRepository: DividendRecordRepository,
    private val transactionRecordRepository: TransactionRecordRepository
) : CommandLineRunner {

    override fun run(vararg args: String) {
        // Seed holdings
        if (holdingRepository.count() == 0L) {
            holdingRepository.saveAll(listOf(
                Holding("1", "KODEX 200TR", "278530", "ETF", 1260.0, 36590.0, "일반계좌1", "#2563eb"),
                Holding("2", "현금", "CASH", "CASH", 9080000.0, 1.0, "일반계좌1", "#f59e0b"),
                Holding("3", "KODEX 미국 S&P500", "379800", "ETF", 350.0, 23927.0, "일반계좌1", "#10b981"),
                Holding("4", "TIME 미국나스닥100채권혼합", "0019K0", "ETF", 570.0, 12945.0, "일반계좌1", "#ef4444"),
                Holding("5", "ACE 미국나스닥100미국채공동구매", "438100", "ETF", 361.0, 11847.0, "일반계좌1", "#8b5cf6"),
                Holding("6", "KODEX 미국나스닥100레버리지", "379810", "ETF", 160.0, 26633.0, "일반계좌1", "#ec4899"),
                Holding("7", "KODEX 레버리지", "122630", "ETF", 60.0, 10000.0, "일반계좌1", "#06b6d4")
            ))
        }

        // Seed account configs
        if (accountConfigRepository.count() == 0L) {
            accountConfigRepository.saveAll(listOf(
                AccountConfig("일반계좌1", 25000000L, 15000000L, 20000L, 4000000L, 620, 5000000L, 2000000L, 200000000L),
                AccountConfig("일반계좌2", 15000000L, 8000000L, -10000L, 2500000L, 450, 3000000L, 1000000L, 100000000L),
                AccountConfig("개인연금1", 30000000L, 15000000L, 50000L, 8000000L, 1200, 6000000L, 3000000L, 300000000L),
                AccountConfig("개인연금2", 10000000L, 5816934L, 15000L, 2000000L, 500, 2000000L, 500000L, 100000000L),
                AccountConfig("IRP 1", 15000000L, 8000000L, -5000L, 3500000L, 800, 3000000L, 1500000L, 150000000L),
                AccountConfig("IRP 2", 8000000L, 4000000L, 8000L, 1500000L, 300, 2000000L, 1000000L, 80000000L),
                AccountConfig("ISA", 12150000L, 5000000L, 120000L, 4850000L, 620, 20000000L, 8000000L, 100000000L),
                AccountConfig("퇴직금DC", 8331725L, 3000000L, -120000L, 31878830L, 1210, 9000000L, 4500000L, 500000000L),
                AccountConfig("총계좌", 123481725L, 63816934L, 0L, 36728830L, 1590, 9000000L, 3753000L, 1000000000L)
            ))
        }

        // Seed retirement config
        if (retirementConfigRepository.count() == 0L) {
            retirementConfigRepository.save(RetirementConfig("default", 53, 287, 2045, 12))
        }

        // Seed account total records
        if (accountTotalRecordRepository.count() == 0L) {
            val record1 = AccountTotalRecord("t-1", 2026, 5, 123481725.0, "일반계좌1", mapOf("일반계좌1" to 123481725.0))
            val record2 = AccountTotalRecord("t-2", 2026, 4, 95247845.0, "일반계좌1", mapOf("일반계좌1" to 95247845.0))
            val record3 = AccountTotalRecord("t-3", 2026, 3, 81000000.0, "일반계좌1", mapOf("일반계좌1" to 81000000.0))
            accountTotalRecordRepository.saveAll(listOf(record1, record2, record3))
        }

        // Seed dividend records
        if (dividendRecordRepository.count() == 0L) {
            dividendRecordRepository.saveAll(listOf(
                DividendRecord("d-1", "2026-05-06", "일반 계좌", "379810", "KODEX 미국나스닥100", 10880.0, 0.0),
                DividendRecord("d-2", "2026-02-03", "일반 계좌", "379800", "KODEX 미국 S&P500", 41412.0, 0.0),
                DividendRecord("d-3", "2026-02-03", "일반 계좌", "360200", "ACE 미국 S&P500", 31385.0, 0.0)
            ))
        }

        // Seed transaction records
        if (transactionRecordRepository.count() == 0L) {
            transactionRecordRepository.saveAll(listOf(
                TransactionRecord("tx-1", "deposit", true, "일반계좌1", "22", 500000.0, "월 정기 입금"),
                TransactionRecord("tx-2", "deposit", true, "일반계좌1", "22", 250000.0, "월 정기 입금"),
                TransactionRecord("tx-3", "deposit", true, "일반계좌1", "24", 500000.0, "월 정기 입금")
            ))
        }
    }
}
