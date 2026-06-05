package com.gak.assets.repository

import com.gak.assets.model.Holding
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface HoldingRepository : JpaRepository<Holding, String>
