package com.mooscles.screens.exercise.figures

import com.mooscles.designsystem.illustration.FigureJoint.ANKLE_FAR
import com.mooscles.designsystem.illustration.FigureJoint.ANKLE_NEAR
import com.mooscles.designsystem.illustration.FigureJoint.ELBOW_NEAR
import com.mooscles.designsystem.illustration.FigureJoint.HAND_FAR
import com.mooscles.designsystem.illustration.FigureJoint.HAND_NEAR
import com.mooscles.designsystem.illustration.FigureJoint.HIP
import com.mooscles.designsystem.illustration.FigureJoint.SHOULDER
import com.mooscles.designsystem.illustration.FigureJoint.TOE_FAR
import com.mooscles.designsystem.illustration.FigureJoint.TOE_NEAR

/**
 * The dumbbell exercises of the catalog expansion (spec 2026-12-15, lot L3), in the catalog's order:
 * a table of their own, family `dumbbell_expansion`, because the dumbbell table would pass the 60
 * figures a family may hold. Same conventions as [DumbbellFigures]: from the side the two dumbbells of
 * a pair sit on top of each other. Drawn from the front: the Cuban press, the Poliquin raise and the
 * horizontal external rotation. The two side-lying rotations are seen from the front too, the body
 * lying along a bench with the head on the left: the near arm is the top one, the far arm the bottom
 * one, and the forearm turns from down to up. The horizontal internal rotation has no figure
 * ([ExerciseFigures.NO_FIGURE]).
 */
