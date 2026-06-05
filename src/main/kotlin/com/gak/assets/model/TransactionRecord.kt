package com.gak.assets.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "transaction_records")
class TransactionRecord(
    @Id
    var id: String = "",
    var type: String = "", // deposit, withdrawal
    var isRecurring: Boolean = false,
    var account: String = "",
    
    @Column(name = "transaction_date")
    var date: String = "", // YYYY-MM-DD or day number (e.g. '1')
    
    var amount: Double = 0.0,
    var description: String = ""
)
