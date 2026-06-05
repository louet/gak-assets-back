package com.gak.assets.repository

import com.gak.assets.model.AccountTotalRecord
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface AccountTotalRecordRepository : JpaRepository<AccountTotalRecord, String>
