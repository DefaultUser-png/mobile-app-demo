package com.example.doordashtwo.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.doordashtwo.common.formatDec
import com.example.doordashtwo.data.Options
import com.example.doordashtwo.data.OptionsBonus
import java.lang.Math.ceilDiv

@Preview(showBackground = true)
@Composable
fun CheckColumn(
    opts: Options = OptionsBonus(),
    currency: String = "Eur",
    selected: SnapshotStateList<Int> = mutableStateListOf(),
    onItemClick: () -> Unit = {}
) {
    Surface(modifier = Modifier.padding(top = 8.dp)) {
        Box(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.surfaceDim, RoundedCornerShape(8.dp))
        ) {
            Column(
                modifier = Modifier
                    .padding(horizontal = 16.dp, vertical = 16.dp)
                    .selectableGroup()
            ) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Text(
                        text = opts.desc,
                        style = MaterialTheme.typography.titleMedium
                    )
                    if (opts.required)
                        if (selected.isEmpty())
                            TagItem(
                                modifier = Modifier.align(Alignment.CenterEnd),
                                text = "Required",
                                colorBg = MaterialTheme.colorScheme.error,
                                colorText = MaterialTheme.colorScheme.onError,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        else
                            TagItem(
                                modifier = Modifier.align(Alignment.CenterEnd),
                                text = "Required",
                                colorBg = MaterialTheme.colorScheme.primary,
                                colorText = MaterialTheme.colorScheme.onPrimary,
                                style = MaterialTheme.typography.bodyMedium
                            )
                }

                /*
                    00:10 // 22:12:2026

                    I don't care if this could be made better,
                    I'm leaving it at this
                */
                opts.itmsName.indices.forEach { i ->
                    val onClick: () -> Unit
                    if(opts.multiple) {
                        onClick = {
                            if(i !in selected) selected.add(i)
                            else selected.remove(i)
                            onItemClick()
                        }
                    } else {
                        onClick = {
                            selected.clear()
                            selected.add(i)
                            onItemClick()
                        }
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(
                                onClick = onClick
                            ),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            if(opts.multiple) {
                                Checkbox(
                                    modifier = Modifier.padding(start=8.dp, top=16.dp, end=16.dp, bottom=16.dp),
                                    checked = i in selected,
                                    onCheckedChange = null
                                )
                            } else {
                                RadioButton(
                                    modifier = Modifier.padding(start=8.dp, top=16.dp, end=12.dp, bottom=16.dp),
                                    selected = i in selected,
                                    onClick = null
                                )
                            }

                            Text(
                                text = opts.itmsName[i],
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }


                        if(opts.discount > 0) {
                            Column(modifier = Modifier.align(Alignment.CenterEnd)) {
                                val multiBy: Int = 100-opts.discount
                                Text(
                                    modifier = Modifier.padding(end=4.dp),
                                    text = formatDec(ceilDiv(opts.itmsPrice[i] * multiBy, 100)) + " " + currency,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.error
                                )
                                Text(
                                    text = formatDec(opts.itmsPrice[i]) + " $currency",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        textDecoration = TextDecoration.LineThrough
                                    ),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        } else {
                            Text(
                                modifier = Modifier.align(Alignment.CenterEnd),
                                text = formatDec(opts.itmsPrice[i]) + " $currency",
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    }

                    if (i < opts.itmsName.size-1)
                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 2.dp),
                            thickness = 2.dp
                        )
                }
            }
        }
    }
}