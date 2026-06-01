package com.pdmcourse2026.basictemplate.data.repository

import android.util.Log
import io.ktor.http.ContentType
import com.pdmcourse2026.basictemplate.data.api.VoteAPI
import com.pdmcourse2026.basictemplate.data.dto.PostVoteDTO
import com.pdmcourse2026.basictemplate.data.dto.VoteDTO
import com.pdmcourse2026.basictemplate.data.dto.toModel
import com.pdmcourse2026.basictemplate.data.model.Vote
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.contentType


class VoteApiRepository(private val httpClient: HttpClient): VoteAPI {
    override suspend fun getVotes(): List<Vote> {
        try {
            val response: List<VoteDTO> = httpClient.get("options").body()
            return response.map {it.toModel() }
        } catch (e: Exception){
            Log.e("NoteRepository", "Error: ${e.message}")
            throw e
        }
    }

    override suspend fun postVote(id: Int): Result<VoteDTO> {
        try {
            val request = PostVoteDTO(id = id)
            val response: VoteDTO = httpClient.post("vote"){
                contentType(ContentType.Application.Json)
                setBody(request)
            }.body()
            return Result.success(response)

        }catch (e: Exception){
            return Result.failure(e)
        }
    }
}