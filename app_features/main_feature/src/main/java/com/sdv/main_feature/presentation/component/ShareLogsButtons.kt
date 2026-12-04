package com.sdv.main_feature.presentation.component

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.sdv.main_feature.R
import com.sdv.main_feature.presentation.MainContract.Action

@Composable
internal fun ShareLogsButtons(onAction: (Action) -> Unit) {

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