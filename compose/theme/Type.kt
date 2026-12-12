package com.example.relief.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.example.relief.R

/** MiSans covers titles, body text, Latin, digits and punctuation. */
val MiSansFamily = FontFamily(
    Font(R.font.misans_regular, FontWeight.Normal),
    Font(R.font.misans_medium, FontWeight.Medium),
    Font(R.font.misans_semibold, FontWeight.SemiBold),
)

private val trimNone = LineHeightStyle(LineHeightStyle.Alignment.Center, LineHeightStyle.Trim.None)

/**
 * 克制的排版层级：标题 medium / semibold，正文保持正常字重。
 * 中文不使用负字距；说明文字至少 12sp，靠字号与留白区分层级。
 */
@Immutable
data class ReliefType(
    val display: TextStyle = TextStyle(fontFamily = MiSansFamily, fontSize = 28.sp, fontWeight = FontWeight.SemiBold, lineHeight = 38.sp, letterSpacing = 0.em),
    val greeting: TextStyle = TextStyle(fontFamily = MiSansFamily, fontSize = 24.sp, fontWeight = FontWeight.Medium, lineHeight = 34.sp, letterSpacing = 0.01.em),
    val pageTitle: TextStyle = TextStyle(fontFamily = MiSansFamily, fontSize = 20.sp, fontWeight = FontWeight.SemiBold, lineHeight = 28.sp, letterSpacing = 0.01.em),
    val title: TextStyle = TextStyle(fontFamily = MiSansFamily, fontSize = 17.sp, fontWeight = FontWeight.Medium, lineHeight = 25.sp, letterSpacing = 0.01.em),
    val h3: TextStyle = TextStyle(fontFamily = MiSansFamily, fontSize = 15.sp, fontWeight = FontWeight.Medium, lineHeight = 23.sp, letterSpacing = 0.01.em),
    val body: TextStyle = TextStyle(fontFamily = MiSansFamily, fontSize = 14.sp, fontWeight = FontWeight.Normal, lineHeight = 23.sp, letterSpacing = 0.01.em),
    val bodyMedium: TextStyle = TextStyle(fontFamily = MiSansFamily, fontSize = 15.sp, fontWeight = FontWeight.Medium, lineHeight = 23.sp, letterSpacing = 0.01.em),
    val caption: TextStyle = TextStyle(fontFamily = MiSansFamily, fontSize = 12.sp, fontWeight = FontWeight.Normal, lineHeight = 18.sp, letterSpacing = 0.01.em),
    val label: TextStyle = TextStyle(fontFamily = MiSansFamily, fontSize = 13.sp, fontWeight = FontWeight.Medium, lineHeight = 20.sp, letterSpacing = 0.01.em),
    val badge: TextStyle = TextStyle(fontFamily = MiSansFamily, fontSize = 12.sp, fontWeight = FontWeight.Medium, lineHeight = 16.sp, letterSpacing = 0.01.em),
    val button: TextStyle = TextStyle(fontFamily = MiSansFamily, fontSize = 15.sp, fontWeight = FontWeight.Medium, lineHeight = 22.sp, letterSpacing = 0.01.em),
    val buttonSmall: TextStyle = TextStyle(fontFamily = MiSansFamily, fontSize = 14.sp, fontWeight = FontWeight.Medium, lineHeight = 20.sp, letterSpacing = 0.01.em),
    val tab: TextStyle = TextStyle(fontFamily = MiSansFamily, fontSize = 12.sp, fontWeight = FontWeight.Medium, lineHeight = 16.sp, letterSpacing = 0.01.em),
)

/** 数字：MiSans + 等宽数字 + 负字距。 */
fun num(size: TextUnit, weight: FontWeight = FontWeight.Medium, tracking: Float = -0.02f): TextStyle = TextStyle(
    fontFamily = MiSansFamily,
    fontSize = size,
    fontWeight = weight,
    letterSpacing = tracking.em,
    fontFeatureSettings = "tnum",
    lineHeight = size * 1.15f,
    lineHeightStyle = trimNone,
)

object NumStyles {
    val xxl = num(52.sp)
    val xl = num(44.sp)
    val lg = num(34.sp)
    val md = num(28.sp)
    val sm = num(22.sp)
    val xs = num(19.sp, FontWeight.Medium)
    val tiny = num(14.sp, FontWeight.Medium, 0f)
    val caption = num(12.sp, FontWeight.Medium, 0f)
}
