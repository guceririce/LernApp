package de.lern.lernapp.ui.tracker

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import de.lern.lernapp.data.model.ApplicationStatus
import de.lern.lernapp.data.model.JobApplication
import de.lern.lernapp.ui.feed.MatchScoreBadge

@Composable
fun TrackerScreen(
    viewModel: TrackerViewModel
) {
    val applications by viewModel.applications.collectAsState()
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Saved", "Applied", "Interviewing", "Offers/Other")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Application Pipeline Tracker",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title, fontSize = 13.sp) }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        val filteredApps = applications.filter { app ->
            when (selectedTab) {
                0 -> app.status == ApplicationStatus.SAVED
                1 -> app.status == ApplicationStatus.APPLIED
                2 -> app.status == ApplicationStatus.INTERVIEWING
                else -> app.status == ApplicationStatus.OFFER || app.status == ApplicationStatus.REJECTED
            }
        }

        if (filteredApps.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No applications in this category.")
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                items(filteredApps) { app ->
                    ApplicationCard(
                        application = app,
                        onStatusChanged = { newStatus -> viewModel.updateStatus(app, newStatus) },
                        onDelete = { viewModel.deleteApplication(app.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun ApplicationCard(
    application: JobApplication,
    onStatusChanged: (ApplicationStatus) -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = application.jobTitle,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                MatchScoreBadge(score = application.matchScore)
            }

            Text(
                text = "${application.company} • ${application.portalSource}",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.secondary
            )

            if (application.attachedDocNames.isNotEmpty()) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "📁 Attached: ${application.attachedDocNames}",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.tertiary
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    FilterChip(
                        selected = application.status == ApplicationStatus.APPLIED,
                        onClick = { onStatusChanged(ApplicationStatus.APPLIED) },
                        label = { Text("Applied", fontSize = 11.sp) }
                    )
                    FilterChip(
                        selected = application.status == ApplicationStatus.INTERVIEWING,
                        onClick = { onStatusChanged(ApplicationStatus.INTERVIEWING) },
                        label = { Text("Interviewing", fontSize = 11.sp) }
                    )
                }

                IconButton(onClick = onDelete) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete", tint = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}
