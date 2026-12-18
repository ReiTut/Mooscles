package com.mooscles.screens.exercise.figures

import com.mooscles.designsystem.illustration.FigureJoint.ANKLE_FAR
import com.mooscles.designsystem.illustration.FigureJoint.ANKLE_NEAR
import com.mooscles.designsystem.illustration.FigureJoint.HAND_FAR
import com.mooscles.designsystem.illustration.FigureJoint.HAND_NEAR
import com.mooscles.designsystem.illustration.FigureJoint.KNEE_FAR
import com.mooscles.designsystem.illustration.FigureJoint.KNEE_NEAR
import com.mooscles.designsystem.illustration.FigureJoint.SHOULDER
import com.mooscles.designsystem.illustration.FigureJoint.TOE_FAR
import com.mooscles.designsystem.illustration.FigureJoint.TOE_NEAR

/**
 * The catalog's "other" equipment (spec 2026-12-15, lot L3), family `other`, in the catalog's order.
 * The two trap-bar deadlifts are in [BarbellFigures]. A ball, an ab wheel and a loose weight plate are
 * round pads of their own sizes ([PoseBuilder.medicineBall], [PoseBuilder.stabilityBall],
 * [PoseBuilder.abWheel], [PoseBuilder.weightPlate]); the safety bar and the fat bar are drawn as a
 * barbell. The hand gripper and the wrist roller have no figure ([ExerciseFigures.NO_FIGURE]).
 */
internal object OtherFigures {
    val frames: Map<String, FigureFrames> = figureTable {
        figure("safety_bar_squat") {
            // The padded bar on the upper back, hands on its handles in front; then squatted between the heels, chest up.
            start {
                place(ANKLE_NEAR, 44f, 85f); trunk(0f)
                arms(140f, 10f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(SHOULDER)
            }
            end {
                place(ANKLE_NEAR, 44f, 85f); trunk(24f)
                arms(160f, 30f)
                legs(94f, 210f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(SHOULDER)
            }
        }
        figure("fat_bar_deadlift") {
            // Like a conventional deadlift on a thick bar: hips back, the bar over the middle of the feet; then standing tall.
            start {
                place(ANKLE_NEAR, 44f, 85f); trunk(56f, 65f)
                arms(180f, 180f)
                legs(114.6f, 192f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 44f, 85f); trunk(0f)
                arms(180f, 180f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("reverse_hyperextension") {
            // Face down on the pad with the hips at its edge and the legs hanging; then the straight legs swung up in line with the body.
            start {
                hip(56f, 50f); trunk(-90f, -100f)
                arms(-76.6f, -169.7f)
                legs(180f, 180f, 90f)
                groundLine(90f)
                box(26f, 55f, 30f, 35f)
            }
            end {
                hip(56f, 50f); trunk(-90f, -100f)
                arms(-76.6f, -169.7f)
                legs(88f, 88f, 180f)
                groundLine(90f)
                box(26f, 55f, 30f, 35f)
            }
        }
        figure("stability_ball_leg_curl") {
            // On the back, heels on a stability ball, hips up and the body straight; then the ball curled in with the heels, hips still up.
            start {
                hip(43.3f, 80.1f); trunk(-105.1f, -90f)
                arms(90f, 90f)
                legs(74.9f, 74.9f, 0f)
                floor(85f, SHOULDER, HAND_NEAR, HAND_FAR)
                stabilityBall(ANKLE_NEAR)
            }
            end {
                hip(40.6f, 74.1f); trunk(-125f, -90f)
                arms(90f, 90f)
                legs(26.2f, 134.7f, -20f)
                floor(85f, SHOULDER, HAND_NEAR, HAND_FAR)
                stabilityBall(ANKLE_NEAR)
            }
        }
        figure("ab_wheel_rollout_kneeling") {
            // Kneeling, the wheel on the floor under the shoulders; then rolled far forward, the body long and the lower back held.
            start {
                place(KNEE_NEAR, 34f, 85f); trunk(30f, 22f)
                arms(161.7f, 179.4f)
                legs(175f, 270f, 270f)
                floor(85f, KNEE_NEAR, KNEE_FAR, ANKLE_NEAR, ANKLE_FAR, TOE_NEAR, TOE_FAR)
                abWheel(HAND_NEAR)
            }
            end {
                place(KNEE_NEAR, 34f, 85f); trunk(78f, 70f)
                arms(85.2f, 135.1f)
                legs(220f, 270f, 270f)
                floor(85f, KNEE_NEAR, KNEE_FAR, ANKLE_NEAR, ANKLE_FAR, TOE_NEAR, TOE_FAR)
                abWheel(HAND_NEAR)
            }
        }
        figure("medicine_ball_chest_pass") {
            // Staggered stance, the ball held at the chest; then pushed away hard, arms straight.
            start {
                place(ANKLE_NEAR, 50f, 85f); trunk(8f)
                arms(160f, 40f)
                nearLeg(165f, 180f, 90f); farLeg(195f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                medicineBall(HAND_NEAR, 90f, 4f)
            }
            end {
                place(ANKLE_NEAR, 50f, 85f); trunk(8f)
                arms(90f, 90f)
                nearLeg(165f, 180f, 90f); farLeg(195f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                medicineBall(HAND_NEAR, 90f, 4f)
            }
        }
        figure("medicine_ball_slam") {
            // Tall, the ball held overhead; then slammed into the floor in front of the feet, hips and knees bent.
            start {
                place(ANKLE_NEAR, 44f, 88f); trunk(0f)
                arms(22f, 16f)
                legs(180f, 180f, 90f)
                floor(88f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                medicineBall(HAND_NEAR, 45f, 1f)
            }
            end {
                place(ANKLE_NEAR, 44f, 88f); trunk(54f, 64f)
                arms(151.6f, 151.6f)
                legs(112f, 200f, 90f)
                floor(88f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                medicineBall(HAND_NEAR, 180f, 5f)
            }
        }
        figure("weight_plate_front_raise") {
            // Standing, a weight plate held by its sides at the thighs; then raised straight forward to shoulder height.
            start {
                place(ANKLE_NEAR, 40f, 85f); trunk(0f)
                arms(170f, 166f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                weightPlate(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 40f, 85f); trunk(0f)
                arms(88f, 98f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                weightPlate(HAND_NEAR)
            }
        }
        figure("weight_plate_wrist_curl") {
            // Seated, forearms on the thighs, a plate held by the rim with the wrists bent back; then the wrists curled up.
            start {
                hip(36f, 69f); trunk(30f)
                arms(185f, 112f)
                legs(90f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                bench(22f, 74f, 16f)
                weightPlate(HAND_NEAR)
            }
            end {
                hip(36f, 69f); trunk(30f)
                arms(185f, 68f)
                legs(90f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                bench(22f, 74f, 16f)
                weightPlate(HAND_NEAR)
            }
        }
    }
}
