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
import com.sdv.main_feature.R
import com.sdv.main_feature.domain.model.NodeUI
import com.sdv.main_feature.presentation.MainContract.Action

@Composable
internal fun ChildCard(
    onAction: (Action) -> Unit,
    item: NodeUI,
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