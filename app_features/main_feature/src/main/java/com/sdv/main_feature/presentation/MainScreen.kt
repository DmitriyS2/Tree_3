package com.sdv.main_feature.presentation

import android.annotation.SuppressLint
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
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
import com.sdv.main_feature.R
import com.sdv.main_feature.domain.model.NodeUI
import com.sdv.main_feature.presentation.MainContract.Action
import com.sdv.main_feature.presentation.MainContract.State
import com.sdv.main_feature.presentation.component.ChildCard
import com.sdv.main_feature.presentation.component.ParentCard
import com.sdv.main_feature.presentation.component.ShareLogsButtons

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
                ShareLogsButtons(onAction)
            }
            ParentCard(state = state, onAction = onAction)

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
                            ChildCard(onAction = onAction, item = item)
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
        state = State(currentChildren = listOf(NodeUI())),
        onAction = {},
        padding = PaddingValues(0.dp)
    )
}
