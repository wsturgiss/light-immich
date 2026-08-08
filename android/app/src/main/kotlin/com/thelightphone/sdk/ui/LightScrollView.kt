/*
 * Vendored from Light SDK UI.
 * Copyright (c) 2026 The Light Phone, licensed under the MIT License.
 */
package com.thelightphone.sdk.ui

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.drag
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

private const val SCROLLBAR_WIDTH_UNITS = 2f
private const val SCROLLBAR_INSIDE_VERTICAL_PADDING_UNITS = 1f
private const val MIN_THUMB_FRACTION = 0.1f
private const val MAX_THUMB_FRACTION = 0.85f

enum class LightScrollBarPosition { Outside, Inside }

private data class ScrollBarGeometry(
    val trackWidthPx: Float,
    val trackHeightPx: Float,
    val touchWidthPx: Float,
    val scrollOffsetPx: Float,
    val maxScrollOffsetPx: Float,
) {
    private val contentHeightPx = trackHeightPx + maxScrollOffsetPx
    val thumbHeightPx = trackHeightPx * (trackHeightPx / contentHeightPx).coerceIn(MIN_THUMB_FRACTION, MAX_THUMB_FRACTION)
    val maxThumbOffsetPx = trackHeightPx - thumbHeightPx
    val thumbOffsetPx = (scrollOffsetPx / maxScrollOffsetPx).coerceIn(0f, 1f) * maxThumbOffsetPx
    private val touchLeftPx = (trackWidthPx - touchWidthPx) / 2f
    private val touchRightPx = touchLeftPx + touchWidthPx

    fun containsTouchX(xPx: Float) = xPx in touchLeftPx..touchRightPx
    fun containsThumb(xPx: Float, yPx: Float) = containsTouchX(xPx) && yPx in thumbOffsetPx..(thumbOffsetPx + thumbHeightPx)
    fun scrollOffsetForThumbTop(thumbTopPx: Float) = (thumbTopPx / maxThumbOffsetPx).coerceIn(0f, 1f) * maxScrollOffsetPx
}

@Composable
fun LightScrollView(
    modifier: Modifier = Modifier,
    scrollBarPosition: LightScrollBarPosition = LightScrollBarPosition.Outside,
    scrollState: ScrollState = rememberScrollState(),
    content: @Composable ColumnScope.() -> Unit,
) {
    val scope = rememberCoroutineScope()
    val scrollOffset by remember { derivedStateOf { scrollState.value.toFloat() } }
    Box(modifier = modifier) {
        Column(
            Modifier
                .fillMaxSize()
                .padding(end = if (scrollBarPosition == LightScrollBarPosition.Outside) SCROLLBAR_WIDTH_UNITS.gridUnitsAsDp() else 0.dp)
                .verticalScroll(scrollState),
            content = content,
        )
        if (scrollState.maxValue > 0) {
            LightScrollBar(
                scrollOffset = scrollOffset,
                maxScrollOffset = scrollState.maxValue.toFloat(),
                onScrollTo = { scope.launch { scrollState.scrollTo(it.roundToInt()) } },
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .fillMaxHeight()
                    .padding(vertical = if (scrollBarPosition == LightScrollBarPosition.Inside) SCROLLBAR_INSIDE_VERTICAL_PADDING_UNITS.gridUnitsAsDp() else 0.dp),
            )
        }
    }
}

@Composable
private fun LightScrollBar(
    scrollOffset: Float,
    maxScrollOffset: Float,
    onScrollTo: (Float) -> Unit,
    modifier: Modifier = Modifier,
) {
    val color = LightThemeTokens.colors.content
    val density = LocalDensity.current
    val trackWidth = SCROLLBAR_WIDTH_UNITS.gridUnitsAsDp()
    val thumbWidth = 5.dp
    val touchWidth = thumbWidth * 6
    BoxWithConstraints(modifier.width(trackWidth), contentAlignment = Alignment.TopCenter) {
        val trackHeightPx = with(density) { maxHeight.toPx() }
        if (trackHeightPx <= 0f) return@BoxWithConstraints
        val geometry = ScrollBarGeometry(
            trackWidthPx = with(density) { trackWidth.toPx() },
            trackHeightPx = trackHeightPx,
            touchWidthPx = with(density) { touchWidth.toPx() },
            scrollOffsetPx = scrollOffset,
            maxScrollOffsetPx = maxScrollOffset,
        )
        val thumbOffset = with(density) { geometry.thumbOffsetPx.toDp() }
        val thumbHeight = with(density) { geometry.thumbHeightPx.toDp() }
        val currentOnScrollTo by rememberUpdatedState(onScrollTo)
        val currentGeometry by rememberUpdatedState(geometry)
        Box(
            Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    awaitEachGesture {
                        val down = awaitFirstDown(requireUnconsumed = false)
                        val startGeometry = currentGeometry
                        if (!startGeometry.containsThumb(down.position.x, down.position.y)) return@awaitEachGesture
                        down.consume()
                        val startThumbOffset = startGeometry.thumbOffsetPx
                        var dragAmount = 0f
                        drag(down.id) { change ->
                            change.consume()
                            dragAmount += change.position.y - change.previousPosition.y
                            val current = currentGeometry
                            currentOnScrollTo(current.scrollOffsetForThumbTop((startThumbOffset + dragAmount).coerceIn(0f, current.maxThumbOffsetPx)))
                        }
                    }
                }
                .pointerInput(Unit) {
                    detectTapGestures { offset ->
                        val current = currentGeometry
                        if (current.containsTouchX(offset.x) && !current.containsThumb(offset.x, offset.y)) {
                            currentOnScrollTo(current.scrollOffsetForThumbTop(offset.y - current.thumbHeightPx / 2f))
                        }
                    }
                },
        ) {
            Box(Modifier.width(1.dp).fillMaxHeight().align(Alignment.Center).background(color))
            Box(
                Modifier
                    .align(Alignment.TopCenter)
                    .offset(y = thumbOffset)
                    .width(thumbWidth)
                    .height(thumbHeight)
                    .background(color),
            )
        }
    }
}
