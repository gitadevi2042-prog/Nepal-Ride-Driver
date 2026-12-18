package com.example.ui.auth

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.i18n.AppLanguage
import com.example.ui.i18n.RideNepalStrings
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.CharcoalSurface
import com.example.ui.theme.CoralPrimary
import com.example.ui.theme.CoralSoft
import com.example.ui.theme.DarkRedBorder
import com.example.ui.theme.DarkRedContainer
import com.example.ui.theme.ObsidianBackground
import com.example.ui.theme.StatusError
import com.example.ui.theme.StatusWarning
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

private enum class LoginMethod { PHONE_OTP, EMAIL_PASSWORD }

@Composable
fun DriverLoginScreen(
  language: AppLanguage,
  onBack: () -> Unit,
  onOpenOnboarding: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val copy = RideNepalStrings.login(language)
  var method by remember { mutableStateOf(LoginMethod.PHONE_OTP) }
  var phone by remember { mutableStateOf("") }
  var email by remember { mutableStateOf("") }
  var password by remember { mutableStateOf("") }
  var validationError by remember { mutableStateOf<String?>(null) }
  var statusNotice by remember { mutableStateOf<String?>(null) }

  val textFieldColors =
    OutlinedTextFieldDefaults.colors(
      focusedBorderColor = CoralPrimary,
      unfocusedBorderColor = BorderSubtle,
      focusedContainerColor = CharcoalSurface,
      unfocusedContainerColor = CharcoalSurface,
      focusedTextColor = TextPrimary,
      unfocusedTextColor = TextPrimary,
      focusedLabelColor = CoralSoft,
      unfocusedLabelColor = TextSecondary,
      cursorColor = CoralPrimary,
    )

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
        verticalArrangement = Arrangement.spacedBy(18.dp),
      ) {
        // Back row + emblem
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          IconButton(
            onClick = onBack,
            modifier = Modifier.testTag("login_back_button"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
              contentDescription = "Back",
              tint = TextPrimary,
            )
          }
          Image(
            painter = painterResource(id = R.drawable.ic_nepal_ride_logo),
            contentDescription = stringResource(R.string.cd_brand_logo),
            modifier =
              Modifier
                .size(40.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Fit,
          )
        }

        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
          Text(
            text = copy.title,
            style = MaterialTheme.typography.displaySmall,
            color = TextPrimary,
          )
          Text(
            text = copy.subtitle,
            style = MaterialTheme.typography.bodyLarge,
            color = TextSecondary,
          )
        }

        // Auth method selector (Mobile OTP / Email & Password)
        Surface(
          color = CharcoalSurface,
          shape = RoundedCornerShape(16.dp),
          border = BorderStroke(1.dp, BorderSubtle),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Row(
            modifier = Modifier.padding(4.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            LoginMethodTab(
              label = copy.phoneTab,
              selected = method == LoginMethod.PHONE_OTP,
              onClick = {
                method = LoginMethod.PHONE_OTP
                validationError = null
                statusNotice = null
              },
              modifier = Modifier.weight(1f).testTag("login_tab_phone"),
            )
            LoginMethodTab(
              label = copy.emailTab,
              selected = method == LoginMethod.EMAIL_PASSWORD,
              onClick = {
                method = LoginMethod.EMAIL_PASSWORD
                validationError = null
                statusNotice = null
              },
              modifier = Modifier.weight(1f).testTag("login_tab_email"),
            )
          }
        }

        if (method == LoginMethod.PHONE_OTP) {
          OutlinedTextField(
            value = phone,
            onValueChange = { input ->
              if (input.length <= 10 && input.all { it.isDigit() }) {
                phone = input
                validationError = null
              }
            },
            label = { Text(copy.phoneLabel) },
            placeholder = { Text(copy.phoneHint, color = TextMuted) },
            prefix = { Text("+977 ", color = CoralSoft, fontWeight = FontWeight.SemiBold) },
            leadingIcon = {
              Icon(Icons.Rounded.Phone, contentDescription = null, tint = CoralPrimary)
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            shape = RoundedCornerShape(16.dp),
            colors = textFieldColors,
            modifier = Modifier.fillMaxWidth().testTag("login_phone_input"),
          )
        } else {
          OutlinedTextField(
            value = email,
            onValueChange = {
              email = it
              validationError = null
            },
            label = { Text(copy.emailLabel) },
            placeholder = { Text(copy.emailHint, color = TextMuted) },
            leadingIcon = {
              Icon(Icons.Rounded.Email, contentDescription = null, tint = CoralPrimary)
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            shape = RoundedCornerShape(16.dp),
            colors = textFieldColors,
            modifier = Modifier.fillMaxWidth().testTag("login_email_input"),
          )

          OutlinedTextField(
            value = password,
            onValueChange = {
              password = it
              validationError = null
            },
            label = { Text(copy.passwordLabel) },
            leadingIcon = {
              Icon(Icons.Rounded.Lock, contentDescription = null, tint = CoralPrimary)
            },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            shape = RoundedCornerShape(16.dp),
            colors = textFieldColors,
            modifier = Modifier.fillMaxWidth().testTag("login_password_input"),
          )
        }

        validationError?.let { err ->
          Text(
            text = err,
            style = MaterialTheme.typography.bodyMedium,
            color = StatusError,
          )
        }

        statusNotice?.let { msg ->
          Surface(
            color = SurfaceElevated,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, StatusWarning.copy(alpha = 0.6f)),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Text(
              text = msg,
              style = MaterialTheme.typography.bodyMedium,
              color = TextPrimary,
              modifier = Modifier.padding(14.dp),
            )
          }
        }

        Button(
          onClick = {
            if (method == LoginMethod.PHONE_OTP) {
              val validPhone = phone.length == 10 && (phone.startsWith("98") || phone.startsWith("97"))
              if (!validPhone) {
                validationError = copy.invalidPhoneError
                statusNotice = null
              } else {
                validationError = null
                statusNotice = copy.otpNoticeMessage
              }
            } else {
              val validEmail = email.contains("@") && email.contains(".")
              if (!validEmail) {
                validationError = copy.invalidEmailError
                statusNotice = null
              } else if (password.length < 6) {
                validationError = copy.invalidPasswordError
                statusNotice = null
              } else {
                validationError = null
                statusNotice = copy.backendNoticeBody
              }
            }
          },
          modifier =
            Modifier
              .fillMaxWidth()
              .height(56.dp)
              .testTag("login_submit_button"),
          shape = RoundedCornerShape(16.dp),
          colors =
            ButtonDefaults.buttonColors(
              containerColor = CoralPrimary,
              contentColor = Color(0xFF1A0A09),
            ),
        ) {
          Text(
            text = if (method == LoginMethod.PHONE_OTP) copy.sendOtp else copy.signIn,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
          )
        }

        // Honest Firebase Backend Connection Banner
        Surface(
          color = DarkRedContainer.copy(alpha = 0.55f),
          shape = RoundedCornerShape(16.dp),
          border = BorderStroke(1.dp, DarkRedBorder),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top,
          ) {
            Icon(
              imageVector = Icons.Rounded.Info,
              contentDescription = null,
              tint = CoralSoft,
              modifier = Modifier.size(20.dp),
            )
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
              Text(
                text = copy.backendNoticeTitle,
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary,
                fontWeight = FontWeight.SemiBold,
              )
              Text(
                text = copy.backendNoticeBody,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary,
              )
            }
          }
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.Center,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = copy.newDriverPrompt,
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary,
          )
          TextButton(
            onClick = onOpenOnboarding,
            modifier = Modifier.height(48.dp).testTag("open_onboarding_link"),
          ) {
            Text(
              text = copy.viewOnboarding,
              style = MaterialTheme.typography.labelLarge,
              color = CoralSoft,
            )
          }
        }
      }
    }
  }
}

@Composable
private fun LoginMethodTab(
  label: String,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    onClick = onClick,
    modifier = modifier.height(48.dp),
    shape = RoundedCornerShape(12.dp),
    color = if (selected) SurfaceElevated else Color.Transparent,
    border = if (selected) BorderStroke(1.dp, DarkRedBorder) else null,
  ) {
    Box(contentAlignment = Alignment.Center) {
      Text(
        text = label,
        style = MaterialTheme.typography.labelLarge,
        color = if (selected) CoralSoft else TextSecondary,
        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
      )
    }
  }
}