internal object DumbbellExpansionFigures {
    val frames: Map<String, FigureFrames> = figureTable {
        figure("dumbbell_cuban_press") {
            // From the front, after the upright row: elbows out at shoulder height with the forearms hanging, then rotated up until they point at the ceiling.
            start {
                place(TOE_NEAR, 53f, 85f); trunk(0f)
                front()
                nearArm(90f, 180f); farArm(-90f, 180f)
                nearLeg(170f, 176f, 160f); farLeg(190f, 184f, 200f)
                floor(85f, TOE_NEAR, TOE_FAR)
                dumbbell(HAND_NEAR)
                dumbbell(HAND_FAR)
            }
            end {
                place(TOE_NEAR, 53f, 85f); trunk(0f)
                front()
                nearArm(90f, 0f); farArm(-90f, 0f)
                nearLeg(170f, 176f, 160f); farLeg(190f, 184f, 200f)
                floor(85f, TOE_NEAR, TOE_FAR)
                dumbbell(HAND_NEAR)
                dumbbell(HAND_FAR)
            }
        }
        figure("dumbbell_rear_delt_row") {
            // Hinged forward with a flat back, the dumbbells hanging, then rowed with the elbows high and wide, level with the shoulders.
            start {
                place(ANKLE_NEAR, 52f, 85f); trunk(74f, 80f)
                arms(182f, 172f)
                legs(155f, 185f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                dumbbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 52f, 85f); trunk(74f, 80f)
                arms(-15f, 178f)
                legs(155f, 185f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                dumbbell(HAND_NEAR)
            }
        }
        figure("dumbbell_raise_poliquin") {
            // From the front: elbows bent and out at the sides, then the arms straightened out at shoulder height, where the slow straight-arm lowering starts.
            start {
                place(TOE_NEAR, 53f, 85f); trunk(0f)
                front()
                nearArm(150f, 205f); farArm(210f, 155f)
                nearLeg(170f, 176f, 160f); farLeg(190f, 184f, 200f)
                floor(85f, TOE_NEAR, TOE_FAR)
                dumbbell(HAND_NEAR)
                dumbbell(HAND_FAR)
            }
            end {
                place(TOE_NEAR, 53f, 85f); trunk(0f)
                front()
                nearArm(85f, 95f); farArm(-85f, -95f)
                nearLeg(170f, 176f, 160f); farLeg(190f, 184f, 200f)
                floor(85f, TOE_NEAR, TOE_FAR)
                dumbbell(HAND_NEAR)
                dumbbell(HAND_FAR)
            }
        }
        figure("dumbbell_external_rotation_horizontal") {
            // From the front, the upper arm resting on a support at shoulder height, elbow at 90°: the forearm down, then rotated up.
            start {
                place(TOE_NEAR, 53f, 85f); trunk(0f)
                front()
                nearArm(90f, 180f); farArm(195f, 185f)
                nearLeg(170f, 176f, 160f); farLeg(190f, 184f, 200f)
                floor(85f, TOE_NEAR, TOE_FAR)
                pad(ELBOW_NEAR, 180f, 3.5f, 1.5f)
                dumbbell(HAND_NEAR)
            }
            end {
                place(TOE_NEAR, 53f, 85f); trunk(0f)
                front()
                nearArm(90f, 0f); farArm(195f, 185f)
                nearLeg(170f, 176f, 160f); farLeg(190f, 184f, 200f)
                floor(85f, TOE_NEAR, TOE_FAR)
                pad(ELBOW_NEAR, 180f, 3.5f, 1.5f)
                dumbbell(HAND_NEAR)
            }
        }
        figure("dumbbell_internal_rotation_lying") {
            // On the side on a bench, seen from the front: the bottom arm, elbow at the side, forearm down off the bench, then rotated up toward the belly.
            start {
                hip(50f, 64f); trunk(-90f)
                front()
                nearArm(84f, 92f); farArm(100f, 180f)
                nearLeg(88f, 90f, 60f); farLeg(92f, 90f, 120f)
                bench(14f, 69f, 68f)
                groundLine(85f)
                dumbbell(HAND_FAR)
            }
            end {
                hip(50f, 64f); trunk(-90f)
                front()
                nearArm(84f, 92f); farArm(100f, 0f)
                nearLeg(88f, 90f, 60f); farLeg(92f, 90f, 120f)
                bench(14f, 69f, 68f)
                groundLine(85f)
                dumbbell(HAND_FAR)
            }
        }
        figure("dumbbell_external_rotation_lying") {
            // On the side on a bench, seen from the front: the top arm, elbow pressed to the ribs, forearm down across the belly, then rotated up.
            start {
                hip(50f, 64f); trunk(-90f)
                front()
                nearArm(80f, 180f); farArm(-40f, -140f)
                nearLeg(88f, 90f, 60f); farLeg(92f, 90f, 120f)
                bench(14f, 69f, 68f)
                groundLine(85f)
                dumbbell(HAND_NEAR)
            }
            end {
                hip(50f, 64f); trunk(-90f)
                front()
                nearArm(80f, 0f); farArm(-40f, -140f)
                nearLeg(88f, 90f, 60f); farLeg(92f, 90f, 120f)
                bench(14f, 69f, 68f)
                groundLine(85f)
                dumbbell(HAND_NEAR)
            }
        }
        figure("dumbbell_devils_press") {
            // In a push-up on the dumbbells, then stood up with both dumbbells swung overhead, arms locked.
            start {
                place(HAND_NEAR, 70f, 84f); trunk(62f)
                arms(180f, 180f)
                legs(242f, 242f, 155f)
                floor(88f, TOE_NEAR, TOE_FAR)
                dumbbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 44f, 88f); trunk(0f, 8f)
                arms(5f, 3f)
                legs(180f, 180f, 90f)
                floor(88f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                dumbbell(HAND_NEAR)
            }
        }
        figure("dumbbell_tate_press") {
            // On a flat bench, the dumbbells pressed up over the chest; then the elbows bend out to the sides and the dumbbells come down onto the chest.
            start {
                hip(51f, 69f); trunk(-90f)
                arms(4f, 4f)
                legs(95f, 204f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                bench(19f, 74f, 38f)
                dumbbell(HAND_NEAR)
            }
            end {
                hip(51f, 69f); trunk(-90f)
                arms(-18.7f, 114.4f)
                legs(95f, 204f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                bench(19f, 74f, 38f)
                dumbbell(HAND_NEAR)
            }
        }
        figure("dumbbell_deadlift") {
            // Hips back and knees bent, the dumbbells on the floor at the sides of the feet; then standing tall with them at the sides.
            start {
                place(ANKLE_NEAR, 44f, 85f); trunk(50f, 60f)
                arms(179.8f, 179.8f)
                legs(104f, 194f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                dumbbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 44f, 85f); trunk(0f)
                arms(178f, 178f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                dumbbell(HAND_NEAR)
            }
        }
        figure("dumbbell_squat") {
            // Standing with a dumbbell hanging at each side; then squatted between the heels, chest up, the dumbbells still hanging straight.
            start {
                place(ANKLE_NEAR, 44f, 85f); trunk(0f)
                arms(178f, 178f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                dumbbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 44f, 85f); trunk(22f)
                arms(185f, 185f)
                legs(98f, 208f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                dumbbell(HAND_NEAR)
            }
        }
        figure("dumbbell_squat_sumo") {
            // Wide stance, one dumbbell held by its end between the legs; then a deep squat with the chest up, knees out.
            start {
                place(ANKLE_NEAR, 40f, 85f); trunk(0f)
                arms(176f, 178f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                dumbbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 40f, 85f); trunk(14f)
                arms(180f, 180f)
                legs(100f, 206f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                dumbbell(HAND_NEAR)
            }
        }
        figure("dumbbell_death_march") {
            // Standing with the dumbbells at the sides; then a short step forward and a hinge over the front leg, back flat, the back foot on its toes.
            start {
                place(ANKLE_NEAR, 44f, 85f); trunk(0f)
                arms(178f, 178f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                dumbbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 54f, 85f); trunk(64f, 70f)
                arms(192f, 192f)
                nearLeg(166f, 184f, 90f); farLeg(205f, 210.2f, 125f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, TOE_FAR)
                dumbbell(HAND_NEAR)
            }
        }
        figure("dumbbell_frog_pump") {
            // On the back, soles together, a dumbbell held on the hips; then the hips driven up by the glutes.
            start {
                hip(45f, 85f); trunk(-90f)
                arms(36.2f, 113.5f)
                legs(28f, 152f, 90f)
                floor(85f, SHOULDER, HIP, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                dumbbell(HAND_NEAR)
            }
            end {
                hip(43.9f, 78.5f); trunk(-110f, -90f)
                arms(23.9f, 89.9f)
                legs(54.9f, 169f, 90f)
                floor(85f, SHOULDER, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                dumbbell(HAND_NEAR)
            }
        }
        figure("dumbbell_dead_bug") {
            // On the back, a dumbbell held up over each shoulder, knees bent over the hips; then one arm lowered overhead and the other leg reached out.
            start {
                place(SHOULDER, 38f, 85f); trunk(-90f)
                arms(0f, 0f)
                legs(0f, 90f, 40f)
                floor(85f, SHOULDER, HIP)
                dumbbell(HAND_NEAR)
                dumbbell(HAND_FAR)
            }
            end {
                place(SHOULDER, 38f, 85f); trunk(-90f)
                nearArm(-62f, -62f); farArm(0f, 0f)
                nearLeg(0f, 90f, 40f); farLeg(70f, 70f, 10f)
                floor(85f, SHOULDER, HIP)
                dumbbell(HAND_NEAR)
                dumbbell(HAND_FAR)
            }
        }
    }
}
