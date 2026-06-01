package com.pdmcourse2026.basictemplate.data.api

import com.pdmcourse2026.basictemplate.data.dto.VoteDTO
import com.pdmcourse2026.basictemplate.data.model.Vote

interface VoteAPI {
    suspend fun getVotes(): List<Vote>

    suspend fun postVote(id: Int): Result<VoteDTO>
}