package com.finflow.expensetracker.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.finflow.expensetracker.R
import com.finflow.expensetracker.domain.model.BudgetSummary
import com.finflow.expensetracker.domain.model.Category
import com.finflow.expensetracker.domain.model.CurrencyCode
import com.finflow.expensetracker.presentation.theme.CategoryStyle
import com.finflow.expensetracker.presentation.util.AmountFormatter

/**
 * Donut breakdown of expenses per category, drawn with Canvas so it stays
 * dependency free and mirrors correctly in right-to-left layouts.
 */
@Composable
fun CategoryBreakdownChart(
    summary: BudgetSummary,
    currency: CurrencyCode,
    modifier: Modifier = Modifier
) {
    val entries = summary.categoryTotalsCents.entries.toList()
    val context = LocalContext.current

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = stringResource(R.string.category_breakdown_title),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(16.dp))

            if (entries.isEmpty()) {
                Text(
                    text = stringResource(R.string.no_spending_yet),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    DonutChart(
                        entries = entries,
                        modifier = Modifier.size(132.dp)
                    )
                    Spacer(modifier = Modifier.width(20.dp))
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        entries.take(4).forEach { (category, amount) ->
                            LegendRow(
                                category = category,
                                text = AmountFormatter.format(context, amount, currency),
                                share = if (summary.totalExpensesCents > 0) {
                                    amount.toFloat() / summary.totalExpensesCents
                                } else {
                                    0f
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LegendRow(category: Category, text: String, share: Float) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(CategoryStyle.color(category))
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = stringResource(CategoryStyle.labelRes(category)),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = stringResource(R.string.percent_format, (share * 100).toInt()),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun DonutChart(
    entries: List<Map.Entry<Category, Long>>,
    modifier: Modifier = Modifier
) {
    val total = entries.sumOf { it.value }.toFloat().coerceAtLeast(1f)
    val trackColor = MaterialTheme.colorScheme.surfaceVariant
    val strokeWidth = 22f

    Canvas(modifier = modifier) {
        val diameter = size.minDimension - strokeWidth
        val topLeft = Offset(
            x = (size.width - diameter) / 2f,
            y = (size.height - diameter) / 2f
        )
        val arcSize = Size(diameter, diameter)
        val bounds = RectFHolder(topLeft, arcSize)

        drawArc(
            color = trackColor,
            startAngle = 0f,
            sweepAngle = 360f,
            useCenter = false,
            topLeft = bounds.topLeft,
            size = bounds.size,
            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
        )

        var startAngle = -90f
        entries.forEach { entry ->
            val sweep = (entry.value / total) * 360f
            val gap = if (entries.size > 1) 3f else 0f
            drawArc(
                color = CategoryStyle.color(entry.key),
                startAngle = startAngle + gap / 2f,
                sweepAngle = (sweep - gap).coerceAtLeast(1f),
                useCenter = false,
                topLeft = bounds.topLeft,
                size = bounds.size,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Butt)
            )
            startAngle += sweep
        }
    }
}

private data class RectFHolder(val topLeft: Offset, val size: Size)
