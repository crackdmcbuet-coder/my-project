package com.alquranicruqyahhealing.poralekha.feature.progress

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySource
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import com.alquranicruqyahhealing.poralekha.core.util.Days

// The dashboard's charts, drawn with Compose Canvas. Each one carries a spoken description.

internal val StudySource.label: String
    get() = when (this) {
        StudySource.READING -> "পড়া"
        StudySource.PRACTICE -> "অনুশীলন"
        StudySource.TIMER -> "টাইমার"
        StudySource.FLASHCARD -> "ফ্ল্যাশকার্ড"
    }

@Composable
@ReadOnlyComposable
internal fun sourceColor(source: StudySource): Color = when (source) {
    StudySource.READING -> MaterialTheme.colorScheme.primary
    StudySource.PRACTICE -> MaterialTheme.colorScheme.tertiary
    StudySource.TIMER -> MaterialTheme.colorScheme.secondary
    StudySource.FLASHCARD -> if (PoralekhaTheme.brand.isDark) Color(0xFFC4B5FD) else Color(0xFF7C3AED)
}

/** Spoken summary of the bar chart: each day for a week, totals for longer ranges. */
internal fun barChartDescription(bars: List<DayBar>): String {
    if (bars.isEmpty()) return "পড়ার সময়ের চার্ট: কোনো তথ্য নেই"
    val total = bars.sumOf { it.seconds }
    if (bars.size <= 7) {
        val days = bars.joinToString(", ") { "${Bn.weekday(it.day)} ${Bn.duration(it.seconds)}" }
        return "গত ${Bn.num(bars.size)} দিনের পড়ার সময়। $days। মোট ${Bn.duration(total)}।"
    }
    val active = bars.count { it.seconds > 0 }
    val best = bars.maxBy { it.seconds }
    val peak = if (best.seconds > 0) " সবচেয়ে বেশি ${Bn.dateShort(best.day)} তারিখে, ${Bn.duration(best.seconds)}।" else ""
    return "গত ${Bn.num(bars.size)} দিনের পড়ার সময়। মোট ${Bn.duration(total)}, ${Bn.num(active)} দিন পড়েছ।$peak"
}

/**
 * Study time per day as bars with a dashed line at the daily goal. Tapping a bar selects it
 * ([onSelect] gets its index), tapping it again clears the selection.
 */
@Composable
internal fun StudyBarChart(
    bars: List<DayBar>,
    goalSeconds: Long,
    selected: Int?,
    onSelect: (Int?) -> Unit,
    modifier: Modifier = Modifier,
) {
    val reached = PoralekhaTheme.brand.success
    val normal = MaterialTheme.colorScheme.primary.copy(alpha = 0.55f)
    val picked = MaterialTheme.colorScheme.secondary
    val empty = MaterialTheme.colorScheme.outlineVariant
    val goalColor = MaterialTheme.colorScheme.tertiary
    val description = barChartDescription(bars)
    Canvas(
        modifier = modifier
            .semantics { contentDescription = description }
            .pointerInput(bars.size, selected) {
                detectTapGestures { offset ->
                    if (bars.isNotEmpty() && size.width > 0) {
                        val index = (offset.x / (size.width.toFloat() / bars.size)).toInt().coerceIn(0, bars.lastIndex)
                        onSelect(if (index == selected) null else index)
                    }
                }
            },
    ) {
        if (bars.isEmpty() || size.width <= 0f || size.height <= 0f) return@Canvas
        val top = 8.dp.toPx()
        val chartHeight = size.height - top
        val max = maxOf(bars.maxOf { it.seconds }, goalSeconds, 60L).toFloat()
        val slot = size.width / bars.size
        val barWidth = slot * if (bars.size > 10) 0.7f else 0.56f
        val radius = CornerRadius(minOf(barWidth / 2, 6.dp.toPx()))
        val stub = 3.dp.toPx()

        bars.forEachIndexed { i, bar ->
            val height = if (bar.seconds <= 0) stub else maxOf(chartHeight * bar.seconds / max, stub)
            val color = when {
                i == selected -> picked
                bar.seconds <= 0 -> empty
                goalSeconds > 0 && bar.seconds >= goalSeconds -> reached
                else -> normal
            }
            drawRoundRect(
                color = color,
                topLeft = Offset(slot * i + (slot - barWidth) / 2, size.height - height),
                size = Size(barWidth, height),
                cornerRadius = radius,
            )
        }
        if (goalSeconds > 0) {
            val y = size.height - chartHeight * goalSeconds / max
            drawLine(
                color = goalColor,
                start = Offset(0f, y),
                end = Offset(size.width, y),
                strokeWidth = 1.5.dp.toPx(),
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(6.dp.toPx(), 5.dp.toPx())),
            )
        }
    }
}

