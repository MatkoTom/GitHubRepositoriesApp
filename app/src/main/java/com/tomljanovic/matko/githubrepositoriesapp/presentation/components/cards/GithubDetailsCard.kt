package com.tomljanovic.matko.githubrepositoriesapp.presentation.components.cards

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.tomljanovic.matko.githubrepositoriesapp.R
import com.tomljanovic.matko.githubrepositoriesapp.domain.model.GithubRepo
import com.tomljanovic.matko.githubrepositoriesapp.ui.theme.linkColor

// A composable that displays the details of a GithubRepo. It shows the owner's avatar, the name
// and description of the repository and also a button to visit the repository via WebView.
@Composable
fun GithubDetailsCard(
    githubRepo: GithubRepo,
    onVisitRepository: () -> Unit
) {
    Card(
        modifier = Modifier
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            AsyncImage(
                model = githubRepo.avatarUrl,
                contentDescription = stringResource(R.string.owner_avatar),
                modifier = Modifier
                    .size(90.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = githubRepo.name,
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = githubRepo.description,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = githubRepo.url,
                color = linkColor,
                textDecoration = TextDecoration.Underline,
                modifier = Modifier.clickable {
                    onVisitRepository()
                },
                textAlign = TextAlign.Center,
            )

            // Could also have a button to open the url. But task specified clickable link
//            Button(
//                onClick = onVisitRepository,
//                modifier = Modifier.fillMaxWidth()
//            ) {
//                Text(
//                    text = stringResource(R.string.visit_repository)
//                )
//            }
        }
    }
}