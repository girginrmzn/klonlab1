package com.example.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddToHomeScreen
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Widgets
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.ui.theme.AppThemeId
import com.example.ui.theme.CobaltBlueContainer
import com.example.ui.theme.CobaltBluePrimary
import com.example.ui.theme.IceBlueBorder
import com.example.ui.theme.InkNavyTextPrimary
import com.example.ui.theme.LabFrostSurface
import com.example.ui.theme.LabMonoStyle
import com.example.ui.theme.OnCobaltBlue
import com.example.ui.theme.PureWhiteCard
import com.example.ui.theme.SkyAzureContainer
import com.example.ui.theme.SkyAzureTertiary
import com.example.ui.theme.SlateBlueTextSecondary
import com.example.ui.theme.paletteForTheme
import com.example.widget.KlonLabWidgetProvider

@Composable
fun ThemeAndWidgetDialog(
    selectedThemeId: String,
    widgetPinNotice: String?,
    onSelectTheme: (AppThemeId) -> Unit,
    onWidgetPinNotice: (String) -> Unit,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val activeTheme = AppThemeId.fromId(selectedThemeId)

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            color = PureWhiteCard,
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 24.dp)
                .heightIn(max = 680.dp)
                .border(1.dp, IceBlueBorder, RoundedCornerShape(24.dp))
                .testTag("theme_widget_dialog")
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Palette,
                            contentDescription = null,
                            tint = CobaltBluePrimary
                        )
                        Column {
                            Text(
                                text = "GÖRÜNÜM & ANA EKRAN",
                                style = LabMonoStyle,
                                color = CobaltBluePrimary
                            )
                            Text(
                                text = "Tema Seçimi ve 4x3 Widget",
                                style = MaterialTheme.typography.titleLarge,
                                color = InkNavyTextPrimary
                            )
                        }
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Kapat",
                            tint = SlateBlueTextSecondary
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "TEMA KOLEKSİYONU",
                        style = LabMonoStyle,
                        color = SkyAzureTertiary
                    )

                    AppThemeId.entries.forEach { theme ->
                        val palette = paletteForTheme(theme)
                        val isSelected = theme == activeTheme
                        val borderColor by animateColorAsState(
                            targetValue = if (isSelected) CobaltBluePrimary else IceBlueBorder,
                            animationSpec = tween(220),
                            label = "theme_border_${theme.name}"
                        )
                        val bgColor by animateColorAsState(
                            targetValue = if (isSelected) CobaltBlueContainer.copy(alpha = 0.45f) else LabFrostSurface,
                            animationSpec = tween(220),
                            label = "theme_bg_${theme.name}"
                        )

                        Surface(
                            color = bgColor,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(16.dp))
                                .border(if (isSelected) 1.75.dp else 1.dp, borderColor, RoundedCornerShape(16.dp))
                                .clickable { onSelectTheme(theme) }
                                .testTag("theme_option_${theme.name}")
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // 3-color live swatch preview
                                Row(horizontalArrangement = Arrangement.spacedBy((-6).dp)) {
                                    SwatchDot(color = palette.background, border = palette.border)
                                    SwatchDot(color = palette.primary, border = Color.White.copy(alpha = 0.7f))
                                    SwatchDot(color = palette.secondary, border = Color.White.copy(alpha = 0.7f))
                                }

                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = theme.displayName,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = InkNavyTextPrimary,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Surface(
                                            color = palette.primaryContainer,
                                            shape = RoundedCornerShape(50)
                                        ) {
                                            Text(
                                                text = if (theme.isDark) "KOYU" else "AÇIK",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = palette.primary,
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp)
                                            )
                                        }
                                    }
                                    Text(
                                        text = theme.subtitle,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = SlateBlueTextSecondary
                                    )
                                }

                                if (isSelected) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = "Seçili tema",
                                        tint = CobaltBluePrimary
                                    )
                                }
                            }
                        }
                    }

                    // 4x3 Widget Pin Section
                    Surface(
                        color = SkyAzureContainer.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, SkyAzureTertiary.copy(alpha = 0.45f), RoundedCornerShape(18.dp))
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(CobaltBluePrimary),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Widgets,
                                        contentDescription = null,
                                        tint = OnCobaltBlue,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Standart 4x3 Ana Ekran Widget'ı",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = InkNavyTextPrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "Puanını, günlük serini, rozet sayını ve klon rekorunu seçtiğin temayla ana ekranda takip et.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = SlateBlueTextSecondary
                                    )
                                }
                            }

                            Button(
                                onClick = {
                                    val msg = KlonLabWidgetProvider.requestPinWidget(context)
                                    onWidgetPinNotice(msg)
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("pin_widget_button"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = CobaltBluePrimary,
                                    contentColor = OnCobaltBlue
                                )
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AddToHomeScreen,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Ana Ekrana 4x3 Widget Ekle",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            if (!widgetPinNotice.isNullOrBlank()) {
                                Surface(
                                    color = PureWhiteCard,
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .border(1.dp, IceBlueBorder, RoundedCornerShape(10.dp))
                                ) {
                                    Text(
                                        text = widgetPinNotice,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = InkNavyTextPrimary,
                                        modifier = Modifier.padding(10.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onDismiss) {
                        Text(
                            text = "Tamam",
                            color = CobaltBluePrimary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SwatchDot(
    color: Color,
    border: Color
) {
    Box(
        modifier = Modifier
            .size(22.dp)
            .clip(CircleShape)
            .background(color)
            .border(1.5.dp, border, CircleShape)
    )
}
