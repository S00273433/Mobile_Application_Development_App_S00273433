package com.example.mobile_application_development_app_s00273433.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

//the ui panes are built to fit any screen size here, and not to a specific size or ratio
@Composable
fun AdaptPanes(
    modifier: Modifier = Modifier,
    centered: Boolean = true,
    first: @Composable ColumnScope.() -> Unit,
    second: @Composable ColumnScope.() -> Unit,
) {
    BoxWithConstraints(modifier.fillMaxSize()) {
        val landscape = maxWidth > maxHeight
        if (landscape) {
            Row(
                Modifier.fillMaxSize().padding(horizontal = 24.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(24.dp),
            ) {
                Pane(Modifier.weight(1f).fillMaxHeight(), centered, first)
                Pane(Modifier.weight(1f).fillMaxHeight(), centered, second)
            }
        } else {
            Pane(Modifier.fillMaxSize().padding(horizontal = 24.dp, vertical = 12.dp), centered) {
                first()
                second()
            }
        }
    }
}

//column thats centered when it fits(landscape) and scrolls when it does not fit (portrait)
@Composable
private fun Pane(modifier: Modifier, centered: Boolean, content: @Composable ColumnScope.() -> Unit) {
    Box(modifier, contentAlignment = if (centered) Alignment.Center else Alignment.TopCenter) {
        Column(
            Modifier
                .widthIn(max = 560.dp)          // stop text lines getting too long on tablets
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            content = content,
        )
    }
}
