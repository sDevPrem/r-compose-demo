package com.sdevprem.remotecomposedemo.common

import com.google.gson.annotations.SerializedName

data class Action(
    @SerializedName("name")
    val name: String,
    @SerializedName("data")
    val data: String
)