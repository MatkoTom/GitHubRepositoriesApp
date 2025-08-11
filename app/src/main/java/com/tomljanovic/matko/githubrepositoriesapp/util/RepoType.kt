package com.tomljanovic.matko.githubrepositoriesapp.util

import android.net.Uri
import android.os.Build
import android.os.Bundle
import androidx.navigation.NavType
import com.tomljanovic.matko.githubrepositoriesapp.domain.model.GithubRepo
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

// Custom NavType for GithubRepo objects used during Compose Navigation
val RepoType = object : NavType<GithubRepo>(
    isNullableAllowed = false
) {
    override fun get(bundle: Bundle, key: String): GithubRepo? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            bundle.getParcelable(key, GithubRepo::class.java)
        } else {
            @Suppress("DEPRECATION")
            bundle.getParcelable(key)
        }
    }

    override fun parseValue(value: String): GithubRepo {
        return Json.decodeFromString<GithubRepo>(value)
    }

    // Manually overridden function. Will deserialize object into a string which can be used by
    // Compose Navigation routing. Also, wrapped in Uri.encode to handle special characters which
    // we have in our url and avatarUrl fields.
    override fun serializeAsValue(value: GithubRepo): String {
        return Uri.encode(Json.encodeToString(value))
    }

    override fun put(bundle: Bundle, key: String, value: GithubRepo) {
        bundle.putParcelable(key, value)
    }
}