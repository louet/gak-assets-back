package com.gak.assets.model

import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "holdings")
class Holding(
    @Id
    var id: String = "",
    var name: String = "",
    var ticker: String = "",
    var market: String = "", // KOSPI, ETF, NASDAQ, CASH
    var quantity: Double = 0.0,
    var averagePrice: Double = 0.0,
    var account: String = "",
    var color: String = ""
)
