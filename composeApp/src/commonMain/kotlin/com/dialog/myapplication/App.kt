package com.dialog.myapplication

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.window.core.layout.WindowWidthSizeClass

@Composable
@Preview
fun App() {
    val info = currentWindowAdaptiveInfo()
    val widthClass = info.windowSizeClass.windowWidthSizeClass
    val isExpanded = widthClass == WindowWidthSizeClass.EXPANDED

    Scaffold { padding ->
        if (isExpanded) {
            Row(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                ScreenContent(isExpanded)
            }
        } else {
            Column(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                ScreenContent(isExpanded)
            }
        }
    }
}

@Composable
fun ScreenContent(isExpanded: Boolean){
    var showDialog by remember { mutableStateOf(false) }

    val list = listOf(
        "Noida",
        "Banglore",
        "Mumbai",
        "Hyderabad",
        "Chennai",
        "Gurugram",
        "Lucknow"
    )

    Text("Welcome to KMP", style = MaterialTheme.typography.headlineMedium)
    Spacer(modifier = Modifier.size(16.dp))

    Text("Platform: ${if(isExpanded) "Web /Large Screen" else "Mobile Screen"}", style = MaterialTheme.typography.headlineMedium)
    Spacer(modifier = Modifier.size(16.dp))

    Text("Adaptive ui research", color = MaterialTheme.colorScheme.primary)
    Spacer(modifier = Modifier.size(16.dp))

    Button(
        onClick = { showDialog = true }
    ) {
        Text("Open Dialog")
    }

    AppDialog(
        showDialog = showDialog,
        dataList = list,
        onDismiss = { showDialog = false }
    )
}

@Composable
fun AppDialog(
    showDialog: Boolean,
    dataList: List<String>, onDismiss: () -> Unit
) {
    var searchText by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }

    val filteredList = dataList.filter {
        it.contains(searchText, ignoreCase = true)
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = onDismiss,
            title = {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Select Pickup Location",
                        fontWeight = FontWeight.SemiBold
                    )

                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close"
                        )
                    }
                }
            },
            text = {
                Column(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = searchText,
                        onValueChange = {
                            searchText = it
                            if (it.isEmpty()) {
                                expanded = false
                            } else {
                                expanded = true
                            }
                        },
                        placeholder = { Text("Search address or city") },
                        trailingIcon = {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Search"
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    )

                    if (expanded) {
                        Card(
                            modifier = Modifier.fillMaxWidth().zIndex(1f),
                            elevation = CardDefaults.cardElevation(8.dp)) {
                            LazyColumn(
                                modifier = Modifier.heightIn(max = 200.dp)
                            ) {
                                items(filteredList) { item ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable {
                                                searchText = item
                                                expanded = false
                                            }
                                            .padding(12.dp)
                                    ) {
                                        Icon(
                                            Icons.Default.LocationOn,
                                            contentDescription = null)

                                        Spacer(Modifier.width(8.dp))

                                        Text(item)
                                    }
                                }
                            }
                        }
                    } else {
                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = "Close"
                            )

                            Text(
                                text = "No location selected",
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(onClick = onDismiss) {
                    Text("OK")
                }
            },
            dismissButton = {
                Button(onClick = onDismiss) {
                    Text("Cancel")
                }
            }
        )
    }
}