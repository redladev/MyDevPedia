package com.reddev.mydevpedia

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Language(
    val name: String,
    val category: String,
    val logo: Int,
    val description: String,
    val helloWorld: String,
    val color: Int
) : Parcelable
