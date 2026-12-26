package dev.hachifridge.hachidroid.ui.component

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animate
import androidx.compose.animation.core.spring
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp

/** Gap between adjacent members of a connected group. */
val ConnectedGroupGap: Dp = 3.dp

/** Tight inner corner where two members of a connected group meet. */
private val InnerCorner = CornerSize(5.dp)

/**
 * Shapes for connected groups of cards or rows: [outer] on the group's exposed edges and a tight
 * 5dp corner where neighbors meet.
 */
@Immutable
class ConnectedShapes private constructor(outer: CornerSize) {
    val single = RoundedCornerShape(outer)

    val top = RoundedCornerShape(
        topStart = outer,
        topEnd = outer,
        bottomStart = InnerCorner,
        bottomEnd = InnerCorner
    )
    val middle = RoundedCornerShape(InnerCorner)
    val bottom = RoundedCornerShape(
        topStart = InnerCorner,
        topEnd = InnerCorner,
        bottomStart = outer,
        bottomEnd = outer
    )
    val leading = RoundedCornerShape(
        topStart = outer,
        bottomStart = outer,
        topEnd = InnerCorner,
        bottomEnd = InnerCorner
    )
    val trailing = RoundedCornerShape(
        topStart = InnerCorner,
        bottomStart = InnerCorner,
        topEnd = outer,
        bottomEnd = outer
    )

    fun inColumn(index: Int, count: Int): RoundedCornerShape = when {
        count <= 1 -> single
        index == 0 -> top
        index == count - 1 -> bottom
        else -> middle
    }

    fun inRow(index: Int, count: Int): RoundedCornerShape = when {
        count <= 1 -> single
        index == 0 -> leading
        index == count - 1 -> trailing
        else -> middle
    }

    companion object {
        /** Standard connected card group: 22dp outer edges, 5dp inner seams. */
        val Card = ConnectedShapes(CornerSize(22.dp))

        /** Full pill endpoints for connected button/segment groups. */
        val Pill = ConnectedShapes(CornerSize(50))
    }
}

/**
 * Animates corner radii smoothly when a member's position in a connected group changes.
 */
@Composable
fun animateCornersAsState(target: CornerBasedShape): CornerBasedShape {
    val corners = remember { AnimatedCorners(target) }
    LaunchedEffect(target) { corners.animateTo(target) }
    return corners.shape
}

@Stable
private class AnimatedCorners(initial: CornerBasedShape) {
    private class Leg(val from: CornerBasedShape, val to: CornerBasedShape)

    private var leg by mutableStateOf(Leg(initial, initial))
    private var progress by mutableFloatStateOf(1f)

    val shape: CornerBasedShape = initial.copy(
        topStart = AnimatedCorner(CornerBasedShape::topStart),
        topEnd = AnimatedCorner(CornerBasedShape::topEnd),
        bottomEnd = AnimatedCorner(CornerBasedShape::bottomEnd),
        bottomStart = AnimatedCorner(CornerBasedShape::bottomStart)
    )

    suspend fun animateTo(target: CornerBasedShape) {
        val current = leg
        if (target == current.to) return
        leg = Leg(current.at(progress), target)
        progress = 0f
        animate(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = spring(dampingRatio = 0.8f, stiffness = Spring.StiffnessMedium)
        ) { value, _ ->
            progress = value
        }
    }

    private fun Leg.at(fraction: Float): CornerBasedShape = when (fraction) {
        0f -> from
        1f -> to
        else -> to.copy(
            topStart = LerpCornerSize(from.topStart, to.topStart, fraction),
            topEnd = LerpCornerSize(from.topEnd, to.topEnd, fraction),
            bottomEnd = LerpCornerSize(from.bottomEnd, to.bottomEnd, fraction),
            bottomStart = LerpCornerSize(from.bottomStart, to.bottomStart, fraction)
        )
    }

    private inner class AnimatedCorner(
        private val of: (CornerBasedShape) -> CornerSize
    ) : CornerSize {
        override fun toPx(shapeSize: Size, density: Density): Float {
            val active = leg
            val end = of(active.to).toPx(shapeSize, density)
            val fraction = progress
            return if (fraction == 1f) end else lerp(of(active.from).toPx(shapeSize, density), end, fraction)
        }
    }
}

private data class LerpCornerSize(
    val start: CornerSize,
    val stop: CornerSize,
    val fraction: Float
) : CornerSize {
    override fun toPx(shapeSize: Size, density: Density): Float =
        lerp(start.toPx(shapeSize, density), stop.toPx(shapeSize, density), fraction)
}
