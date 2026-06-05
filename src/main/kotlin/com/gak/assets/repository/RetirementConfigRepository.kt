package com.gak.assets.repository

import com.gak.assets.model.RetirementConfig
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface RetirementConfigRepository : JpaRepository<RetirementConfig, String>
