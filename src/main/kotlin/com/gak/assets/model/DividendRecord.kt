package com.gak.assets.model

import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "dividend_records")
class DividendRecord(
    @Id
    var id: String = "",
    var date: String = "", // YYYY-MM-DD
    var accountType: String = "",
    var ticker: String = "",
    var name: String = "",
    var krwAmount: Double = 0.0,
    var usdAmount: Double = 0.0
)
