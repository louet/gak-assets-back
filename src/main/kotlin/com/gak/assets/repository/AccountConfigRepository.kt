package com.gak.assets.repository

import com.gak.assets.model.AccountConfig
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface AccountConfigRepository : JpaRepository<AccountConfig, String>
