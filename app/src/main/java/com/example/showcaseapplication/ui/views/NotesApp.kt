package com.example.showcaseapplication.ui.views

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.showcaseapplication.NotesViewModel
import com.example.showcaseapplication.database.CategoryEntity
import com.example.showcaseapplication.ui.Constants

@Composable
fun NotesApp(viewModel: NotesViewModel) {
    var notesText by remember { mutableStateOf("") }
    var categoryText by remember { mutableStateOf("") }
    var selectedIcon by remember { mutableIntStateOf(Constants.noteIcons[0]) }
    var selectedCategoryId by remember { mutableStateOf<Int?>(null) }

    val categoriesWithNotes by viewModel.categoriesWithNotes.collectAsState()
    val categories by viewModel.categories.collectAsState(initial = emptyList())

    Column(modifier = Modifier.padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextField(
                value = categoryText,
                onValueChange = { categoryText = it },
                label = { Text("Enter category") },
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if (categoryText.isNotBlank()) {
                    viewModel.addCategory(categoryText)
                    categoryText = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Category")
        }

        var expanded by remember { mutableStateOf(false) }
        Box {
            Button(onClick = { expanded = true }) {

                Text(selectedCategoryId?.let { id ->
                    selectedCategoryName(categories, id)?.let { name ->
                        "Selected category: $name"
                    } ?: "Select Category"
                } ?: "Select Category")
            }

            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                categories.forEach { category ->
                    DropdownMenuItem(
                        text = { Text(category.name) },
                        onClick = {
                            selectedCategoryId = category.categoryId
                            expanded = false
                            viewModel.selectCategory(category.categoryId)
                        }
                    )
                }
            }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            TextField(
                value = notesText,
                onValueChange = { notesText = it },
                label = { Text("Enter note") },
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(8.dp))

            IconPicker { selectedIcon = it }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if (notesText.isNotBlank() && selectedCategoryId != null) {
                    viewModel.addNote(notesText, selectedIcon, selectedCategoryId!!)
                    notesText = ""
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = selectedCategoryId != null
        ) {
            Text("Add Note")
        }

        Spacer(modifier = Modifier.height(16.dp))

        categoriesWithNotes?.let {
            Text("Notes from category: ${it.category.name}")
            LazyColumn {
                items(it.notes) { note ->
                    NoteItem(note)
                }
            }
        }

    }
}

private fun selectedCategoryName(
    categories: List<CategoryEntity>,
    id: Int
) = categories.find { it.categoryId == id }?.name