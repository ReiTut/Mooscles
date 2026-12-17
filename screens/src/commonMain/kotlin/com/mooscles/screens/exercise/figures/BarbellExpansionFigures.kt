package com.mooscles.screens.exercise.figures

import com.mooscles.designsystem.illustration.FigureJoint.ANKLE_FAR
import com.mooscles.designsystem.illustration.FigureJoint.ANKLE_NEAR
import com.mooscles.designsystem.illustration.FigureJoint.HAND_NEAR
import com.mooscles.designsystem.illustration.FigureJoint.HIP
import com.mooscles.designsystem.illustration.FigureJoint.KNEE_FAR
import com.mooscles.designsystem.illustration.FigureJoint.KNEE_NEAR
import com.mooscles.designsystem.illustration.FigureJoint.SHOULDER
import com.mooscles.designsystem.illustration.FigureJoint.TOE_FAR
import com.mooscles.designsystem.illustration.FigureJoint.TOE_NEAR

/**
 * The barbell exercises of the catalog expansion, lot L1 (spec 2026-12-15), in the catalog's order.
 * A table of their own: added to [BarbellFigures] they would pass the 60 figures a family table may
 * hold (the JVM method size limit). Same conventions as [BarbellFigures]; the rack's safety pins are
 * drawn with `bar`, a block or a deficit platform with `box`.
 */
