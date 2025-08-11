package com.tomljanovic.matko.githubrepositoriesapp.presentation.details

import android.webkit.WebView
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.tomljanovic.matko.githubrepositoriesapp.R
import com.tomljanovic.matko.githubrepositoriesapp.domain.model.GithubRepo
import com.tomljanovic.matko.githubrepositoriesapp.presentation.components.cards.GithubDetailsCard
import com.tomljanovic.matko.githubrepositoriesapp.presentation.components.utils.ErrorPopup
import com.tomljanovic.matko.githubrepositoriesapp.presentation.components.utils.GithubRepoTopBar

@Composable
fun GithubRepoDetailsScreen(
    modifier: Modifier = Modifier,
    githubRepo: GithubRepo,
    onBackPressed: () -> Unit
) {
    // This variable will be used to show the WebView. It is saveable since the screen should
    // still be displayed if the user rotates the screen, for instance
    var showWebView by rememberSaveable { mutableStateOf(false) }
    var pageTitle by remember { mutableStateOf("") }

    // Don't leave the screen if webView is open. First return the details page.
    val handleBackAction: () -> Unit = {
        if (showWebView) {
            showWebView = false
        } else {
            onBackPressed()
        }
    }

    BackHandler { handleBackAction() }

    Scaffold(
        topBar = {
            GithubRepoTopBar(
                title = "",
                showBackArrow = true,
                onBackPress = { handleBackAction() }
            )
        }
    ) { innerPadding ->
        // Remember the scroll state for vertical scrolling
        // Handles landscape mode so the card contents are not cut off
        val scrollState = rememberScrollState()

        Column(modifier = Modifier
            .padding(innerPadding)
            .verticalScroll(scrollState)) {

            Text(
                text = pageTitle,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier
                    .padding(start = 16.dp, bottom = 8.dp)
            )

            Box {
                // Display the details card
                if (!showWebView) {
                    pageTitle = stringResource(R.string.repository_details)
                    GithubDetailsCard(
                        githubRepo = githubRepo,
                        onVisitRepository = { showWebView = true }
                    )
                }

                // Display the WebView and handle back button presses to return to the details card
                if (showWebView) {
                    pageTitle = stringResource(R.string.repository_webpage)
                    // If the URL is empty, show an error popup
                    if (githubRepo.url.isEmpty()) {
                        ErrorPopup(
                            errorText = stringResource(R.string.invalid_url),
                            onDismiss = { showWebView = false }
                        )
                        return@Scaffold
                    }

                    GithubWebView(url = githubRepo.url)
                }
            }
        }
    }
}

// A composable that displays a WebView inside an AndroidView composable. We are storing the
// webView instance to handle state and back button presses.
@Composable
fun GithubWebView(url: String) {
    var webView: WebView? by remember { mutableStateOf(null) }

    // The AndroidView encloses a WebView which will be displayed over the whole screen to the user
    AndroidView(
        factory = { context ->
            WebView(context).apply {
                webView = this
                settings.javaScriptEnabled = true

                settings.loadWithOverviewMode = true
                settings.useWideViewPort = true
                settings.setSupportZoom(true)
                loadUrl(url)
            }
        },
        update = { webViewLocal ->
            if (webView != null && webViewLocal.url != webView?.url) {
                webViewLocal.loadUrl(url)
            }
        },
        modifier = Modifier.fillMaxSize()
    )
}