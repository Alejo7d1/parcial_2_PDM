package com.pdmcourse2026.basictemplate.screens.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VoteScreen(
    onNavigateToResults: () -> Unit,
    viewModel: VoteViewModel = viewModel()
) {
    val votes by viewModel.votes.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Candidatos") },
                actions = {
                    Button(
                        onClick = onNavigateToResults,
                        modifier = Modifier.padding(end = 8.dp)
                    ) {
                        Text("Ver Resultados")
                    }
                }
            )
        }
    ) { innerPadding ->
        if (isLoading && votes.isEmpty()) {
            Box(Modifier.fillMaxSize(), Alignment.Center) { CircularProgressIndicator() }
        } else {
            LazyColumn(modifier = Modifier.padding(innerPadding)) {
                items(votes) { candidate ->
                    ListItem(
                        headlineContent = { Text(candidate.name) },
                        modifier = Modifier.clickable {
                            viewModel.vote(candidate.id) { onNavigateToResults() }
                        }
                    )
                    HorizontalDivider()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultScreen(
    onBack: () -> Unit,
    viewModel: VoteViewModel = viewModel()
) {
    val votes by viewModel.votes.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.fetchVotes()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Resultados") },
                navigationIcon = {
                    Button(onClick = onBack, modifier = Modifier.padding(start = 8.dp)) {
                        Text("Volver")
                    }
                }
            )
        }
    ) { innerPadding ->
        if (isLoading && votes.isEmpty()) {
            Box(Modifier.fillMaxSize(), Alignment.Center) { CircularProgressIndicator() }
        } else {
            LazyColumn(modifier = Modifier.padding(innerPadding)) {
                items(votes) { vote ->
                    ListItem(
                        headlineContent = { Text(vote.name) },
                        trailingContent = { Text("${vote.votes} votos") }
                    )
                    HorizontalDivider()
                }
            }
        }
    }
}
