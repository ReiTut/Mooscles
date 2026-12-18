package com.mooscles.screens.exercise.figures

import com.mooscles.data.ExerciseCatalog
import com.mooscles.data.MuscleRegion
import com.mooscles.designsystem.illustration.FigureSegment

/**
 * The exercise figures (spec D3, D4): the family tables joined, keyed by the catalog's
 * `stableId`. The pilot has 20; the lots after the G1 gate drew the rest, family by family, until
 * every catalog exercise but [NO_FIGURE] had one. The trap-bar deadlifts of the catalog's "other"
 * equipment are in the barbell table (spec D4); the rest of it is the `other` family (catalog
 * expansion, lot L3).
 */
internal object ExerciseFigures {
    /** The 20 pilot exercises of spec D4, in its order. */
    val PILOT: List<String> = listOf(
        "barbell_bench_flat", "barbell_back_squat_high_bar", "barbell_deadlift_conventional",
        "barbell_overhead_press", "barbell_row_overhand", "barbell_deadlift_romanian", "barbell_hip_thrust",
        "dumbbell_bench_flat", "dumbbell_press_seated", "dumbbell_raise_lateral", "dumbbell_curl_standing",
        "dumbbell_squat_bulgarian", "cable_lat_pulldown_wide", "cable_row_close_neutral",
        "cable_triceps_pushdown_rope", "bodyweight_pull_up", "bodyweight_push_up", "plate_leg_press_45",
        "selectorized_leg_extension", "selectorized_leg_curl_lying",
    )

    /**
     * Catalog exercises left without a figure on purpose, which keep the equipment icon. The family
     * checks of the lots and the check of the whole catalog skip them.
     * - `cable_pallof_press`: the side view cannot show an anti-rotation pull; the equipment icon is clearer.
     * - `selectorized_torso_rotation`: the torso turns about its own axis, which neither the side nor
     *   the front view shows; both frames would be the same seated figure.
     * - `bodyweight_fire_hydrant` (catalog expansion, lot L2): the bent leg lifts out to the side on
     *   all fours. From the side it moves toward the viewer and does not show; from the front the trunk
     *   points at the viewer, which the fixed bone lengths cannot draw.
     * - `dumbbell_internal_rotation_horizontal` (lot L3): lying on the back with the upper arm out to the
     *   side, the forearm turns up toward the ceiling. From above it ends pointing at the viewer; from
     *   the side the upper arm points at the viewer, so neither view draws it with fixed bone lengths.
     * - `hand_gripper` (lot L3): only the fingers move, and the figure has no hands.
     * - `wrist_roller` (lot L3): only the wrists turn while the cord winds up; the figure has no wrists,
     *   and a cord that shortens between the frames is not a prop the renderer has.
     */
    val NO_FIGURE: Set<String> = setOf(
        "cable_pallof_press", "selectorized_torso_rotation", "bodyweight_fire_hydrant",
        "dumbbell_internal_rotation_horizontal", "hand_gripper", "wrist_roller",
    )

    /** Each family's table, for the size checks: a family stays well below the JVM's method size limit. */
    val families: Map<String, Map<String, FigureFrames>> by lazy {
        mapOf(
            "barbell" to BarbellFigures.frames,
            "barbell_expansion" to BarbellExpansionFigures.frames,
            "dumbbell" to DumbbellFigures.frames,
            "dumbbell_expansion" to DumbbellExpansionFigures.frames,
            "cable" to CableFigures.frames,
            "bodyweight" to BodyweightFigures.frames,
            "bodyweight_expansion" to BodyweightExpansionFigures.frames,
            "machine" to MachineFigures.frames,
            "kettlebell" to KettlebellFigures.frames,
            "smith" to SmithFigures.frames,
            "other" to OtherFigures.frames,
        )
    }

    private val all: Map<String, FigureFrames> by lazy {
        val joined = LinkedHashMap<String, FigureFrames>()
        for ((family, table) in families) {
            for ((id, frames) in table) {
                check(joined.put(id, frames) == null) { "$id has a figure in two families (the second is $family)" }
            }
        }
        joined
    }

    val stableIds: Set<String> get() = all.keys

    /** The figure of the exercise whose id is [exerciseId] (`catalog_…`); null for a custom exercise or one still without a figure. */
    fun forExercise(exerciseId: String): FigureFrames? =
        if (exerciseId.startsWith(ExerciseCatalog.ID_PREFIX)) all[exerciseId.removePrefix(ExerciseCatalog.ID_PREFIX)] else null
}

/**
 * Which parts of the figure light up for an exercise (plan decision 9): its primary regions only,
 * coarse, by segment; the secondaries are the body map's. The neck has no segment of its own.
 */
internal object FigureHighlights {
    private val table: Map<MuscleRegion, FigureSegment?> = mapOf(
        MuscleRegion.CHEST to FigureSegment.TORSO_FRONT,
        MuscleRegion.ABDOMINALS to FigureSegment.TORSO_FRONT,
        MuscleRegion.LATS to FigureSegment.TORSO_BACK,
        MuscleRegion.MIDDLE_BACK to FigureSegment.TORSO_BACK,
        MuscleRegion.LOWER_BACK to FigureSegment.TORSO_BACK,
        MuscleRegion.TRAPS to FigureSegment.TORSO_BACK,
        MuscleRegion.SHOULDERS to FigureSegment.SHOULDER,
        MuscleRegion.BICEPS to FigureSegment.UPPER_ARM_FRONT,
        MuscleRegion.TRICEPS to FigureSegment.UPPER_ARM_BACK,
        MuscleRegion.FOREARMS to FigureSegment.FOREARM,
        MuscleRegion.GLUTES to FigureSegment.HIP,
        MuscleRegion.ABDUCTORS to FigureSegment.HIP,
        MuscleRegion.QUADRICEPS to FigureSegment.THIGH_FRONT,
        MuscleRegion.ADDUCTORS to FigureSegment.THIGH_FRONT,
        MuscleRegion.HAMSTRINGS to FigureSegment.THIGH_BACK,
        MuscleRegion.CALVES to FigureSegment.SHIN_BACK,
        MuscleRegion.NECK to null,
    )

    /** The segment of [region], or null when it has none (the neck). */
    fun segment(region: MuscleRegion): FigureSegment? = table.getValue(region)

    fun forRegions(primary: List<MuscleRegion>): Set<FigureSegment> = primary.mapNotNullTo(LinkedHashSet()) { segment(it) }
}