/** Spoken summary of a month of the calendar. */
internal fun heatMapDescription(grid: MonthGrid, seconds: Map<Long, Long>): String {
    val days = seconds.count { it.key in grid.firstDay..grid.lastDay && it.value > 0 }
    val total = seconds.filterKeys { it in grid.firstDay..grid.lastDay }.values.sum()
    val month = "${Bn.MONTHS[grid.month - 1]} ${Bn.num(grid.year)}"
    return if (days == 0) "$month মাসের ক্যালেন্ডার: এই মাসে এখনো পড়া হয়নি"
    else "$month মাসের ক্যালেন্ডার: ${Bn.num(days)} দিন পড়েছ, মোট ${Bn.duration(total)}"
}

/**
 * A month as a calendar whose cells get darker the more was studied that day. Today has an
 * outline; days still to come are left blank. Tapping a day selects it.
 */
@Composable
internal fun StudyHeatMap(
    grid: MonthGrid,
    seconds: Map<Long, Long>,
    goalMinutes: Int,
    today: Long,
    selectedDay: Long?,
    onSelectDay: (Long?) -> Unit,
    modifier: Modifier = Modifier,
) {
    val levels = heatColors()
    val onLow = MaterialTheme.colorScheme.onSurface
    val onHigh = MaterialTheme.colorScheme.onPrimary
    val future = MaterialTheme.colorScheme.outline
    val outline = MaterialTheme.colorScheme.tertiary
    val textStyle = MaterialTheme.typography.labelMedium
    val measurer = rememberTextMeasurer()
    val description = heatMapDescription(grid, seconds)
    val rows = grid.weeks.size.coerceAtLeast(1)
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(7f / rows)
            .semantics { contentDescription = description }
            .pointerInput(grid, selectedDay) {
                detectTapGestures { offset ->
                    if (size.width > 0 && size.height > 0) {
                        val column = (offset.x / (size.width / 7f)).toInt().coerceIn(0, 6)
                        val row = (offset.y / (size.height.toFloat() / rows)).toInt().coerceIn(0, rows - 1)
                        val day = grid.weeks.getOrNull(row)?.getOrNull(column)
                        onSelectDay(if (day == null || day == selectedDay || day > today) null else day)
                    }
                }
            },
    ) {
        val cellW = size.width / 7f
        val cellH = size.height / rows
        val gap = 3.dp.toPx()
        val radius = CornerRadius(8.dp.toPx())
        grid.weeks.forEachIndexed { row, week ->
            week.forEachIndexed { column, day ->
                if (day == null) return@forEachIndexed
                val topLeft = Offset(column * cellW + gap, row * cellH + gap)
                val cell = Size(cellW - gap * 2, cellH - gap * 2)
                if (cell.width <= 0f || cell.height <= 0f) return@forEachIndexed
                val level = if (day > today) -1 else ProgressMath.heatLevel(seconds[day] ?: 0L, goalMinutes)
                if (level >= 0) drawRoundRect(levels[level], topLeft, cell, radius)
                if (day == today || day == selectedDay) {
                    drawRoundRect(
                        color = outline,
                        topLeft = topLeft,
                        size = cell,
                        cornerRadius = radius,
                        style = Stroke(width = (if (day == selectedDay) 3 else 2).dp.toPx()),
                    )
                }
                val number = measurer.measure(Bn.num(Days.ymd(day).day), textStyle)
                drawText(
                    textLayoutResult = number,
                    color = when {
                        level < 0 -> future
                        level >= 3 -> onHigh
                        else -> onLow
                    },
                    topLeft = Offset(
                        topLeft.x + (cell.width - number.size.width) / 2,
                        topLeft.y + (cell.height - number.size.height) / 2,
                    ),
                )
            }
        }
    }
}

