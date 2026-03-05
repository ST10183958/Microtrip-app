package com.prog7313.sandbox.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.prog7313.sandbox.viewmodel.GemsViewModel

@Composable
fun SavedScreen(
    gemsVm: GemsViewModel,
    onOpenDetails: (Int) -> Unit
) {
    val gems by gemsVm.gems.collectAsState()
    val bookmarkedIds by gemsVm.bookmarkedIds.collectAsState()

    val savedGems = remember(gems, bookmarkedIds) {
        gems.filter { bookmarkedIds.contains(it.id) }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Saved",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(Modifier.height(12.dp))

        if (savedGems.isEmpty()) {
            Text(
                text = "No saved gems yet. Tap the bookmark icon on a card to save it.",
                style = MaterialTheme.typography.bodyMedium
            )
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(savedGems, key = { it.id }) { gem ->
                    GemCard(
                        gem = gem,
                        isBookmarked = true,
                        onBookmarkClick = { gemsVm.toggleBookmark(gem.id) },
                        onCardClick = { onOpenDetails(gem.id) }
                    )
                }
            }
        }
    }
}