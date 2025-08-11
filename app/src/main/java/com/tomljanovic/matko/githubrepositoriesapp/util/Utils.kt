package com.tomljanovic.matko.githubrepositoriesapp.util

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build

object Utils {
    // Parse the Link header to get the next page URL from the response headers
    fun parseLinkHeader(linkHeader: String?): String? {
        if (linkHeader == null) return null
        val links = linkHeader.split(",").map { it.trim() }
        for (link in links) {
            val parts = link.split(";")
            if (parts.size == 2) {
                val url = parts[0].trim().removeSurrounding("<", ">")
                val rel = parts[1].trim()
                if (rel == "rel=\"next\"") {
                    return url
                }
            }
        }
        return null
    }

    // Check for internet availability
    fun isInternetAvailable(context: Context): Boolean {
        val connectivityManager =
            context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

        val network = connectivityManager.activeNetwork ?: return false
        val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false

        return capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)
    }
}