internal object BarbellExpansionFigures {
    val frames: Map<String, FigureFrames> = figureTable {
        figure("barbell_board_press") {
            // A bench press to a board on the chest: locked out, then the bar stopped on the board, higher than the chest.
            start {
                hip(46f, 69f); trunk(-90f)
                arms(0f, 0f)
                legs(95f, 204f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                bench(14f, 74f, 38f)
                box(26f, 57f, 6f, 7f)
                barbell(HAND_NEAR)
            }
            end {
                hip(46f, 69f); trunk(-90f)
                arms(112f, -16f)
                legs(95f, 204f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                bench(14f, 74f, 38f)
                box(26f, 57f, 6f, 7f)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_pin_press") {
            // Lying under a bar resting on the rack's pins just above the chest; then pressed to lockout.
            start {
                hip(46f, 69f); trunk(-90f)
                arms(122f, -18f)
                legs(95f, 204f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                bench(14f, 74f, 38f)
                bar(16f, 63f, 26f)
                barbell(HAND_NEAR)
            }
            end {
                hip(46f, 69f); trunk(-90f)
                arms(0f, 0f)
                legs(95f, 204f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                bench(14f, 74f, 38f)
                bar(16f, 63f, 26f)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_bench_feet_up") {
            // A bench press with the knees bent and the feet up off the floor.
            start {
                hip(46f, 69f); trunk(-90f)
                arms(0f, 0f)
                legs(20f, 100f, 15f)
                bench(14f, 74f, 38f)
                groundLine(90f)
                barbell(HAND_NEAR)
            }
            end {
                hip(46f, 69f); trunk(-90f)
                arms(125f, -20f)
                legs(20f, 100f, 15f)
                bench(14f, 74f, 38f)
                groundLine(90f)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_bench_close_grip_feet_up") {
            // The close-grip bench press with the feet up: elbows tucked toward the hips.
            start {
                hip(46f, 69f); trunk(-90f)
                arms(0f, 0f)
                legs(20f, 100f, 15f)
                bench(14f, 74f, 38f)
                groundLine(90f)
                barbell(HAND_NEAR)
            }
            end {
                hip(46f, 69f); trunk(-90f)
                arms(115f, -10f)
                legs(20f, 100f, 15f)
                bench(14f, 74f, 38f)
                groundLine(90f)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_press_behind_neck") {
            // The bar behind the head at about ear height, then pressed to lockout over the head.
            start {
                place(ANKLE_NEAR, 46f, 90f); trunk(0f, 12f)
                arms(225f, 7f)
                legs(180f, 180f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 46f, 90f); trunk(0f, 12f)
                arms(-3f, -3f)
                legs(180f, 180f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_press_behind_neck_snatch_grip") {
            // A wide grip, the bar behind the head at about ear height; then pressed overhead.
            start {
                place(ANKLE_NEAR, 46f, 90f); trunk(0f, 12f)
                arms(230f, 15f)
                legs(180f, 180f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 46f, 90f); trunk(0f, 12f)
                arms(-5f, -5f)
                legs(180f, 180f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_z_press") {
            // Seated on the floor, legs straight: the bar at the front shoulders, then pressed overhead.
            start {
                hip(30f, 82f); trunk(0f)
                arms(150f, -10f)
                legs(90f, 90f, 0f)
                floor(82f, HIP, KNEE_NEAR, ANKLE_NEAR, KNEE_FAR, ANKLE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                hip(30f, 82f); trunk(0f, 10f)
                arms(5f, 5f)
                legs(90f, 90f, 0f)
                floor(82f, HIP, KNEE_NEAR, ANKLE_NEAR, KNEE_FAR, ANKLE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_front_raise") {
            // Standing, the bar at the thighs; then raised forward to shoulder height, elbows soft.
            start {
                place(ANKLE_NEAR, 40f, 85f); trunk(0f)
                arms(170f, 166f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 40f, 85f); trunk(0f)
                arms(88f, 98f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_rear_delt_row") {
            // Hinged nearly flat, arms hanging; then the elbows pulled up and out, the bar to the upper chest.
            start {
                place(ANKLE_NEAR, 52f, 85f); trunk(72f, 80f)
                arms(180f, 180f)
                legs(150f, 185f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 52f, 85f); trunk(72f, 80f)
                arms(330f, 175f)
                legs(150f, 185f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_landmine_press_two_hand") {
            // Both hands on the bar's end at the chest, the other end fixed on the floor ahead; then pressed up and forward.
            start {
                place(ANKLE_NEAR, 36f, 85f); trunk(12f)
                arms(160f, 20f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                cable(86f, 86f, HAND_NEAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 36f, 85f); trunk(14f)
                arms(50f, 50f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                cable(86f, 86f, HAND_NEAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_jerk_push") {
            // The dip with the bar on the front shoulders; then caught overhead in a shallow knee bend.
            start {
                place(ANKLE_NEAR, 46f, 90f); trunk(0f)
                arms(150f, -10f)
                legs(162f, 198f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 46f, 90f); trunk(2f, 5f)
                arms(-4f, -4f)
                legs(160f, 200f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_jerk_power") {
            // The dip; then the feet jump out a little and the bar is caught overhead in a quarter squat.
            start {
                place(ANKLE_NEAR, 46f, 90f); trunk(0f)
                arms(150f, -10f)
                legs(162f, 198f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 46f, 90f); trunk(8f, 5f)
                arms(-6f, -6f)
                legs(150f, 205f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_jerk_split") {
            // The dip; then caught overhead in a split, front foot forward and back knee bent.
            start {
                place(ANKLE_NEAR, 46f, 90f); trunk(0f)
                arms(150f, -10f)
                legs(162f, 198f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 46f, 90f); trunk(2f, 0f)
                arms(-4f, -4f)
                nearLeg(140f, 178f, 90f); farLeg(212f, 223.9f, 125f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_jerk_squat") {
            // The dip; then caught overhead at the bottom of a full squat.
            start {
                place(ANKLE_NEAR, 46f, 90f); trunk(0f)
                arms(150f, -10f)
                legs(162f, 198f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 46f, 90f); trunk(25f, 15f)
                arms(-10f, -10f)
                legs(85f, 210f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_clean") {
            // The bar on the floor over the mid-foot; then caught on the front shoulders at the bottom of a squat.
            start {
                place(ANKLE_NEAR, 40f, 85f); trunk(56f, 65f)
                arms(180f, 180f)
                legs(114.6f, 192f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 40f, 85f); trunk(18f)
                arms(90f, 268f)
                legs(95f, 210f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_clean_power") {
            // The bar on the floor; then caught on the front shoulders in a quarter squat.
            start {
                place(ANKLE_NEAR, 40f, 85f); trunk(56f, 65f)
                arms(180f, 180f)
                legs(114.6f, 192f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 40f, 85f); trunk(8f)
                arms(80f, 255f)
                legs(150f, 205f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_clean_hang") {
            // The bar held just above the knees; then caught on the front shoulders in a full squat.
            start {
                place(ANKLE_NEAR, 40f, 85f); trunk(38f, 45f)
                arms(178f, 178f)
                legs(165f, 190f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 40f, 85f); trunk(18f)
                arms(90f, 268f)
                legs(95f, 210f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_clean_hang_power") {
            // The bar held just above the knees; then caught on the front shoulders in a quarter squat.
            start {
                place(ANKLE_NEAR, 40f, 85f); trunk(38f, 45f)
                arms(178f, 178f)
                legs(165f, 190f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 40f, 85f); trunk(8f)
                arms(80f, 255f)
                legs(150f, 205f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_clean_block") {
            // The bar on blocks at knee height; then caught on the front shoulders in a squat.
            start {
                place(ANKLE_NEAR, 40f, 85f); trunk(38f, 45f)
                arms(178f, 178f)
                legs(165f, 190f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                box(42f, 76f, 12f, 14f)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 40f, 85f); trunk(18f)
                arms(90f, 268f)
                legs(95f, 210f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                box(42f, 76f, 12f, 14f)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_clean_and_jerk") {
            // The bar on the floor; then, after the clean, caught overhead in a split: the end frame is
            // barbell_jerk_split's on purpose (the lift finishes with a split jerk), so change both together.
            start {
                place(ANKLE_NEAR, 40f, 90f); trunk(56f, 65f)
                arms(180f, 180f)
                legs(114.6f, 192f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 46f, 90f); trunk(2f, 0f)
                arms(-4f, -4f)
                nearLeg(140f, 178f, 90f); farLeg(212f, 223.9f, 125f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_snatch") {
            // The bar on the floor, wide grip, hips low; then caught overhead at the bottom of a squat.
            start {
                place(ANKLE_NEAR, 46f, 90f); trunk(50f, 62f)
                arms(178f, 178f)
                legs(104f, 196f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 46f, 90f); trunk(25f, 15f)
                arms(-10f, -10f)
                legs(85f, 210f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_snatch_power") {
            // The bar on the floor, wide grip; then caught overhead in a quarter squat.
            start {
                place(ANKLE_NEAR, 46f, 90f); trunk(50f, 62f)
                arms(178f, 178f)
                legs(104f, 196f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 46f, 90f); trunk(8f, 5f)
                arms(-6f, -6f)
                legs(150f, 205f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_snatch_hang") {
            // Wide grip, the bar just above the knees; then caught overhead in a full squat.
            start {
                place(ANKLE_NEAR, 46f, 90f); trunk(38f, 45f)
                arms(178f, 178f)
                legs(165f, 190f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 46f, 90f); trunk(25f, 15f)
                arms(-10f, -10f)
                legs(85f, 210f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_snatch_hang_power") {
            // Wide grip, the bar just above the knees; then caught overhead in a quarter squat.
            start {
                place(ANKLE_NEAR, 46f, 90f); trunk(38f, 45f)
                arms(178f, 178f)
                legs(165f, 190f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 46f, 90f); trunk(8f, 5f)
                arms(-6f, -6f)
                legs(150f, 205f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_snatch_block") {
            // The bar on blocks at knee height, wide grip; then caught overhead in a squat.
            start {
                place(ANKLE_NEAR, 46f, 90f); trunk(38f, 45f)
                arms(178f, 178f)
                legs(165f, 190f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                box(48f, 81f, 12f, 14f)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 46f, 90f); trunk(25f, 15f)
                arms(-10f, -10f)
                legs(85f, 210f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                box(48f, 81f, 12f, 14f)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_ground_to_overhead") {
            // The bar on the floor; then standing tall with it locked out overhead.
            start {
                place(ANKLE_NEAR, 44f, 90f); trunk(56f, 65f)
                arms(180f, 180f)
                legs(114.6f, 192f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 44f, 90f); trunk(0f, 10f)
                arms(3f, 3f)
                legs(180f, 180f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_triceps_overhead") {
            // Standing, the bar locked out overhead; then lowered behind the head, upper arms still.
            start {
                place(ANKLE_NEAR, 44f, 90f); trunk(0f, 8f)
                arms(-4f, -4f)
                legs(180f, 180f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 44f, 90f); trunk(0f, 8f)
                arms(-12f, 205f)
                legs(180f, 180f, 90f)
                floor(90f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_triceps_incline") {
            // Back on an incline bench, arms reaching up and back; then the bar lowered behind the head.
            start {
                hip(48f, 69f); trunk(-55f)
                arms(-25f, -25f)
                legs(90f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                bench(22f, 74f, 26f)
                seat(45f, 72f, 28f, -55f)
                barbell(HAND_NEAR)
            }
            end {
                hip(48f, 69f); trunk(-55f)
                arms(-35f, -150f)
                legs(90f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                bench(22f, 74f, 26f)
                seat(45f, 72f, 28f, -55f)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_hack_squat") {
            // The bar held behind the legs: squatting low with the chest up, then standing.
            start {
                place(ANKLE_NEAR, 44f, 85f); trunk(22f)
                arms(196f, 196f)
                legs(88f, 212f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 44f, 85f); trunk(0f)
                arms(188f, 188f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_forward_lunge") {
            // Standing with the bar on the back; then a long step forward, the back knee lowered.
            start {
                place(ANKLE_NEAR, 40f, 85f); trunk(0f)
                arms(245f, 50f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 58f, 85f); trunk(0f)
                arms(245f, 50f)
                nearLeg(90.4f, 187.2f, 90f); farLeg(190.8f, 278.9f, 120f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_box_squat") {
            // The bar on the back, a box behind: standing, then seated back on the box, shins near vertical.
            start {
                place(ANKLE_NEAR, 50f, 85f); trunk(0f)
                arms(245f, 50f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                box(27f, 77f, 13f, 13f)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 50f, 85f); trunk(38f, 25f)
                arms(285f, 85f)
                legs(80f, 190f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                box(27f, 77f, 13f, 13f)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_pause_squat") {
            // The bar on the back: standing, then held deep at the bottom before standing up.
            start {
                place(ANKLE_NEAR, 44f, 85f); trunk(0f)
                arms(245f, 50f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 44f, 85f); trunk(38f, 22f)
                arms(282f, 85f)
                legs(70f, 212f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_pin_squat") {
            // The bar resting on the rack's pins at the bottom of the squat; then driven up to standing.
            start {
                place(ANKLE_NEAR, 44f, 85f); trunk(35f, 20f)
                arms(280f, 85f)
                legs(85f, 205f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                bar(36.9f, 62.6f, 20f)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 44f, 85f); trunk(0f)
                arms(245f, 50f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                bar(36.9f, 62.6f, 20f)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_zombie_squat") {
            // The bar on the front shoulders with the arms straight out: standing, then deep and upright.
            start {
                place(ANKLE_NEAR, 44f, 85f); trunk(0f)
                arms(90f, 90f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(SHOULDER)
            }
            end {
                place(ANKLE_NEAR, 44f, 85f); trunk(14f)
                arms(98f, 98f)
                legs(95f, 210f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(SHOULDER)
            }
        }
        figure("barbell_landmine_hack_squat") {
            // Facing away from the bar's fixed end, its other end at the shoulders: leaning back, then squatting.
            start {
                place(ANKLE_NEAR, 56f, 85f); trunk(-8f)
                arms(150f, 20f)
                legs(186f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                cable(14f, 86f, HAND_NEAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 56f, 85f); trunk(-4f)
                arms(155f, 20f)
                legs(70f, 200f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                cable(14f, 86f, HAND_NEAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_deadlift_deficit") {
            // Standing on a low platform, so the bar starts lower; then standing tall.
            start {
                place(ANKLE_NEAR, 40f, 85f); trunk(62f, 70f)
                arms(180f, 180f)
                legs(104f, 198f, 90f)
                box(28f, 90f, 26f, 4f)
                groundLine(94f)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 40f, 85f); trunk(0f)
                arms(168f, 178f)
                legs(180f, 180f, 90f)
                box(28f, 90f, 26f, 4f)
                groundLine(94f)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_deadlift_pause") {
            // The bar on the floor; then held still just below the knees, back flat, before finishing.
            start {
                place(ANKLE_NEAR, 40f, 85f); trunk(56f, 65f)
                arms(180f, 180f)
                legs(114.6f, 192f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 40f, 85f); trunk(42f, 50f)
                arms(176f, 176f)
                legs(150f, 183f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_rack_pull") {
            // The bar on the rack's pins at knee height, hinged over it; then standing tall.
            start {
                place(ANKLE_NEAR, 40f, 85f); trunk(45f, 52f)
                arms(178f, 178f)
                legs(160f, 186f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                bar(40.5f, 75.1f, 20f)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 40f, 85f); trunk(0f)
                arms(168f, 178f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                bar(40.5f, 75.1f, 20f)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_deadlift_snatch_grip") {
            // A wide grip, so the hips start lower; then standing with the bar high on the thighs.
            start {
                place(ANKLE_NEAR, 40f, 85f); trunk(50f, 62f)
                arms(178f, 178f)
                legs(104f, 196f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 40f, 85f); trunk(0f)
                arms(160f, 168f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_jefferson_curl") {
            // Standing on a box with a light bar; then rolled down, the bar below the feet, legs straight.
            start {
                place(ANKLE_NEAR, 44f, 77f); trunk(0f)
                arms(178f, 178f)
                legs(180f, 180f, 90f)
                box(36f, 82f, 20f, 12f)
                groundLine(94f)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 44f, 77f); trunk(150f, 170f)
                arms(182f, 182f)
                legs(176f, 180f, 90f)
                box(36f, 82f, 20f, 12f)
                groundLine(94f)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_calf_raise_seated") {
            // Seated, the balls of the feet on a plate and the bar on the knees: heels down, then lifted.
            start {
                hip(40f, 69f); trunk(15f)
                arms(190.5f, 80f)
                legs(76.2f, 166.6f, 60f)
                bench(20f, 74f, 22f)
                box(56f, 83f, 14f, 7f)
                groundLine(90f)
                barbell(KNEE_NEAR)
            }
            end {
                hip(40f, 69f); trunk(15f)
                arms(191.4f, 54.7f)
                legs(55.3f, 155.5f, 130f)
                bench(20f, 74f, 22f)
                box(56f, 83f, 14f, 7f)
                groundLine(90f)
                barbell(KNEE_NEAR)
            }
        }
        figure("barbell_wrist_curl_behind_back") {
            // Standing, the bar behind the thighs, palms back: the wrists let down, then curled up.
            start {
                place(ANKLE_NEAR, 44f, 85f); trunk(0f)
                arms(188f, 196f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 44f, 85f); trunk(0f)
                arms(188f, 172f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                barbell(HAND_NEAR)
            }
        }
        figure("barbell_landmine_rotation") {
            // From the front, the bar's end at arm's length: turned high to one side, then swept down to the other hip.
            start {
                place(ANKLE_NEAR, 56f, 85f); trunk(0f)
                front()
                arms(55f, 55f)
                nearLeg(170f, 180f, 90f); farLeg(190f, 180f, 270f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                cable(50f, 86f, HAND_NEAR)
                barbell(HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 56f, 85f); trunk(0f)
                front()
                arms(215f, 215f)
                nearLeg(170f, 180f, 90f); farLeg(190f, 180f, 270f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                cable(50f, 86f, HAND_NEAR)
                barbell(HAND_NEAR)
            }
        }
    }
}
