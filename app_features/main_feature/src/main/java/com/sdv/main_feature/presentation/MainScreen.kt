package com.sdv.main_feature.presentation

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxDefaults
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sdv.common.util.orZero
import com.sdv.main_feature.R
import com.sdv.main_feature.presentation.MainContract.Action
import com.sdv.main_feature.presentation.MainContract.State


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
internal fun MainScreen(
    state: State,
    onAction: (Action) -> Unit,
    padding: PaddingValues,
) {

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        floatingActionButton = {
            FloatingActionButton(
                content = {
                    Icon(
                        Icons.Filled.Add,
                        contentDescription = stringResource(R.string.add)
                    )
                },
                onClick = { onAction.invoke(Action.OnClickAddChild) },
                containerColor = Color.Yellow
            )
        },
        floatingActionButtonPosition = FabPosition.End,
        contentColor = Color.Black,
        containerColor = Color.LightGray
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = padding.calculateTopPadding(), horizontal = 8.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = stringResource(R.string.parent),
                    modifier = Modifier.padding(top = 8.dp)
                )
                Row {
                    IconButton(
                        modifier = Modifier
                            .padding(end = 48.dp)
                            .size(24.dp),
                        onClick = {
                            onAction.invoke(Action.OnClickShareByMessenger)
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Share,
                            contentDescription = stringResource(R.string.logs_by_messenger),
                            tint = Color.Black
                        )
                    }
                    IconButton(
                        modifier = Modifier
                            .size(24.dp),
                        onClick = {
                            onAction.invoke(Action.OnClickShareByEmail)
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Email,
                            contentDescription = stringResource(R.string.logs_by_email),
                            tint = Color.Black
                        )
                    }
                }
            }
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
                    .clickable {
                        onAction.invoke(Action.OnClickGoToParent)
                    },
                colors = CardDefaults.cardColors(
                    containerColor = Color.Yellow,
                    contentColor = Color.Black
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 8.dp)
                ) {
                    IconButton(
                        modifier = Modifier
                            .size(24.dp)
                            .align(Alignment.End),
                        onClick = {
                            onAction.invoke(Action.OnClickDeleteParent(state.currentParent))
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = stringResource(R.string.delete_parent),
                            tint = Color.Red
                        )
                    }

                    Text(
                        fontSize = 14.sp,
                        text = stringResource(R.string.number, state.currentParent?.id.orZero())
                    )
                    Text(
                        fontSize = 14.sp,
                        text = stringResource(R.string.name, state.currentParent?.name.orEmpty())
                    )
                    Text(
                        fontSize = 14.sp,
                        text = stringResource(
                            R.string.count_parent,
                            state.currentParent?.countParent.orZero()
                        )
                    )
                    Text(
                        fontSize = 14.sp,
                        text = stringResource(
                            R.string.count_children,
                            state.currentParent?.countChildren.orZero()
                        )
                    )
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(thickness = 1.dp, color = Color.Black)

            Text(
                text = stringResource(R.string.children),
                modifier = Modifier.padding(top = 16.dp)
            )

            LazyColumn(modifier = Modifier.padding(bottom = 12.dp)) {
                state.currentChildren.forEach { item ->
                    item(key = item.id) {
                        val dismissState = rememberSwipeToDismissBoxState(
                            positionalThreshold = SwipeToDismissBoxDefaults.positionalThreshold
                        )
                        SwipeToDismissBox(
                            state = dismissState,
                            modifier = Modifier
                                .animateItem()
                                .padding(top = 8.dp),
                            enableDismissFromStartToEnd = false, // только влево
                            backgroundContent = {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(top = 8.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(Color.Red)
                                        .padding(horizontal = 20.dp),
                                    contentAlignment = Alignment.CenterEnd
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Delete,
                                        contentDescription = stringResource(R.string.delete_child),
                                        tint = Color.White,
                                        modifier = Modifier.size(28.dp)
                                    )
                                }
                            },
                            onDismiss = { dismissValue ->
                                if (dismissValue == SwipeToDismissBoxValue.EndToStart) {
                                    onAction.invoke(Action.OnClickDeleteChildren(item))
                                }
                            }
                        ) {
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 8.dp)
                                    .clickable {
                                        onAction.invoke(Action.OnClickGoToChildren(item))
                                    },
                                colors = CardDefaults.cardColors(
                                    containerColor = Color.White,
                                    contentColor = Color.Black
                                )
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 8.dp, vertical = 8.dp)
                                ) {
                                    IconButton(
                                        modifier = Modifier
                                            .size(24.dp)
                                            .align(Alignment.End),
                                        onClick = {
                                            onAction.invoke(Action.OnClickDeleteChildren(item))
                                        }
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Close,
                                            contentDescription = stringResource(R.string.delete_child),
                                            tint = Color.Red
                                        )
                                    }
                                    Text(
                                        fontSize = 12.sp,
                                        text = stringResource(R.string.number, item.id)
                                    )
                                    Text(
                                        fontSize = 12.sp,
                                        text = stringResource(R.string.name, item.name)
                                    )
                                    Text(
                                        fontSize = 12.sp,
                                        text = stringResource(
                                            R.string.count_parent,
                                            item.countParent
                                        )
                                    )
                                    Text(
                                        fontSize = 12.sp,
                                        text = stringResource(
                                            R.string.count_children,
                                            item.countChildren
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewScreen() {
    MainScreen(
        state = State(),
        onAction = {},
        padding = PaddingValues(0.dp)
    )
}
