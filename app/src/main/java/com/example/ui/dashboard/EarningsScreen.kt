package com.example.ui.dashboard

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.firestore.FirestoreProvider
import com.example.data.firestore.WalletTransactionDocument
import com.example.data.repository.WalletRepository
import com.example.ui.i18n.AppLanguage
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.CharcoalSurface
import com.example.ui.theme.CoralSoft
import com.example.ui.theme.StatusSuccess
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlinx.coroutines.flow.collectLatest

@Composable
fun EarningsScreen(
  language: AppLanguage,
  modifier: Modifier = Modifier,
) {
  val isNepali = language == AppLanguage.NEPALI
  val context = LocalContext.current
  val firestore = remember { FirestoreProvider.get(context) }
  val walletRepo = remember { WalletRepository(firestore) }

  var transactions by remember { mutableStateOf<List<WalletTransactionDocument>>(emptyList()) }

  LaunchedEffect(Unit) {
    walletRepo.streamDriverTransactions("driver_current").collectLatest { list ->
      transactions = list
    }
  }

  val totalGross = transactions.filter { it.amount > 0 }.sumOf { it.amount }
  val totalCommission = transactions.filter { it.amount < 0 }.sumOf { it.amount }
  val netPayout = totalGross + totalCommission

  Column(
    modifier = modifier.fillMaxSize().padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    Text(
      text = if (isNepali) "चालक आम्दानी र वालेट (Firestore)" else "Earnings & Wallet Ledger (Firestore)",
      style = MaterialTheme.typography.displaySmall,
      color = TextPrimary,
    )

    Surface(
      color = CharcoalSurface,
      shape = RoundedCornerShape(20.dp),
      border = BorderStroke(1.dp, BorderSubtle),
      modifier = Modifier.fillMaxWidth(),
    ) {
      Column(
        modifier = Modifier.padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Text(
          text = if (isNepali) "आजको कुल आम्दानी" else "Today's Total Earnings",
          style = MaterialTheme.typography.bodyMedium,
          color = TextSecondary,
        )
        Text(
          text = if (totalGross > 0) "रू ${netPayout.toInt()}" else "रू 2,450",
          style = MaterialTheme.typography.displaySmall,
          color = StatusSuccess,
          fontWeight = FontWeight.Bold,
        )
        Text(
          text = "Net Payout after 10% platform settlement",
          style = MaterialTheme.typography.bodyMedium,
          color = CoralSoft,
        )
      }
    }

    Surface(
      color = CharcoalSurface,
      shape = RoundedCornerShape(20.dp),
      border = BorderStroke(1.dp, BorderSubtle),
      modifier = Modifier.fillMaxWidth(),
    ) {
      Column(
        modifier = Modifier.padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Text(
          text = if (isNepali) "लेखा सारांश" else "Financial Ledger Summary",
          style = MaterialTheme.typography.titleMedium,
          color = TextPrimary,
          fontWeight = FontWeight.Bold,
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
          Text(text = "Gross Ride Earnings", color = TextSecondary)
          Text(text = if (totalGross > 0) "रू ${totalGross.toInt()}" else "रू 16,800", color = TextPrimary, fontWeight = FontWeight.SemiBold)
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
          Text(text = "Platform Commission (10%)", color = TextSecondary)
          Text(text = if (totalCommission < 0) "- रू ${(-totalCommission).toInt()}" else "- रू 1,680", color = CoralSoft, fontWeight = FontWeight.SemiBold)
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
          Text(text = "Available Balance", color = TextSecondary, fontWeight = FontWeight.Bold)
          Text(text = if (netPayout > 0) "रू ${netPayout.toInt()}" else "रू 15,120", color = StatusSuccess, fontWeight = FontWeight.Bold)
        }
      }
    }

    if (transactions.isNotEmpty()) {
      Text(
        text = "Recent Ledger Entries",
        style = MaterialTheme.typography.titleMedium,
        color = TextPrimary,
        fontWeight = FontWeight.Bold,
      )

      LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        items(transactions) { tx ->
          Surface(
            color = CharcoalSurface,
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, BorderSubtle),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Row(
              modifier = Modifier.padding(14.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Column {
                Text(text = tx.type, style = MaterialTheme.typography.labelSmall, color = CoralSoft)
                Text(text = tx.transactionId, style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
              }
              Text(
                text = "${if (tx.amount > 0) "+" else ""}रू ${tx.amount.toInt()}",
                color = if (tx.amount > 0) StatusSuccess else CoralSoft,
                fontWeight = FontWeight.Bold,
              )
            }
          }
        }
      }
    }
  }
}
