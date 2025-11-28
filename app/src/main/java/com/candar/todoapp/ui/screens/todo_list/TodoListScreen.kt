package com.candar.todoapp.ui.screens.todo_list

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Autorenew
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.candar.todoapp.domain.model.Todo
import com.candar.todoapp.domain.model.TodoStatus
import com.candar.todoapp.ui.navigation.Screen
import com.candar.todoapp.utils.toReadableDateString

private data class TabItem(val title: String, val icon: ImageVector)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoListScreen(navController: NavController, viewModel: TodoListViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val onEvent = viewModel::onEvent
    var showDialog by rememberSaveable { mutableStateOf(false) }
    var todoId by rememberSaveable { mutableStateOf(0) }
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())

    var selectedTabIndex by remember { mutableIntStateOf(0) }

    val tabItems = listOf(
        TabItem("Todo", Icons.AutoMirrored.Filled.List),
        TabItem("In Progress", Icons.Filled.Autorenew),
        TabItem("Done", Icons.Filled.DoneAll)
    )


    val filteredTodos = remember(selectedTabIndex, state.todos) {
        when (tabItems[selectedTabIndex].title) {
            "Todo" -> state.todos.filter { it.status == TodoStatus.TODO }
            "In Progress" -> state.todos.filter { it.status == TodoStatus.IN_PROGRESS }
            "Done" -> state.todos.filter { it.status == TodoStatus.DONE }
            else -> emptyList()
        }
    }

    val handleAddUpdate: (id: Int?) -> Unit = { id ->
        navController.navigate(
            Screen.AddEditTodo.route + "?todoId=${id}"
        )
    }

    val handleDelete: (id: Int?) -> Unit = { id ->
        if (id != null) {
            todoId = id
            showDialog = true
        }
    }

    if (showDialog) {
        DeleteConfirmationDialog(onConfirm = {
            onEvent(TodoListEvent.DeleteTodo(id = todoId))
            showDialog = false
        }, onDismiss = { showDialog = false })
    }

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = { AppBar(scrollBehavior = scrollBehavior) },
        floatingActionButton = {
            FloatingActionButton(onClick = { handleAddUpdate(null) }) {
                Icon(imageVector = Icons.Default.Add, contentDescription = null)
            }
        },
        bottomBar = {
            TodoBottomAppBar(
                tabItems = tabItems,
                selectedTabIndex = selectedTabIndex,
                onTabSelected = { selectedTabIndex = it })
        }) { padding ->
        if (filteredTodos.isEmpty()) {
            EmptyListIndicator(modifier = Modifier.padding(padding))
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 16.dp)
            ) {
                items(filteredTodos, key = { todo -> todo.id.toString() }) { todo ->
                    TodoItem(
                        todo = todo, onEdit = {
                            handleAddUpdate(todo.id)
                        }, onDelete = handleDelete, onStatusChange = {
                            onEvent(TodoListEvent.UpdateTodo(it))
                        }, modifier = Modifier
                            .fillMaxWidth()
                            .animateItem()
                    )
                }
                item {
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}

@Composable
private fun EmptyListIndicator(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Bu sekmede gösterilecek bir todo bulunmuyor.", textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun TodoBottomAppBar(
    tabItems: List<TabItem>, selectedTabIndex: Int, onTabSelected: (Int) -> Unit
) {
    BottomAppBar {
        tabItems.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedTabIndex == index,
                onClick = { onTabSelected(index) },
                icon = {
                    Icon(
                        imageVector = item.icon, contentDescription = item.title
                    )
                },
                label = { Text(text = item.title) },
            )
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AppBar(scrollBehavior: TopAppBarScrollBehavior) {
    CenterAlignedTopAppBar(title = { Text(text = "Todo List") }, scrollBehavior = scrollBehavior)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoItem(
    todo: Todo,
    onEdit: () -> Unit,
    onDelete: (id: Int?) -> Unit,
    onStatusChange: (todo: Todo) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by rememberSaveable {
        mutableStateOf(false)
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .animateContentSize()
            .clickable(onClick = { expanded = !expanded }),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(text = todo.title, style = MaterialTheme.typography.titleMedium)
            AnimatedVisibility(visible = expanded) {
                Column {
                    if (todo.description != null) {
                        Text(text = todo.description, style = MaterialTheme.typography.bodyMedium)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Son güncelleme: ${todo.updateDate.toReadableDateString()}",
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier
                                .weight(1f)
                                .padding(end = 8.dp)
                        )
                        Row {
                            IconButton(onClick = onEdit) {
                                Icon(
                                    imageVector = Icons.Default.Edit, contentDescription = null
                                )
                            }
                            IconButton(onClick = { onDelete(todo.id) }) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    val statusOptions = listOf("Todo", "In Progress", "Done")
                    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                        statusOptions.forEachIndexed { index, label ->
                            SegmentedButton(
                                shape = SegmentedButtonDefaults.itemShape(
                                    index = index, count = statusOptions.size
                                ), onClick = {
                                    val newStatus = TodoStatus.entries[index]
                                    onStatusChange(todo.copy(status = newStatus))
                                }, selected = todo.status.ordinal == index
                            ) {
                                Text(label)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DeleteConfirmationDialog(
    onConfirm: () -> Unit, onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = "Todo Silinecek") },
        text = { Text(text = "Bu görevi silmek istediğine emin misin?") },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text(text = "Sil", color = MaterialTheme.colorScheme.error)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(text = "İptal")
            }
        })
}
