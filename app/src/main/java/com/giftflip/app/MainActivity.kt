package com.giftflip.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF090A0F)
private val Panel = Color(0xFF151720)
private val Accent = Color(0xFFB99AFF)
private val Muted = Color(0xFF9295A3)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                background = Night,
                surface = Panel,
                primary = Accent,
                onBackground = Color.White,
                onSurface = Color.White
            )) {
                GiftFlipApp()
            }
        }
    }
}

private enum class AppTab(val title: String, val symbol: String) {
    MARKET("Маркетплейс", "▦"),
    HISTORY("История", "↻"),
    SETTINGS("Настройки", "⚙"),
    PROFILE("Профиль", "♙")
}

private data class GiftListing(
    val name: String,
    val collection: String,
    val price: String,
    val change: String,
    val symbol: String
)

private val demoListings = listOf(
    GiftListing("Plush Pepe", "Telegram Gifts", "245 TON", "+8.4%", "🐸"),
    GiftListing("Astral Shard", "Limited Series", "89 TON", "+3.1%", "💎"),
    GiftListing("Berry Box", "Telegram Gifts", "42 TON", "−1.2%", "🫐"),
    GiftListing("Vintage Cigar", "Collectibles", "31 TON", "+5.7%", "🚬")
)

@Composable
private fun GiftFlipApp() {
    var selectedTab by remember { mutableStateOf(AppTab.MARKET) }

    Surface(modifier = Modifier.fillMaxSize(), color = Night) {
        Column(modifier = Modifier.fillMaxSize()) {
            Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                when (selectedTab) {
                    AppTab.MARKET -> MarketplaceScreen()
                    AppTab.HISTORY -> EmptySection("История трейдов", "Здесь появятся твои покупки и продажи")
                    AppTab.SETTINGS -> EmptySection("Настройки", "Настройки приложения появятся здесь")
                    AppTab.PROFILE -> EmptySection("Профиль", "Твой профиль и рейтинг перекупщика")
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Panel)
                    .navigationBarsPadding()
                    .padding(horizontal = 5.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                AppTab.values().forEach { tab ->
                    val active = selectedTab == tab
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clickable { selectedTab = tab }
                            .padding(vertical = 5.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            tab.symbol,
                            color = if (active) Accent else Muted,
                            fontSize = 21.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            tab.title,
                            color = if (active) Color.White else Muted,
                            fontSize = 10.sp,
                            maxLines = 1
                        )
                        if (active) {
                            Box(
                                Modifier
                                    .padding(top = 1.dp)
                                    .width(18.dp)
                                    .height(2.dp)
                                    .background(Accent, RoundedCornerShape(2.dp))
                            )
                        } else {
                            Spacer(Modifier.height(3.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MarketplaceScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Night)
            .padding(horizontal = 20.dp, vertical = 22.dp)
    ) {
        Text("GIFT FLIP", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
        Text("TON NFT MARKET", color = Muted, fontSize = 10.sp, letterSpacing = 2.sp)
        Spacer(Modifier.height(26.dp))
        Text("MARKET OVERVIEW", color = Muted, fontSize = 11.sp, letterSpacing = 1.5.sp)
        Spacer(Modifier.height(8.dp))
        Text("Find. Flip. Win.", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Text("Discover Telegram collectibles across TON.", color = Muted, fontSize = 13.sp)
        Spacer(Modifier.height(22.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Panel)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(18.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("YOUR PORTFOLIO", color = Muted, fontSize = 10.sp, letterSpacing = 1.sp)
                    Spacer(Modifier.height(6.dp))
                    Text("— TON", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                    Text("Connect wallet to view assets", color = Muted, fontSize = 11.sp)
                }
                Text("◇", color = Accent, fontSize = 36.sp)
            }
        }
        Spacer(Modifier.height(24.dp))
        Text("TRENDING GIFTS", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(demoListings) { listing -> ListingRow(listing) }
        }
    }
}

@Composable
private fun EmptySection(title: String, subtitle: String) {
    Column(
        modifier = Modifier.fillMaxSize().background(Night).padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(title, color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text(subtitle, color = Muted, fontSize = 13.sp)
    }
}

@Composable
private fun ListingRow(listing: GiftListing) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Panel)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(listing.symbol, fontSize = 29.sp)
            Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                Text(listing.name, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                Text(listing.collection, color = Muted, fontSize = 11.sp)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(listing.price, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                Text(listing.change, color = if (listing.change.startsWith("+")) Color(0xFFB99AFF) else Color(0xFFFF8585), fontSize = 11.sp)
            }
        }
    }
}
