package com.prog7313.sandbox.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.prog7313.sandbox.model.Gem
import com.prog7313.sandbox.viewmodel.GemsViewModel

@Composable
fun DetailsScreen(
    gemsVm: GemsViewModel,
    gemId: Int
) {
    val context = LocalContext.current

    val gems by gemsVm.gems.collectAsState()
    val bookmarkedIds by gemsVm.bookmarkedIds.collectAsState()

    val gem: Gem? = remember(gems, gemId) { gems.firstOrNull { it.id == gemId } }
    val isBookmarked = bookmarkedIds.contains(gemId)

    if (gem == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Gem not found")
        }
        return
    }

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        AsyncImage(
            model = ImageRequest.Builder(context)
                .data("file:///android_asset/image/${gem.image}")
                .crossfade(true)
                .build(),
            contentDescription = gem.name,
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .clip(RoundedCornerShape(18.dp))
        )

        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = gem.name,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "${gem.location.area} • ${gem.province}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            IconButton(onClick = { gemsVm.toggleBookmark(gem.id) }) {
                Icon(
                    imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                    contentDescription = "Bookmark",
                    tint = if (isBookmarked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                )
            }
        }

        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            AssistChip(onClick = {}, label = { Text("~R${gem.budget.total}") })
            AssistChip(onClick = {}, label = { Text(gem.timeNeeded) })
            AssistChip(onClick = {}, label = { Text(gem.bestSeason) })
        }

        Spacer(Modifier.height(14.dp))

        Text(
            text = gem.shortDescription,
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(Modifier.height(16.dp))

        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Budget breakdown",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(10.dp))

                BudgetRow("Transport", gem.budget.transport)
                BudgetRow("Food", gem.budget.food)
                BudgetRow("Entry", gem.budget.entry)
                BudgetRow("Misc", gem.budget.misc)

                Spacer(Modifier.height(10.dp))
                Divider()
                Spacer(Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Total", fontWeight = FontWeight.Bold)
                    Text("R${gem.budget.total}", fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(Modifier.height(18.dp))

        Text(
            text = "Tips",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(8.dp))

        gem.tips.forEach { tip ->
            Text(text = "• $tip", style = MaterialTheme.typography.bodyMedium)
        }

        Spacer(Modifier.height(22.dp))

        Button(
            onClick = {
                val uri = Uri.parse("geo:0,0?q=${Uri.encode(gem.location.mapsQuery)}")
                val intent = Intent(Intent.ACTION_VIEW, uri).apply {
                    setPackage("com.google.android.apps.maps")
                }
                if (intent.resolveActivity(context.packageManager) != null) {
                    context.startActivity(intent)
                } else {
                    context.startActivity(Intent(Intent.ACTION_VIEW, uri))
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(26.dp)
        ) {
            Text("Open in Google Maps")
        }

        Spacer(Modifier.height(20.dp))
    }
}

@Composable
private fun BudgetRow(label: String, amount: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label)
        Text("R$amount")
    }
}