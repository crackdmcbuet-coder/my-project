package com.alquranicruqyahhealing.poralekha.feature.practice

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme

internal val ScoreFormSaver: Saver<ScoreForm, Any> = listSaver(
    save = { listOf(it.score, it.total, it.correct, it.wrong, it.skipped, it.minutes, it.note) },
    restore = { ScoreForm(it[0], it[1], it[2], it[3], it[4], it[5], it[6]) },
)

/** Green from 80%, the primary colour from 60%, amber from 40%, red below. */
@Composable
@ReadOnlyComposable
internal fun scoreColor(percent: Double): Color = when {
    percent >= 80 -> PoralekhaTheme.brand.success
    percent >= 60 -> MaterialTheme.colorScheme.secondary
    percent >= 40 -> PoralekhaTheme.brand.warning
    else -> MaterialTheme.colorScheme.error
}

/** A score as a small pill: "৭৩%". */
@Composable
internal fun ScorePill(percent: Double, modifier: Modifier = Modifier) {
    val color = scoreColor(percent)
    Surface(color = color.copy(alpha = 0.14f), contentColor = color, shape = RoundedCornerShape(50), modifier = modifier) {
        Text(
            text = ExamMath.percentText(percent),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
        )
    }
}

/** What a screen reader says for a trend line: the last few scores in order. */
internal fun trendDescription(series: List<Double>, label: String = "স্কোরের ধারা"): String {
    if (series.isEmpty()) return "$label: এখনো কোনো ফলাফল নেই"
    val shown = series.takeLast(8).joinToString(", ") { ExamMath.percentText(it) }
    val direction = when (ExamMath.trend(series)) {
        Trend.UP -> ", উন্নতি হচ্ছে"
        Trend.DOWN -> ", কমে যাচ্ছে"
        Trend.FLAT -> ", একই রকম আছে"
        null -> ""
    }
    return "$label, পুরোনো থেকে নতুন: $shown$direction"
}

/**
 * Scores over time as a line on a fixed 0–100% scale (so two charts can be compared), with a
 * dashed guide at 50%. Give it a size through [modifier].
 */
@Composable
internal fun TrendLine(
    series: List<Double>,
    modifier: Modifier = Modifier,
    description: String = trendDescription(series),
) {
    val lineColor = MaterialTheme.colorScheme.primary
    val guideColor = MaterialTheme.colorScheme.outlineVariant
    val lastColor = series.lastOrNull()?.let { scoreColor(it) } ?: lineColor
    Canvas(modifier = modifier.semantics { contentDescription = description }) {
        val pad = 6.dp.toPx()
        val w = size.width - pad * 2
        val h = size.height - pad * 2
        if (w <= 0f || h <= 0f) return@Canvas
        fun y(percent: Double) = pad + h * (1f - (percent.coerceIn(0.0, 100.0) / 100.0).toFloat())
        fun x(index: Int) = if (series.size <= 1) pad + w / 2 else pad + w * index / (series.size - 1)

        drawLine(guideColor, Offset(pad, y(0.0)), Offset(pad + w, y(0.0)), strokeWidth = 1.dp.toPx())
        drawLine(guideColor, Offset(pad, y(100.0)), Offset(pad + w, y(100.0)), strokeWidth = 1.dp.toPx())
        drawLine(
            color = guideColor,
            start = Offset(pad, y(50.0)),
            end = Offset(pad + w, y(50.0)),
            strokeWidth = 1.dp.toPx(),
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(4.dp.toPx(), 4.dp.toPx())),
        )
        if (series.isEmpty()) return@Canvas

        if (series.size > 1) {
            val path = Path()
            series.forEachIndexed { i, value -> if (i == 0) path.moveTo(x(i), y(value)) else path.lineTo(x(i), y(value)) }
            drawPath(path, lineColor, style = Stroke(width = 2.5.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round))
        }
        val dot = if (series.size > 16) 0f else 3.dp.toPx()
        series.forEachIndexed { i, value ->
            val last = i == series.lastIndex
            if (last) drawCircle(lastColor, 5.dp.toPx(), Offset(x(i), y(value))) else if (dot > 0f) drawCircle(lineColor, dot, Offset(x(i), y(value)))
        }
    }
}
