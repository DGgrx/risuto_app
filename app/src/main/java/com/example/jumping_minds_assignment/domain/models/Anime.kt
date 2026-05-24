package com.example.jumping_minds_assignment.domain.models

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

@JsonClass(generateAdapter = true)
@Parcelize
@Entity(tableName = "anime")
data class Anime(
    val aired: Aired?,
    val background: String?,
    val broadcast: Broadcast?,
    val duration: String?,
    val episodes: Int?,
    val favorites: Int?,
    val genres: List<Genre>?,
    val images: Images?,
    @PrimaryKey val mal_id: Int?,
    val members: Int?,
    val popularity: Int?,
    val rank: Int?,
    val rating: String?,
    val score: Double?,
    val season: String?,
    val source: String?,
    val status: String?,
    val synopsis: String?,
    val title: String?,
    val title_english: String?,
    val title_japanese: String?,
    val trailer: Trailer?,
    val type: String?,
    val url: String?,
    val year: Int?,
    val isFavourite :Boolean = false
):Parcelable

@JsonClass(generateAdapter = true)
@Parcelize
data class Aired(
    val string: String?,
):Parcelable

@JsonClass(generateAdapter = true)
@Parcelize
data class Genre(
    val name: String?,
):Parcelable

@JsonClass(generateAdapter = true)
@Parcelize
data class Broadcast(
    val timezone: String?
):Parcelable

@JsonClass(generateAdapter = true)
@Parcelize
data class Webp(
    val large_image_url: String?,
):Parcelable

@JsonClass(generateAdapter = true)
@Parcelize
data class Images(
    val webp: Webp?
):Parcelable

@JsonClass(generateAdapter = true)
@Parcelize
data class Trailer(
    val embed_url: String?,
    val youtube_id: String?,
    val url: String?,
    val images: ImagesX?,
):Parcelable

@JsonClass(generateAdapter = true)
@Parcelize
data class ImagesX(
    val maximum_image_url:String?
):Parcelable
