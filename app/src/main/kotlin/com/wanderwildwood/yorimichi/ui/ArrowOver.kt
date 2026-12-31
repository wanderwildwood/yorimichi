package com.wanderwildwood.yorimichi.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.dp

/** The arrow is never drawn smaller than this, however large the text under it; the page scrolls. */
internal val ARROW_LEAST = 96.dp

/** Nor larger than this, however much room there is. */
internal val ARROW_MOST = 180.dp

/**
 * How big the arrow is, in pixels: what the words under it leave of the [room], between [least]
 * and [most], and never wider than the screen's [width].
 */
internal fun arrowSide(room: Int, words: Int, width: Int, least: Int, most: Int): Int =
    (room - words).coerceIn(least, most).coerceAtMost(width)

/**
 * The arrow with the words under it, the two centered in [room] pixels of height. The words are
 * measured first and the arrow takes what they leave.
 */
@Composable
fun ArrowOver(room: Int, arrow: @Composable () -> Unit, words: @Composable () -> Unit) {
    Layout(
        content = {
            Box { arrow() }
            Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(10.dp))
                words()
            }
        },
        modifier = Modifier.fillMaxWidth(),
    ) { measurables, constraints ->
        val width = constraints.maxWidth
        val under = measurables[1].measure(Constraints(minWidth = width, maxWidth = width))
        val side = arrowSide(room, under.height, width, ARROW_LEAST.roundToPx(), ARROW_MOST.roundToPx())
        val needle = measurables[0].measure(Constraints.fixed(side, side))
        val height = maxOf(room, side + under.height)
        layout(width, height) {
            val top = (height - side - under.height) / 2
            needle.place((width - side) / 2, top)
            under.place(0, top + side)
        }
    }
}
