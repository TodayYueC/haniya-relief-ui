package com.example.relief.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.relief.icon.HIcon
import com.example.relief.theme.ReliefPalette
import com.example.relief.theme.ReliefPalettes
import com.example.relief.theme.ReliefTheme

/** The host owns both values. Changing either one keeps the other unchanged. */
@Composable
fun AppearancePicker(
    palette: ReliefPalette,
    dark: Boolean,
    onPaletteChange: (ReliefPalette) -> Unit,
    onDarkChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SegmentedControl(
            options = listOf("浅色", "深色"),
            selectedIndex = if (dark) 1 else 0,
            onSelect = { onDarkChange(it == 1) },
            modifier = Modifier.fillMaxWidth(),
        )
        val shape = RoundedCornerShape(19.dp)
        Row(Modifier.fillMaxWidth().selectableGroup(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            ReliefPalette.entries.forEach { option ->
                val active = option == palette
                val colors = ReliefPalettes.of(option, dark)
                Column(
                    Modifier.weight(1f)
                        .then(if (active) Modifier.insetSurface(shape) else Modifier.glass(shape, GlassLevel.Thin))
                        .clip(shape)
                        .pressable(role = Role.RadioButton) { onPaletteChange(option) }
                        .semantics { selected = active }
                        .padding(vertical = 14.dp, horizontal = 3.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Box(Modifier.size(30.dp).background(colors.brush, CircleShape), contentAlignment = Alignment.Center) {
                        if (active) HIcon("check", size = 20.dp, tint = colors.on)
                    }
                    Text(option.label, style = ReliefTheme.type.label, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }
        }
    }
}
