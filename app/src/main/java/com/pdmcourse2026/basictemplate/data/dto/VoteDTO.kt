package com.pdmcourse2026.basictemplate.data.dto

import com.pdmcourse2026.basictemplate.data.model.Vote
import kotlinx.serialization.Serializable

@Serializable
data class VoteDTO(
    val id: Int,
    val name: String,
    val imageUrl: String,
    val votes: Int
)
@Serializable
data class PostVoteDTO(
    val id: Int
)

fun VoteDTO.toModel(): Vote{
    return Vote(
        id = id,
        name = name,
        imageUrl = imageUrl,
        votes = votes
    )
}