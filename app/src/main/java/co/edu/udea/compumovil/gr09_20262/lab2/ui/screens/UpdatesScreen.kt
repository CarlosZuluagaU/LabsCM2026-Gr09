package co.edu.udea.compumovil.gr09_20262.lab2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import co.edu.udea.compumovil.gr09_20262.lab2.R
import co.edu.udea.compumovil.gr09_20262.lab2.ui.ReplyViewModel
import java.text.DateFormat
import java.util.Date

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpdatesScreen(
    viewModel: ReplyViewModel,
    onEmailClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val remote by viewModel.remoteEmails.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()
    // Cuando el Worker trae correos nuevos, se muestran arriba.
    LaunchedEffect(remote.firstOrNull()?.id) { listState.animateScrollToItem(0) }
    val lastSync by viewModel.lastSyncMillis.collectAsStateWithLifecycle()

    val lastSyncText = lastSync?.let {
        DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT).format(Date(it))
    } ?: stringResource(R.string.never_synced)

    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(title = { Text(stringResource(R.string.updates_title)) }) }
    ) { innerPadding ->
        Column(Modifier.padding(innerPadding)) {
            Text(
                text = stringResource(R.string.updates_explanation),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = stringResource(R.string.last_sync, lastSyncText),
                    style = MaterialTheme.typography.bodyLarge
                )
                Button(onClick = { viewModel.syncNow() }) {
                    Icon(Icons.Filled.Refresh, contentDescription = null)
                    Text(
                        text = stringResource(R.string.action_sync_now),
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }

            if (remote.isEmpty()) {
                EmptyState(stringResource(R.string.no_remote_emails))
            } else {
                LazyColumn(Modifier.fillMaxSize(), state = listState) {
                    items(remote, key = { it.id }) { email ->
                        EmailRow(email = email, onClick = { onEmailClick(email.id) })
                    }
                }
            }
        }
    }
}
