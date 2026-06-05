package com.gak.assets.model

import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "account_configs")
class AccountConfig(
    @Id
    var accountName: String = "",
    var totalAssets: Long = 0,
    var principal: Long = 0,
    var monthGain: Long = 0,
    var yearGain: Long = 0,
    var investmentDays: Int = 0,
    var annualGoal: Long = 0,
    var annualCurrent: Long = 0,
    var targetGoal: Long = 0
)
