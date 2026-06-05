package com.gak.assets.model

import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "retirement_configs")
class RetirementConfig(
    @Id
    var id: String = "default",
    var passed: Int = 0,
    var total: Int = 0,
    var year: Int = 0,
    var month: Int = 0
)