/** Cell colours for heat levels 0..4. */
@Composable
@ReadOnlyComposable
internal fun heatColors(): List<Color> {
    val primary = MaterialTheme.colorScheme.primary
    return listOf(
        MaterialTheme.colorScheme.surfaceVariant,
        primary.copy(alpha = 0.22f),
        primary.copy(alpha = 0.42f),
        primary.copy(alpha = 0.75f),
        primary,
    )
}

/** One horizontal bar split by where the study time came from. */
@Composable
internal fun SourceSplitBar(shares: List<SourceShare>, modifier: Modifier = Modifier) {
    val colors = shares.map { sourceColor(it.source) }
    val track = MaterialTheme.colorScheme.surfaceVariant
    val description = "সময়ের ভাগ: " + shares.joinToString(", ") { "${it.source.label} ${Bn.percent(it.percent)}" }
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(16.dp)
            .clip(RoundedCornerShape(50))
            .semantics { contentDescription = description },
    ) {
        drawRect(track)
        val total = shares.sumOf { it.seconds }
        if (total <= 0L) return@Canvas
        var x = 0f
        shares.forEachIndexed { i, share ->
            val width = size.width * share.seconds / total
            if (width > 0f) drawRect(colors[i], topLeft = Offset(x, 0f), size = Size(width, size.height))
            x += width
        }
    }
}

/** Today's goal as a ring with the percentage in the middle; drawn in the current content colour. */
@Composable
internal fun GoalRing(percent: Int, modifier: Modifier = Modifier, stroke: Dp = 8.dp) {
    val color = LocalContentColor.current
    Box(
        modifier = modifier.clearAndSetSemantics { contentDescription = "আজকের লক্ষ্যের ${Bn.percent(percent)} হয়েছে" },
        contentAlignment = Alignment.Center,
    ) {
        Canvas(Modifier.matchParentSize()) {
            val width = stroke.toPx()
            val inset = width / 2
            val arcSize = Size(size.width - width, size.height - width)
            if (arcSize.width <= 0f || arcSize.height <= 0f) return@Canvas
            drawArc(
                color = color.copy(alpha = 0.28f),
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width),
            )
            val sweep = 360f * percent.coerceIn(0, 100) / 100f
            if (sweep > 0f) {
                drawArc(
                    color = color,
                    startAngle = -90f,
                    sweepAngle = sweep,
                    useCenter = false,
                    topLeft = Offset(inset, inset),
                    size = arcSize,
                    style = Stroke(width, cap = StrokeCap.Round),
                )
            }
        }
        Text(
            text = Bn.percent(percent.coerceAtLeast(0)),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
        )
    }
}

/** Recent exam scores (0–100%) as a small line with a dashed guide at 50%. */
@Composable
internal fun ScoreSparkline(percents: List<Double>, modifier: Modifier = Modifier) {
    val line = MaterialTheme.colorScheme.primary
    val guide = MaterialTheme.colorScheme.outlineVariant
    val description = if (percents.isEmpty()) {
        "পরীক্ষার নম্বরের ধারা: এখনো কোনো ফলাফল নেই"
    } else {
        "শেষ ${Bn.num(percents.size)}টি পরীক্ষার নম্বর, পুরোনো থেকে নতুন: " +
            percents.joinToString(", ") { Bn.percent(ProgressMath.round(it)) }
    }
    Canvas(modifier = modifier.semantics { contentDescription = description }) {
        val pad = 6.dp.toPx()
        val w = size.width - pad * 2
        val h = size.height - pad * 2
        if (w <= 0f || h <= 0f) return@Canvas
        fun y(percent: Double) = pad + h * (1f - (percent.coerceIn(0.0, 100.0) / 100.0).toFloat())
        fun x(index: Int) = if (percents.size <= 1) pad + w / 2 else pad + w * index / (percents.size - 1)
        drawLine(
            color = guide,
            start = Offset(pad, y(50.0)),
            end = Offset(pad + w, y(50.0)),
            strokeWidth = 1.dp.toPx(),
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(4.dp.toPx(), 4.dp.toPx())),
        )
        if (percents.size > 1) {
            val path = Path()
            percents.forEachIndexed { i, value -> if (i == 0) path.moveTo(x(i), y(value)) else path.lineTo(x(i), y(value)) }
            drawPath(path, line, style = Stroke(width = 2.5.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round))
        }
        percents.forEachIndexed { i, value ->
            drawCircle(line, (if (i == percents.lastIndex) 5 else 3).dp.toPx(), Offset(x(i), y(value)))
        }
    }
}
