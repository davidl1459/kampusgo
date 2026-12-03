package com.sgu.kampusgo

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun EventList(
    events: List<Event>,
    onEventClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    listState: LazyListState = rememberLazyListState(),
) {
    if (events.isEmpty()) {
        Text("No events", modifier = modifier.padding(24.dp))
    } else {
        LazyColumn(
            state = listState,
            modifier = modifier,
        ) {
            items(
                items = events,
                key = { event -> event.id }
            ) { event ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onEventClick(event.id) }
                        .padding(16.dp)
                ) {
                    Text(text = event.title)
                    Text(text = event.category)
                    Text(text = event.venue)
                    Text(text = event.startsAt)
                }
            }
        }
    }
}