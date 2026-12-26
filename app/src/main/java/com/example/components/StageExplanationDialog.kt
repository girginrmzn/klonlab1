package com.example.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Casino
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.types.CloningStage
import com.example.ui.theme.CobaltBlueContainer
import com.example.ui.theme.CobaltBluePrimary
import com.example.ui.theme.GeneticAmberContainer
import com.example.ui.theme.GeneticAmberSecondary
import com.example.ui.theme.IceBlueBorder
import com.example.ui.theme.InkNavyTextPrimary
import com.example.ui.theme.LabFrostSurface
import com.example.ui.theme.LabMonoStyle
import com.example.ui.theme.OnCobaltBlue
import com.example.ui.theme.PaleSkyChamber
import com.example.ui.theme.PureWhiteCard
import com.example.ui.theme.SkyAzureTertiary
import com.example.ui.theme.SlateBlueTextSecondary

@Composable
fun StageBoxExplanationDialog(
    stage: CloningStage,
    onStartStage: () -> Unit,
    onDismiss: () -> Unit
) {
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
                .heightIn(max = 660.dp)
                .border(1.dp, IceBlueBorder, RoundedCornerShape(24.dp))
                .testTag("stage_explanation_dialog")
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
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "AŞAMA ${stage.stageNumber} • ${stage.roleTag}",
                            style = LabMonoStyle,
                            color = CobaltBluePrimary
                        )
                        Text(
                            text = stage.title,
                            style = MaterialTheme.typography.titleLarge,
                            color = InkNavyTextPrimary,
                            fontWeight = FontWeight.Bold
                        )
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
                    // Animated schematic visual of this exact box
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(160.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(PaleSkyChamber)
                            .border(1.dp, IceBlueBorder, RoundedCornerShape(16.dp))
                    ) {
                        BiologicalSchematicCanvas(
                            diagramType = stage.diagramType,
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    if (stage.illustrationRes != null) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .background(LabFrostSurface)
                                .border(1.dp, IceBlueBorder, RoundedCornerShape(14.dp))
                                .padding(10.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Image(
                                painter = painterResource(id = stage.illustrationRes),
                                contentDescription = stage.title,
                                modifier = Modifier
                                    .size(54.dp)
                                    .clip(RoundedCornerShape(10.dp)),
                                contentScale = ContentScale.Crop
                            )
                            Text(
                                text = stage.objective,
                                style = MaterialTheme.typography.bodySmall,
                                color = InkNavyTextPrimary,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    } else {
                        Surface(
                            color = LabFrostSurface,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, IceBlueBorder, RoundedCornerShape(14.dp))
                        ) {
                            Text(
                                text = stage.objective,
                                style = MaterialTheme.typography.bodyMedium,
                                color = InkNavyTextPrimary,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }

                    // Decision steps summary inside this box
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "BU KUTUDAKİ KARAR ADIMLARI (${stage.steps.size})",
                            style = LabMonoStyle,
                            color = SkyAzureTertiary
                        )
                        stage.steps.forEachIndexed { idx, step ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(LabFrostSurface)
                                    .padding(horizontal = 10.dp, vertical = 8.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(22.dp)
                                        .clip(CircleShape)
                                        .background(CobaltBlueContainer),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${idx + 1}",
                                        style = LabMonoStyle,
                                        color = CobaltBluePrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Text(
                                    text = step.title,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkNavyTextPrimary,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }

                    // Chance & Biological Impact Note
                    Surface(
                        color = GeneticAmberContainer.copy(alpha = 0.7f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, GeneticAmberSecondary.copy(alpha = 0.4f), RoundedCornerShape(12.dp))
                    ) {
                        Row(
                            modifier = Modifier.padding(10.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Casino,
                                contentDescription = null,
                                tint = GeneticAmberSecondary,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = stage.chanceFactorExplanation,
                                style = MaterialTheme.typography.bodySmall,
                                color = InkNavyTextPrimary
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("Kapat", color = SlateBlueTextSecondary)
                    }
                    Button(
                        onClick = onStartStage,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = CobaltBluePrimary,
                            contentColor = OnCobaltBlue
                        )
                    ) {
                        Text("Aşamaya Gir", fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}
