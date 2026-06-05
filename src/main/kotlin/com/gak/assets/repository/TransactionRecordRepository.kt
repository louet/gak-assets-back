package com.gak.assets.repository

import com.gak.assets.model.TransactionRecord
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface TransactionRecordRepository : JpaRepository<TransactionRecord, String>
