package com.gak.assets.model

import jakarta.persistence.*

@Entity
@Table(name = "account_total_records")
class AccountTotalRecord(
    @Id
    var id: String = "",
    
    @Column(name = "record_year")
    var year: Int = 0,
    
    @Column(name = "record_month")
    var month: Int = 0,
    
    var total: Double = 0.0,
    var mainAccount: String = "",

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "account_total_balances", joinColumns = [JoinColumn(name = "record_id")])
    @MapKeyColumn(name = "account_name")
    @Column(name = "balance")
    var balances: Map<String, Double> = HashMap()
)
