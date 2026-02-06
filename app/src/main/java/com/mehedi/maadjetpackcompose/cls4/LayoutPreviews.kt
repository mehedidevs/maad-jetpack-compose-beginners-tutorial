package com.mehedi.maadjetpackcompose.cls4


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

//Doc Link https://docs.google.com/document/d/1daDkKtZDpnFmkeEvinc8gp6oElfYNkHZJZEPZyMuJbU/edit?usp=sharing
/* ---------------------------------------------------
   COLUMN EXAMPLES
--------------------------------------------------- */

@Preview(showBackground = true)
@Composable
fun ColumnBasicPreview() {
    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        Text("Title")
        Text("Subtitle")
        Button(onClick = {}) {
            Text("Action")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ColumnCenteredPreview() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("John Doe", style = MaterialTheme.typography.titleLarge)
        Text("Android Engineer")
        Button(onClick = {}) {
            Text("Follow")
        }
    }
}



/* ---------------------------------------------------
   ROW EXAMPLES
--------------------------------------------------- */

@Preview(showBackground = true)
@Composable
fun RowBasicPreview() {
    Row(
        modifier = Modifier.padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Home")
        Spacer(modifier = Modifier.width(8.dp))
        Text("Settings")
    }
}

@Preview(showBackground = true)
@Composable
fun RowToolbarPreview() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Dashboard", style = MaterialTheme.typography.titleMedium)
        Icon(Icons.Default.Settings, contentDescription = "Settings")
    }
}

@Preview(showBackground = true)
@Composable
fun RowWeightPreview() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Button(
            modifier = Modifier.weight(1f),
            onClick = {}
        ) {
            Text("Accept")
        }

        Spacer(modifier = Modifier.width(8.dp))
        Button(
            modifier = Modifier.weight(1f),
            onClick = {}
        ) {
            Text("Decline")
        }
    }
}

/* ---------------------------------------------------
   BOX EXAMPLES
--------------------------------------------------- */

@Preview(showBackground = true)
@Composable
fun BoxBasicPreview() {
    Box(
        modifier = Modifier
            .size(150.dp)
            .background(Color.LightGray),
        contentAlignment = Alignment.Center
    ) {
        Text("Centered")
    }
}

@Preview(showBackground = true)
@Composable
fun BoxOverlayPreview() {
    Box(
        modifier = Modifier.size(200.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Gray)
        )

        Text(
            text = "NEW",
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .background(Color.Black.copy(alpha = 0.6f))
                .padding(8.dp),
            color = Color.White
        )
    }
}

@Preview(showBackground = true)
@Composable
fun BoxMultipleAlignmentPreview() {
    Box(
        modifier = Modifier
            .size(200.dp)
            .background(Color(0xFFE0E0E0))
    ) {
        Text("Top Start", Modifier.align(Alignment.TopStart))
        Text("Center", Modifier.align(Alignment.Center))
        Text("Bottom End", Modifier.align(Alignment.BottomEnd))
        Text("Bottom End", Modifier.align(Alignment.BottomStart))
    }
}

/* ---------------------------------------------------
   REAL-WORLD COMPOSITION
--------------------------------------------------- */

@Preview(showBackground = true, heightDp = 600)
@Composable
fun RealWorldLayoutPreview() {
    Column {
        AppToolbar()

        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp)
            ) {
                items((1..20).toList()) {
                    Text(
                        text = "Item $it",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                    )
                }
            }

            FloatingActionButton(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp),
                onClick = {}
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }
    }
}

/* ---------------------------------------------------
   REUSABLE COMPONENTS
--------------------------------------------------- */

@Composable
fun AppToolbar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("My App", style = MaterialTheme.typography.titleLarge)
        Icon(Icons.Default.Settings, contentDescription = "Settings")
    }
}
