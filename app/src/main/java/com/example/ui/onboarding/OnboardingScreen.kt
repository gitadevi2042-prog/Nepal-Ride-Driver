package com.example.ui.onboarding

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AccountBalanceWallet
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.i18n.AppLanguage
import com.example.ui.i18n.RideNepalStrings
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.CharcoalSurface
import com.example.ui.theme.CoralPrimary
import com.example.ui.theme.CoralSoft
import com.example.ui.theme.DarkRedBorder
import com.example.ui.theme.DarkRedContainer
import com.example.ui.theme.ObsidianBackground
import com.example.ui.theme.StatusSuccess
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlinx.coroutines.launch

@Composable
fun OnboardingScreen(
  language: AppLanguage,
  onBack: () -> Unit,
  onFinishToLogin: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val copy = RideNepalStrings.onboarding(language)
  val pagerState = rememberPagerState(pageCount = { copy.slides.size })
  val coroutineScope = rememberCoroutineScope()
  val isLastPage = pagerState.currentPage == copy.slides.lastIndex

  Box(
    modifier =
      modifier
        .fillMaxSize()
        .background(ObsidianBackground)
        .windowInsetsPadding(WindowInsets.safeDrawing)
  ) {
    Column(
      modifier =
        Modifier
          .fillMaxSize()
          .verticalScroll(rememberScrollState())
          .padding(horizontal = 20.dp, vertical = 16.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Column(
        modifier = Modifier.fillMaxWidth().widthIn(max = 560.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
      ) {
        // Top navigation bar
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            IconButton(
              onClick = onBack,
              modifier = Modifier.testTag("onboarding_back_button"),
            ) {
              Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                contentDescription = "Back",
                tint = TextPrimary,
              )
            }
            Text(
              text = copy.headerTitle,
              style = MaterialTheme.typography.titleLarge,
              color = TextPrimary,
            )
          }

          TextButton(
            onClick = onFinishToLogin,
            modifier = Modifier.height(48.dp).testTag("onboarding_skip_button"),
          ) {
            Text(
              text = copy.skip,
              style = MaterialTheme.typography.labelLarge,
              color = CoralSoft,
            )
          }
        }

        // Interactive walkthrough pager
        HorizontalPager(
          state = pagerState,
          modifier = Modifier.fillMaxWidth(),
        ) { pageIndex ->
          val slide = copy.slides[pageIndex]
          val icon =
            when (pageIndex) {
              0 -> Icons.Rounded.Schedule
              1 -> Icons.Rounded.VerifiedUser
              else -> Icons.Rounded.AccountBalanceWallet
            }

          Surface(
            color = CharcoalSurface,
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, BorderSubtle),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier =
                Modifier
                  .fillMaxWidth()
                  .background(
                    Brush.verticalGradient(
                      colors = listOf(DarkRedContainer.copy(alpha = 0.45f), CharcoalSurface)
                    )
                  )
                  .padding(22.dp),
              verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth(),
              ) {
                Surface(
                  color = DarkRedContainer,
                  shape = RoundedCornerShape(10.dp),
                  border = BorderStroke(1.dp, DarkRedBorder),
                ) {
                  Text(
                    text = slide.tag,
                    style = MaterialTheme.typography.labelSmall,
                    color = CoralSoft,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                  )
                }

                Box(
                  modifier =
                    Modifier
                      .size(48.dp)
                      .clip(RoundedCornerShape(14.dp))
                      .background(SurfaceElevated)
                      .border(1.dp, BorderSubtle, RoundedCornerShape(14.dp)),
                  contentAlignment = Alignment.Center,
                ) {
                  Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = CoralPrimary,
                    modifier = Modifier.size(26.dp),
                  )
                }
              }

              Text(
                text = slide.title,
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary,
              )

              Text(
                text = slide.body,
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary,
              )

              Surface(
                color = SurfaceElevated,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, BorderSubtle),
                modifier = Modifier.fillMaxWidth(),
              ) {
                Text(
                  text = slide.highlight,
                  style = MaterialTheme.typography.bodyMedium,
                  color = CoralSoft,
                  fontWeight = FontWeight.SemiBold,
                  modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                )
              }
            }
          }
        }

        // Pager dot indicators
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.Center,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          repeat(copy.slides.size) { index ->
            val selected = pagerState.currentPage == index
            Box(
              modifier =
                Modifier
                  .padding(horizontal = 4.dp)
                  .height(8.dp)
                  .width(if (selected) 26.dp else 8.dp)
                  .clip(CircleShape)
                  .background(if (selected) CoralPrimary else BorderSubtle)
            )
          }
        }

        // Driver Verification Readiness Checklist
        Surface(
          color = CharcoalSurface,
          shape = RoundedCornerShape(20.dp),
          border = BorderStroke(1.dp, BorderSubtle),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Text(
              text = copy.checklistTitle,
              style = MaterialTheme.typography.titleMedium,
              color = TextPrimary,
              fontWeight = FontWeight.Bold,
            )
            copy.checklistItems.forEach { item ->
              Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                Icon(
                  imageVector = Icons.Rounded.CheckCircle,
                  contentDescription = null,
                  tint = StatusSuccess,
                  modifier = Modifier.size(18.dp).padding(top = 2.dp),
                )
                Text(
                  text = item,
                  style = MaterialTheme.typography.bodyMedium,
                  color = TextSecondary,
                )
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Primary CTA: Next slide or Continue to Driver Login
        Button(
          onClick = {
            if (isLastPage) {
              onFinishToLogin()
            } else {
              coroutineScope.launch {
                pagerState.animateScrollToPage(pagerState.currentPage + 1)
              }
            }
          },
          modifier =
            Modifier
              .fillMaxWidth()
              .height(56.dp)
              .testTag("onboarding_next_button"),
          shape = RoundedCornerShape(16.dp),
          colors =
            ButtonDefaults.buttonColors(
              containerColor = CoralPrimary,
              contentColor = Color(0xFF1A0A09),
            ),
        ) {
          Text(
            text = if (isLastPage) copy.continueToLogin else copy.next,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
          )
          Spacer(modifier = Modifier.width(8.dp))
          Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
          )
        }
      }
    }
  }
}
