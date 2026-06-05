package com.gak.assets.repository

import com.gak.assets.model.DividendRecord
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface DividendRecordRepository : JpaRepository<DividendRecord, String>
