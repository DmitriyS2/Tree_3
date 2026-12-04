package com.sdv.main_feature.presentation.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sdv.common.util.orZero
import com.sdv.main_feature.R
import com.sdv.main_feature.presentation.MainContract.Action
import com.sdv.main_feature.presentation.MainContract.State

@Composable
internal fun ParentCard(
    state: State,
    onAction: (Action) -> Unit,
) {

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
}