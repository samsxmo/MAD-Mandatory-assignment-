package com.example.mandatoryassignment.ui.persons

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.mandatoryassignment.data.model.Person
import com.example.mandatoryassignment.ui.auth.AuthViewModel
import com.example.mandatoryassignment.ui.navigation.Routes
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(
    navController: NavController,
    viewModel: PersonsViewModel,
    authViewModel: AuthViewModel
) {

    val persons by viewModel.persons.collectAsState()
    val loading by viewModel.loading.collectAsState()
    val error by viewModel.error.collectAsState()


    var searchQuery by remember { mutableStateOf("") }
    var sortBy by remember { mutableStateOf("name") }
    var ascending by remember { mutableStateOf(true) }
    val pullToRefreshState = rememberPullToRefreshState()


    val refreshData = {
        viewModel.loadPersons(
            sortBy = sortBy,
            filterName = if (searchQuery.isBlank()) null else searchQuery
        )
    }


    LaunchedEffect(searchQuery, sortBy) {
        if (searchQuery.isNotEmpty()) {
            delay(300) // Debounce: vent 300ms før API kald
        }
        refreshData()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mine Venner") },
                actions = {
                    // Log ud knap (Krav opfyldt)
                    TextButton(
                        onClick = {
                            authViewModel.logout()
                            navController.navigate(Routes.Login.route) {
                                popUpTo(0)
                            }
                        }
                    ) {
                        Text("Log ud", color = MaterialTheme.colorScheme.error)
                    }
                }
            )
        },
        floatingActionButton = {

            FloatingActionButton(onClick = { navController.navigate(Routes.AddPerson.route) }) {
                Icon(Icons.Default.Add, contentDescription = "Tilføj")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {

            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Søg efter navn...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                singleLine = true,
                shape = MaterialTheme.shapes.medium
            )

            Spacer(modifier = Modifier.height(8.dp))


            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                FilterChip(
                    selected = sortBy == "name",
                    onClick = { sortBy = "name" },
                    label = { Text("Navn") }
                )
                FilterChip(
                    selected = sortBy == "age",
                    onClick = { sortBy = "age" },
                    label = { Text("Alder") }
                )

                Spacer(modifier = Modifier.weight(1f))


                IconButton(onClick = { ascending = !ascending }) {
                    Text(if (ascending) "↑" else "↓", style = MaterialTheme.typography.titleLarge)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))


            PullToRefreshBox(
                isRefreshing = loading,
                onRefresh = { refreshData() },
                state = pullToRefreshState,
                modifier = Modifier.weight(1f)
            ) {
                if (error != null) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(text = error!!, color = MaterialTheme.colorScheme.error)
                    }
                } else if (persons.isEmpty() && !loading) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Ingen venner fundet.")
                    }
                } else {
                    val displayList = if (ascending) persons else persons.reversed()

                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        contentPadding = PaddingValues(bottom = 16.dp)
                    ) {
                        items(displayList) { person ->
                            PersonRow(
                                person = person,
                                onClick = {

                                    navController.navigate(Routes.EditPerson.createRoute(person.id))
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PersonRow(person: Person, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = person.name,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "Alder: ${person.age} år",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}