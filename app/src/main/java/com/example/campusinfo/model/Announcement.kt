package com.example.campusinfo.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Announcement(
    val id: Int,
    val title: String,
    val date: String,
    val content: String
) : Parcelable
