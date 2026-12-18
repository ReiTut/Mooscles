package com.mooscles.screens.exercise.figures

import com.mooscles.designsystem.illustration.FigureJoint.ANKLE_FAR
import com.mooscles.designsystem.illustration.FigureJoint.ANKLE_NEAR
import com.mooscles.designsystem.illustration.FigureJoint.ELBOW_FAR
import com.mooscles.designsystem.illustration.FigureJoint.ELBOW_NEAR
import com.mooscles.designsystem.illustration.FigureJoint.HAND_FAR
import com.mooscles.designsystem.illustration.FigureJoint.HAND_NEAR
import com.mooscles.designsystem.illustration.FigureJoint.HIP
import com.mooscles.designsystem.illustration.FigureJoint.KNEE_FAR
import com.mooscles.designsystem.illustration.FigureJoint.KNEE_NEAR
import com.mooscles.designsystem.illustration.FigureJoint.SHOULDER
import com.mooscles.designsystem.illustration.FigureJoint.TOE_FAR
import com.mooscles.designsystem.illustration.FigureJoint.TOE_NEAR

/**
 * The bodyweight exercises of the catalog expansion (spec 2026-12-15, lot L2), in the catalog's
 * order: a table of their own, family `bodyweight_expansion`, because the bodyweight table would pass
 * the 60 figures a family may hold. Same conventions as [BodyweightFigures]: lying on the back the
 * head is on the left, face down it is on the right; a wall or a post is a tall narrow box. Rings
 * hang on straps from an anchor above ([PoseBuilder.ring]); towels hang from the bar
 * ([PoseBuilder.towel]). Drawn from the front: the lateral bound, the Cossack squat, the curtsy lunge,
 * the dynamic side plank, the hanging windshield wiper and the Russian twist. The two lying windshield
 * wipers are seen from above, the only view that shows the legs swinging from side to side: there
 * is no overhead view, so they use [PoseBuilder.front] with the trunk turned flat (`trunk(-90f)`), which
 * is what a body lying on its back looks like from above. The
 * muscle-ups start from a high pull rather than a dead hang, which would not fit in the box together
 * with the support on top. The fire hydrant has no figure (see [ExerciseFigures.NO_FIGURE]).
 */
internal object BodyweightExpansionFigures {
    val frames: Map<String, FigureFrames> = figureTable {
        figure("bodyweight_push_up_clap") {
            // The bottom of a push-up; then pushed off so hard the hands leave the floor, in the air for the clap.
            start {
                place(TOE_NEAR, 25.4f, 85f); trunk(84.1f)
                arms(-91.2f, 138.6f)
                legs(264.1f, 264.1f, 150f)
                floor(85f, HAND_NEAR, HAND_FAR, TOE_NEAR, TOE_FAR)
            }
            end {
                place(TOE_NEAR, 25.4f, 85f); trunk(57f)
                arms(168f, 168f)
                legs(237f, 237f, 150f)
                floor(85f, TOE_NEAR, TOE_FAR)
            }
        }
        figure("bodyweight_push_up_cobra") {
            // Face down, hands by the ribs, hips on the floor; then the chest pressed up as far as the hips on the floor allow.
            start {
                hip(52f, 85f); trunk(90f, 82f)
                arms(-11.7f, -154.7f)
                legs(270f, 270f, 270f)
                floor(85f, HIP, SHOULDER, HAND_NEAR, HAND_FAR, KNEE_NEAR, KNEE_FAR, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
            }
            end {
                hip(52f, 85f); trunk(42f, 30f)
                arms(-114.4f, 134.8f)
                legs(270f, 270f, 270f)
                floor(85f, HIP, HAND_NEAR, HAND_FAR, KNEE_NEAR, KNEE_FAR, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
            }
        }
        figure("bodyweight_push_up_kneeling") {
            // On the knees, hands under the shoulders, body straight from the knees: arms straight, then the chest lowered near the floor.
            start {
                place(KNEE_NEAR, 34f, 85f); trunk(45f)
                arms(188.5f, 172.2f)
                legs(225f, 270f, 270f)
                floor(85f, HAND_NEAR, HAND_FAR, KNEE_NEAR, KNEE_FAR, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
            }
            end {
                place(KNEE_NEAR, 34f, 85f); trunk(74f)
                arms(-75.2f, 168f)
                legs(254f, 270f, 270f)
                floor(85f, HAND_NEAR, HAND_FAR, KNEE_NEAR, KNEE_FAR, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
            }
        }
        figure("bodyweight_push_up_kneeling_incline") {
            // On the knees, hands on the edge of a bench: arms straight, then the chest lowered to the bench.
            start {
                place(KNEE_NEAR, 34f, 85f); trunk(19.9f)
                arms(141.3f, 125.4f)
                legs(199.9f, 270f, 270f)
                floor(85f, KNEE_NEAR, KNEE_FAR, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                bench(60f, 74f, 24f)
            }
            end {
                place(KNEE_NEAR, 34f, 85f); trunk(50f)
                arms(234.8f, 88.1f)
                legs(230f, 270f, 270f)
                floor(85f, KNEE_NEAR, KNEE_FAR, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                bench(60f, 74f, 24f)
            }
        }
        figure("bodyweight_push_up_wall") {
            // Leaning on the toes, hands on the wall at chest height: arms straight, then the elbows bent, chest close to the wall.
            start {
                place(TOE_NEAR, 36f, 85f); trunk(22f)
                arms(113.3f, 86.7f)
                legs(202f, 202f, 125f)
                floor(85f, TOE_NEAR, TOE_FAR)
                box(79.6f, 8f, 4f, 82f)
            }
            end {
                place(TOE_NEAR, 36f, 85f); trunk(36f)
                arms(142.9f, 26.9f)
                legs(216f, 216f, 125f)
                floor(85f, TOE_NEAR, TOE_FAR)
                box(79.6f, 8f, 4f, 82f)
            }
        }
        figure("bodyweight_push_up_rings") {
            // Hands on rings just above the floor, body in one line: arms straight, then the chest lowered between the rings.
            start {
                place(TOE_NEAR, 22f, 85f); trunk(59.3f)
                arms(-179.9f, -180f)
                legs(239.3f, 239.3f, 155f)
                floor(85f, TOE_NEAR, TOE_FAR)
                ring(63.5f, 8f, HAND_NEAR)
            }
            end {
                place(TOE_NEAR, 22f, 85f); trunk(80f)
                arms(-69.4f, 158.2f)
                legs(260f, 260f, 155f)
                floor(85f, TOE_NEAR, TOE_FAR)
                ring(63.5f, 8f, HAND_NEAR)
            }
        }
        figure("bodyweight_dip_rings") {
            // In a support on the rings, arms locked by the hips; then lowered until the shoulders are just below the elbows.
            start {
                place(HAND_NEAR, 52f, 50f); trunk(14f, 10f)
                arms(180f, 180f)
                legs(172f, 218f, 165f)
                ring(52f, 8f, HAND_NEAR)
            }
            end {
                place(HAND_NEAR, 52f, 50f); trunk(32f, 24f)
                arms(-86f, 150f)
                legs(166f, 220f, 165f)
                ring(52f, 8f, HAND_NEAR)
            }
        }
        figure("bodyweight_push_up_close_grip") {
            // Hands close under the chest, body in one line: arms straight, then lowered with the elbows tight to the sides.
            start {
                place(TOE_NEAR, 24f, 85f); trunk(67f)
                arms(-168.6f, 173.9f)
                legs(247f, 247f, 150f)
                floor(85f, HAND_NEAR, HAND_FAR, TOE_NEAR, TOE_FAR)
            }
            end {
                place(TOE_NEAR, 24f, 85f); trunk(84f)
                arms(-86.5f, 146.3f)
                legs(264f, 264f, 150f)
                floor(85f, HAND_NEAR, HAND_FAR, TOE_NEAR, TOE_FAR)
            }
        }
        figure("bodyweight_triceps_extension") {
            // Hands on a hip-high bar, body straight and leaning in: arms straight, then only the elbows bent, the head under the bar.
            start {
                place(TOE_NEAR, 22f, 85f); trunk(48f)
                arms(128.5f, 108.2f)
                legs(228f, 228f, 140f)
                floor(85f, TOE_NEAR, TOE_FAR)
                bar(72.1f, 58.2f, 12f)
            }
            end {
                place(TOE_NEAR, 22f, 85f); trunk(66f)
                arms(20f, 136.5f)
                legs(246f, 246f, 140f)
                floor(85f, TOE_NEAR, TOE_FAR)
                bar(72.1f, 58.2f, 12f)
            }
        }
        figure("bodyweight_wall_walk") {
            // A push-up position with the feet at the foot of the wall; then walked up into a handstand, chest to the wall.
            start {
                place(TOE_NEAR, 21.5f, 85f); trunk(66.9f)
                arms(180f, 180f)
                legs(246.9f, 246.9f, 155f)
                floor(85f, HAND_NEAR, HAND_FAR, TOE_NEAR, TOE_FAR)
                box(12f, 8f, 4f, 82f)
            }
            end {
                place(HAND_NEAR, 29f, 85f); trunk(174f, 180f)
                arms(180f, 180f)
                legs(-8f, -8f, -90f)
                floor(85f, HAND_NEAR, HAND_FAR)
                box(12f, 8f, 4f, 82f)
            }
        }
        figure("bodyweight_curl") {
            // Hanging under a low bar, palms up, heels on the floor: arms straight, then the body curled up by the elbows alone, forehead to the bar.
            start {
                place(ANKLE_NEAR, 82f, 85f); trunk(-67.4f, -72.4f)
                arms(57.5f, 57.5f)
                legs(112.6f, 112.6f, 22.6f)
                floor(85f, ANKLE_NEAR, ANKLE_FAR)
                bar(48f, 52f, 16f)
            }
            end {
                place(ANKLE_NEAR, 82f, 85f); trunk(-58f, -63f)
                arms(25.6f, 111.8f)
                legs(122f, 122f, 32f)
                floor(85f, ANKLE_NEAR, ANKLE_FAR)
                bar(48f, 52f, 16f)
            }
        }
        figure("bodyweight_plank_to_push_up") {
            // A forearm plank, body in one line; then up onto the hands, one at a time, arms straight.
            start {
                place(TOE_NEAR, 22f, 85f); trunk(82.3f)
                arms(180f, 90f)
                legs(262.3f, 262.3f, 160f)
                floor(85f, ELBOW_NEAR, ELBOW_FAR, HAND_NEAR, HAND_FAR, TOE_NEAR, TOE_FAR)
            }
            end {
                place(TOE_NEAR, 22f, 85f); trunk(67.1f)
                arms(180f, 180f)
                legs(247.1f, 247.1f, 160f)
                floor(85f, HAND_NEAR, HAND_FAR, TOE_NEAR, TOE_FAR)
            }
        }
        figure("bodyweight_pull_up_chest_to_bar") {
            // A dead hang; then pulled high, chest to the bar, elbows driven down and back.
            start {
                place(HAND_NEAR, 48f, 16f); trunk(-6f, -25f)
                arms(8f, 8f)
                legs(172f, 215f, 160f)
                bar(40f, 16f, 16f)
            }
            end {
                hip(48.2f, 36.3f); trunk(-16f, -6f)
                arms(-20f, 135.5f)
                legs(160f, 215f, 160f)
                bar(40f, 16f, 16f)
            }
        }
        figure("bodyweight_chin_up_close_grip") {
            // Palms facing you, hands close: a dead hang, then the chin over the bar, elbows close in front.
            start {
                place(HAND_NEAR, 48f, 16f); trunk(-6f, -25f)
                arms(8f, 8f)
                legs(172f, 215f, 160f)
                bar(40f, 16f, 16f)
            }
            end {
                place(HAND_NEAR, 48f, 16f); trunk(-6f, 4f)
                arms(128f, -16f)
                legs(165f, 215f, 160f)
                bar(40f, 16f, 16f)
            }
        }
        figure("bodyweight_scap_pull_up") {
            // A relaxed dead hang; then the shoulder blades pulled down, arms still straight, the chest lifted a little.
            start {
                place(HAND_NEAR, 48f, 16f); trunk(-2f, -22f)
                arms(4f, 4f)
                legs(176f, 212f, 160f)
                bar(40f, 16f, 16f)
            }
            end {
                place(HAND_NEAR, 48f, 16f); trunk(-22f, -10f)
                arms(26f, 26f)
                legs(164f, 214f, 160f)
                bar(40f, 16f, 16f)
            }
        }
        figure("bodyweight_muscle_up_bar") {
            // Pulled high from a hang, the bar at the chest; then the chest over the bar and pressed to straight arms, the bar at the hips.
            start {
                hip(49.6f, 66.4f); trunk(-14f, -4f)
                arms(-27.3f, 126.1f)
                legs(110f, 200f, 150f)
                bar(42f, 45f, 16f)
            }
            end {
                place(HAND_NEAR, 50f, 45f); trunk(14f, 10f)
                arms(186f, 186f)
                legs(170f, 200f, 160f)
                bar(42f, 45f, 16f)
            }
        }
        figure("bodyweight_muscle_up_rings") {
            // Pulled high on the rings in a false grip, rings at the chest; then rolled over them and pressed to straight arms.
            start {
                hip(49.6f, 66.4f); trunk(-14f, -4f)
                arms(-27.3f, 126.1f)
                legs(110f, 200f, 150f)
                ring(50f, 8f, HAND_NEAR)
            }
            end {
                place(HAND_NEAR, 50f, 45f); trunk(14f, 10f)
                arms(186f, 186f)
                legs(170f, 200f, 160f)
                ring(50f, 8f, HAND_NEAR)
            }
        }
        figure("bodyweight_muscle_up_jumping") {
            // Crouched under a low bar, hands on it; then jumped and pulled over it, pressed to straight arms.
            start {
                place(ANKLE_NEAR, 46f, 85f); trunk(30f, 20f)
                arms(122.6f, -11.6f)
                legs(100f, 205f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                bar(46f, 45f, 16f)
            }
            end {
                place(HAND_NEAR, 54f, 45f); trunk(14f, 10f)
                arms(186f, 186f)
                legs(170f, 200f, 160f)
                groundLine(90f)
                bar(46f, 45f, 16f)
            }
        }
        figure("bodyweight_pull_up_rings") {
            // Hanging from the rings, arms straight; then pulled up until the rings reach the chest.
            start {
                place(HAND_NEAR, 48f, 17f); trunk(-6f, -25f)
                arms(8f, 8f)
                legs(172f, 215f, 160f)
                ring(48f, 8f, HAND_NEAR)
            }
            end {
                place(HAND_NEAR, 48f, 17f); trunk(-12f, 2f)
                arms(132f, -18f)
                legs(165f, 215f, 160f)
                ring(48f, 8f, HAND_NEAR)
            }
        }
        figure("bodyweight_row_rings") {
            // Leaning back under the rings, heels down, body in one line: arms straight, then the rings pulled to the chest.
            start {
                place(ANKLE_NEAR, 82f, 85f); trunk(-62f, -67f)
                arms(46f, 46f)
                legs(118f, 118f, 28f)
                floor(85f, ANKLE_NEAR, ANKLE_FAR)
                ring(47f, 8f, HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 82f, 85f); trunk(-44f, -36f)
                arms(165f, 30f)
                legs(136f, 136f, 46f)
                floor(85f, ANKLE_NEAR, ANKLE_FAR)
                ring(47f, 8f, HAND_NEAR)
            }
        }
        figure("bodyweight_pull_up_towel") {
            // Hanging from two towels over the bar: arms straight, then pulled up until the hands reach the chin.
            start {
                place(HAND_NEAR, 48f, 19f); trunk(-6f, -25f)
                arms(6f, 6f)
                legs(168f, 225f, 160f)
                bar(40f, 10f, 16f)
                towel(48f, 10f, HAND_NEAR)
            }
            end {
                place(HAND_NEAR, 48f, 19f); trunk(-10f, 4f)
                arms(132f, -14f)
                legs(160f, 222f, 160f)
                bar(40f, 10f, 16f)
                towel(48f, 10f, HAND_NEAR)
            }
        }
        figure("bodyweight_row_towel") {
            // Leaning back under a bar, holding towels hung over it, heels down: arms straight, then the chest pulled up to the hands.
            start {
                place(ANKLE_NEAR, 82f, 85f); trunk(-62f, -67f)
                arms(50f, 50f)
                legs(118f, 118f, 28f)
                floor(85f, ANKLE_NEAR, ANKLE_FAR)
                bar(55f, 39.2f, 16f)
                towel(63f, 39.2f, HAND_NEAR)
            }
            end {
                place(ANKLE_NEAR, 82f, 85f); trunk(-31.7f, -23.7f)
                arms(195.5f, 67.5f)
                legs(148.3f, 148.3f, 58.3f)
                floor(85f, ANKLE_NEAR, ANKLE_FAR)
                bar(55f, 39.2f, 16f)
                towel(63f, 39.2f, HAND_NEAR)
            }
        }
        figure("bodyweight_back_extension_floor") {
            // Face down, arms along the sides: flat, then the chest lifted off the floor, hips and feet down.
            start {
                hip(52f, 85f); trunk(90f, 84f)
                arms(270f, 270f)
                legs(270f, 270f, 270f)
                floor(85f, HIP, SHOULDER, HAND_NEAR, HAND_FAR, KNEE_NEAR, KNEE_FAR, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
            }
            end {
                hip(52f, 85f); trunk(64f, 72f)
                arms(254f, 254f)
                legs(270f, 270f, 270f)
                floor(85f, HIP, KNEE_NEAR, KNEE_FAR, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
            }
        }
        figure("bodyweight_superman") {
            // Face down, arms reaching ahead: flat, then the arms, chest and legs lifted off the floor together.
            start {
                hip(48.2f, 85f); trunk(90f, 84f)
                arms(57.9f, 119.3f)
                legs(270f, 270f, 300f)
                floor(85f, HIP, SHOULDER, HAND_NEAR, HAND_FAR, KNEE_NEAR, KNEE_FAR, ANKLE_NEAR, ANKLE_FAR)
            }
            end {
                hip(48.2f, 85f); trunk(74f, 80f)
                arms(58f, 58f)
                legs(282f, 282f, 312f)
                floor(85f, HIP)
            }
        }
        figure("bodyweight_leg_curl_sliding") {
            // On the back, heels on sliders, hips up: legs nearly straight, then the heels pulled in toward the hips.
            start {
                hip(42.4f, 80.4f); trunk(-104f, -90f)
                arms(90f, 90f)
                legs(83.5f, 113.6f, 20f)
                floor(85f, SHOULDER, HAND_NEAR, HAND_FAR, ANKLE_NEAR, ANKLE_FAR)
                pad(ANKLE_NEAR, 180f, 3f, 2f)
            }
            end {
                place(SHOULDER, 24f, 85f); trunk(-140f, -90f)
                arms(90f, 90f)
                legs(86.5f, 166.2f, -10f)
                floor(85f, SHOULDER, HAND_NEAR, HAND_FAR, ANKLE_NEAR, ANKLE_FAR)
                pad(ANKLE_NEAR, 180f, 3f, 2f)
            }
        }
        figure("bodyweight_box_jump") {
            // A quarter squat in front of the box, arms swung back; then landed softly on top of it in a squat.
            start {
                place(ANKLE_NEAR, 30f, 85f); trunk(34f, 24f)
                arms(240f, 232f)
                legs(124f, 206f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                box(46f, 65f, 30f, 20f)
            }
            end {
                place(ANKLE_NEAR, 58f, 60f); trunk(30f, 18f)
                arms(80f, 96f)
                legs(108f, 208f, 90f)
                groundLine(90f)
                box(46f, 65f, 30f, 20f)
            }
        }
        figure("bodyweight_depth_jump") {
            // Standing at the edge of a low box; then stepped off and landed in a dip, arms back, ready to jump.
            start {
                place(ANKLE_NEAR, 28f, 70f); trunk(0f)
                arms(180f, 180f)
                legs(180f, 180f, 90f)
                groundLine(90f)
                box(14f, 75f, 24f, 10f)
            }
            end {
                place(ANKLE_NEAR, 60f, 85f); trunk(36f, 24f)
                arms(252f, 242f)
                legs(120f, 207f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                box(14f, 75f, 24f, 10f)
            }
        }
        figure("bodyweight_lateral_bound") {
            // From the front: landed on one leg, knee bent, the other leg off the floor; then bounded across onto the other leg.
            start {
                place(TOE_NEAR, 72f, 85f); trunk(14f)
                front()
                nearArm(150f, 160f); farArm(-120f, -140f)
                nearLeg(165f, 192f, 160f); farLeg(228f, 262f, 250f)
                floor(85f, TOE_NEAR)
            }
            end {
                place(TOE_FAR, 28f, 85f); trunk(-14f)
                front()
                nearArm(120f, 140f); farArm(-150f, -160f)
                nearLeg(132f, 98f, 110f); farLeg(195f, 168f, 200f)
                floor(85f, TOE_FAR)
            }
        }
        figure("bodyweight_lunge_jumping") {
            // In a lunge, one foot forward; then jumped and landed in a lunge with the other foot forward.
            start {
                place(ANKLE_NEAR, 58f, 85f); trunk(2f)
                nearArm(214f, 150f); farArm(150f, 100f)
                nearLeg(98f, 186f, 90f); farLeg(196f, 270f, 120f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, TOE_FAR)
            }
            end {
                place(ANKLE_FAR, 58f, 85f); trunk(2f)
                nearArm(150f, 100f); farArm(214f, 150f)
                nearLeg(196f, 270f, 120f); farLeg(98f, 186f, 90f)
                floor(85f, ANKLE_FAR, TOE_FAR, TOE_NEAR)
            }
        }
        figure("bodyweight_squat_chair") {
            // Standing in front of a chair; then sitting back until the hips rest on the seat, arms forward.
            start {
                place(ANKLE_NEAR, 52f, 85f); trunk(0f)
                arms(180f, 180f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                seat(31.5f, 75.9f, 16f)
            }
            end {
                place(ANKLE_NEAR, 52f, 85f); trunk(26f, 16f)
                arms(88f, 88f)
                legs(92f, 212f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
                seat(31.5f, 75.9f, 16f)
            }
        }
        figure("bodyweight_squat_half") {
            // Standing, feet flat; then a squat to about half depth, thighs above parallel, arms forward.
            start {
                place(ANKLE_NEAR, 44f, 85f); trunk(0f)
                arms(180f, 180f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
            }
            end {
                place(ANKLE_NEAR, 44f, 85f); trunk(16f, 10f)
                arms(90f, 90f)
                legs(130f, 206f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
            }
        }
        figure("bodyweight_lunge_shallow") {
            // A split stance, hands on the hips: tall, then both knees bent only part of the way, torso upright.
            start {
                place(ANKLE_NEAR, 58f, 85f); trunk(0f)
                arms(-135.4f, 133.5f)
                nearLeg(133.5f, 178.6f, 90f); farLeg(217.4f, 223.9f, 120f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, TOE_FAR)
            }
            end {
                place(ANKLE_NEAR, 58f, 85f); trunk(0f)
                arms(-135.4f, 133.5f)
                nearLeg(112f, 186f, 90f); farLeg(206f, 252.6f, 120f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, TOE_FAR)
            }
        }
        figure("bodyweight_cossack_squat") {
            // From the front, feet wide: standing tall, then sitting deep over one leg, the other leg straight with its toes up.
            start {
                hip(50f, 53.4f); trunk(0f)
                front()
                nearArm(105f, -116.9f); farArm(-105f, 116.9f)
                nearLeg(142.6f, 148.8f, 160f); farLeg(-142.6f, -148.8f, 200f)
                floor(85f, TOE_NEAR, TOE_FAR)
            }
            end {
                hip(61f, 71.4f); trunk(6f)
                front()
                nearArm(105f, -116.9f); farArm(-105f, 116.9f)
                nearLeg(70.2f, -149.8f, 160f); farLeg(-115.1f, -115.1f, 0f)
                floor(85f, TOE_NEAR, ANKLE_FAR)
            }
        }
        figure("bodyweight_step_up_poliquin") {
            // On one foot on a low step, the other foot hanging in front; then the standing knee bent forward until that heel taps the floor.
            start {
                place(ANKLE_NEAR, 46f, 76f); trunk(0f)
                arms(180f, 180f)
                nearLeg(180f, 180f, 100f); farLeg(150f, 174f, 100f)
                groundLine(90f)
                box(34f, 81f, 20f, 4f)
            }
            end {
                place(ANKLE_NEAR, 46f, 76f); trunk(16f)
                arms(150f, 150f)
                nearLeg(125f, 228f, 100f); farLeg(144.3f, 173.2f, 70f)
                floor(85f, ANKLE_FAR)
                box(34f, 81f, 20f, 4f)
            }
        }
        figure("bodyweight_prisoner_get_up") {
            // Standing, hands behind the head; then down on both knees, torso upright, before standing back up one leg at a time.
            start {
                place(ANKLE_NEAR, 46f, 85f); trunk(0f)
                arms(-60f, 45f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
            }
            end {
                place(KNEE_NEAR, 52f, 85f); trunk(0f)
                arms(-60f, 45f)
                legs(180f, 270f, 270f)
                floor(85f, KNEE_NEAR, ANKLE_NEAR, TOE_NEAR, KNEE_FAR, ANKLE_FAR, TOE_FAR)
            }
        }
        figure("bodyweight_hip_flexor_raise") {
            // Standing tall, hands on the hips; then one knee raised as high as it goes, above the hip.
            start {
                place(ANKLE_FAR, 46f, 85f); trunk(0f)
                arms(-135.4f, 133.5f)
                legs(180f, 180f, 90f)
                floor(85f, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
            }
            end {
                place(ANKLE_FAR, 46f, 85f); trunk(0f)
                arms(-135.4f, 133.5f)
                nearLeg(62f, 172f, 110f); farLeg(180f, 180f, 90f)
                floor(85f, ANKLE_FAR, TOE_FAR)
            }
        }
        figure("bodyweight_lunge_curtsy") {
            // From the front, hands at the chest: feet apart, then one leg stepped back and across behind the other, both knees bent.
            start {
                place(TOE_NEAR, 58f, 85f); trunk(0f)
                front()
                nearArm(105f, -116.9f); farArm(-105f, 116.9f)
                nearLeg(172f, 178f, 160f); farLeg(188f, 182f, 200f)
                floor(85f, TOE_NEAR, TOE_FAR)
            }
            end {
                hip(50f, 65f); trunk(0f)
                front()
                nearArm(105f, -116.9f); farArm(-105f, 116.9f)
                nearLeg(103.5f, -133.8f, 160f); farLeg(194.4f, 87.5f, 160f)
                floor(85f, TOE_NEAR, TOE_FAR)
            }
        }
        figure("bodyweight_donkey_kick") {
            // On hands and knees, back flat: then one knee, bent at 90°, lifted until the thigh is level and the sole faces the ceiling.
            start {
                place(KNEE_NEAR, 46f, 85f); trunk(72f, 82f)
                arms(151f, 151f)
                legs(180f, 270f, 270f)
                floor(85f, HAND_NEAR, HAND_FAR, KNEE_NEAR, ANKLE_NEAR, TOE_NEAR, KNEE_FAR, ANKLE_FAR, TOE_FAR)
            }
            end {
                place(KNEE_FAR, 46f, 85f); trunk(72f, 82f)
                arms(151f, 151f)
                nearLeg(-94f, -4f, -94f); farLeg(180f, 270f, 270f)
                floor(85f, HAND_NEAR, HAND_FAR, KNEE_FAR, ANKLE_FAR, TOE_FAR)
            }
        }
        figure("bodyweight_frog_pump") {
            // On the back, soles together near the hips, knees out: hips down, then driven up a short way by the glutes.
            start {
                hip(45f, 85f); trunk(-90f)
                arms(90f, 90f)
                legs(28f, 152f, 90f)
                floor(85f, SHOULDER, HIP, HAND_NEAR, HAND_FAR, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
            }
            end {
                hip(43.9f, 78.5f); trunk(-110f, -90f)
                arms(90f, 90f)
                legs(54.9f, 169f, 90f)
                floor(85f, SHOULDER, HAND_NEAR, HAND_FAR, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
            }
        }
        figure("bodyweight_hip_thrust_one_leg") {
            // Upper back on the bench, one foot planted, the other leg raised: hips low, then driven up level with the knee.
            start {
                place(ANKLE_NEAR, 66f, 85f); trunk(-62f, -60f)
                arms(162.6f, 71.5f)
                nearLeg(57f, 162f, 90f); farLeg(40f, 40f, -10f)
                floor(85f, ANKLE_NEAR, TOE_NEAR)
                bench(14f, 74f, 18f)
            }
            end {
                place(ANKLE_NEAR, 66f, 85f); trunk(-90f, -60f)
                arms(134.6f, 43.5f)
                nearLeg(90f, 180f, 90f); farLeg(80f, 80f, 0f)
                floor(85f, ANKLE_NEAR, TOE_NEAR)
                bench(14f, 74f, 18f)
            }
        }
        figure("bodyweight_calf_raise_donkey") {
            // Bent forward at the hips, hands on a support, the balls of the feet on a step: heels down, then high on the toes.
            start {
                place(TOE_NEAR, 24f, 78f); trunk(90f, 96f)
                arms(102.6f, -177.7f)
                legs(176f, 180f, 60f)
                box(21f, 83f, 16f, 7f)
                box(45.3f, 69.4f, 6f, 20.6f)
                groundLine(90f)
            }
            end {
                place(TOE_NEAR, 24f, 78f); trunk(90f, 96f)
                arms(146.5f, 165.2f)
                legs(176f, 180f, 140f)
                box(21f, 83f, 16f, 7f)
                box(45.3f, 69.4f, 6f, 20.6f)
                groundLine(90f)
            }
        }
        figure("bodyweight_heel_drop_eccentric") {
            // On the step, a hand on a post: up on both toes, then one foot lifted and the other heel lowered slowly below the step.
            start {
                place(TOE_NEAR, 46f, 78f); trunk(0f)
                nearArm(180f, 180f); farArm(135f, 100f)
                legs(180f, 180f, 140f)
                box(43f, 83f, 16f, 7f)
                box(64f, 26f, 4f, 64f)
                groundLine(90f)
            }
            end {
                place(TOE_NEAR, 46f, 78f); trunk(0f)
                nearArm(180f, 180f); farArm(135f, 100f)
                nearLeg(180f, 180f, 45f); farLeg(178f, 220f, 150f)
                box(43f, 83f, 16f, 7f)
                box(64f, 26f, 4f, 64f)
                groundLine(90f)
            }
        }
        figure("bodyweight_captains_chair_leg_raise") {
            // Forearms on the pads, back on the backrest, legs hanging: then the straight legs raised to hip height.
            start {
                hip(44f, 48f); trunk(0f)
                arms(180f, 90f)
                legs(178f, 180f, 162f)
                box(33f, 19f, 4f, 74f)
                bar(40f, 46f, 20f)
                groundLine(93f)
            }
            end {
                hip(44f, 48f); trunk(-3f)
                arms(180f, 90f)
                legs(90f, 90f, 10f)
                box(33f, 19f, 4f, 74f)
                bar(40f, 46f, 20f)
                groundLine(93f)
            }
        }
        figure("bodyweight_dragon_flag") {
            // Shoulders on the bench, hands gripping it behind the head: the body straight up, then lowered in one piece to just above the bench.
            start {
                hip(39.2f, 50.7f); trunk(196f, -90f)
                arms(-33.7f, -140.1f)
                legs(16f, 16f, -54f)
                bench(14f, 74f, 44f)
                groundLine(90f)
            }
            end {
                hip(52.4f, 64.4f); trunk(-104f, -90f)
                arms(-33.7f, -140.1f)
                legs(76f, 76f, 6f)
                bench(14f, 74f, 44f)
                groundLine(90f)
            }
        }
        figure("bodyweight_side_plank_dynamic") {
            // From the front, on one forearm, feet stacked: hips up in a straight line, then lowered nearly to the floor.
            start {
                hip(48.5f, 77.5f); trunk(76.3f)
                front()
                nearArm(180f, 90f); farArm(0f, 0f)
                legs(-103.6f, -103.6f, 270f)
                floor(85f, ELBOW_NEAR, HAND_NEAR, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
            }
            end {
                hip(52.3f, 85f); trunk(50.8f)
                front()
                nearArm(180f, 90f); farArm(0f, 0f)
                legs(-90f, -90f, 270f)
                floor(85f, ELBOW_NEAR, HAND_NEAR, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
            }
        }
        figure("bodyweight_hanging_sit_up") {
            // Hanging upside down by the knees from a bar, hands by the head: straight down, then the torso curled up toward the knees.
            start {
                hip(50f, 34f); trunk(180f)
                arms(263.7f, 113.4f)
                legs(0f, 100f, 10f)
                bar(44f, 18f, 12f)
            }
            end {
                hip(50f, 34f); trunk(-40f, -58f)
                arms(43.7f, -106.6f)
                legs(0f, 100f, 10f)
                bar(44f, 18f, 12f)
            }
        }
        figure("bodyweight_windshield_wiper_hanging") {
            // From the front, hanging from the bar, legs raised near it: swept to one side, then across to the other.
            start {
                place(HAND_NEAR, 57f, 12f); trunk(10f)
                front()
                nearArm(15f, 15f); farArm(-15f, -15f)
                legs(-48f, -48f, -48f)
                bar(30f, 12f, 40f)
            }
            end {
                place(HAND_NEAR, 57f, 12f); trunk(-10f)
                front()
                nearArm(15f, 15f); farArm(-15f, -15f)
                legs(48f, 48f, 48f)
                bar(30f, 12f, 40f)
            }
        }
        figure("bodyweight_windshield_wiper_lying") {
            // Seen from above, on the back, arms out: both straight legs lowered to one side, then over to the other.
            start {
                hip(54f, 50f); trunk(-90f)
                front()
                nearArm(180f, 180f); farArm(0f, 0f)
                legs(30f, 30f, 30f)
            }
            end {
                hip(54f, 50f); trunk(-90f)
                front()
                nearArm(180f, 180f); farArm(0f, 0f)
                legs(150f, 150f, 150f)
            }
        }
        figure("bodyweight_windshield_wiper_lying_bent_knee") {
            // Seen from above, on the back, arms out, knees bent: both knees lowered to one side, then over to the other.
            start {
                hip(50f, 50f); trunk(-90f)
                front()
                nearArm(180f, 180f); farArm(0f, 0f)
                legs(28f, 92f, 92f)
            }
            end {
                hip(50f, 50f); trunk(-90f)
                front()
                nearArm(180f, 180f); farArm(0f, 0f)
                legs(152f, 88f, 88f)
            }
        }
        figure("bodyweight_hollow_crunch") {
            // On the back in a hollow hold, arms overhead, shoulders and legs up; then knees and chest brought together.
            start {
                hip(55f, 85f); trunk(-74f, -70f)
                arms(-96f, -96f)
                legs(72f, 72f, 30f)
                floor(85f, HIP)
            }
            end {
                hip(55f, 85f); trunk(-40f, -30f)
                arms(32.8f, 115.7f)
                legs(-8f, 104f, 40f)
                floor(85f, HIP)
            }
        }
        figure("bodyweight_jackknife_sit_up") {
            // Lying flat, arms overhead: then the arms and straight legs raised together, hands reaching for the feet.
            start {
                hip(56f, 85f); trunk(-90f)
                arms(-90f, -90f)
                legs(90f, 90f, 0f)
                floor(85f, HIP, SHOULDER, HAND_NEAR, HAND_FAR, KNEE_NEAR, KNEE_FAR, ANKLE_NEAR, ANKLE_FAR)
            }
            end {
                hip(56f, 85f); trunk(-42f, -32f)
                arms(52f, 52f)
                legs(42f, 42f, 0f)
                floor(85f, HIP)
            }
        }
        figure("bodyweight_mountain_climber") {
            // In a push-up position: one knee driven toward the chest, then the legs switched.
            start {
                place(HAND_NEAR, 70f, 85f); trunk(66.9f)
                arms(180f, 180f)
                nearLeg(120f, 250f, 120f); farLeg(246.9f, 246.9f, 155f)
                floor(85f, HAND_NEAR, HAND_FAR, TOE_FAR)
            }
            end {
                place(HAND_NEAR, 70f, 85f); trunk(66.9f)
                arms(180f, 180f)
                nearLeg(246.9f, 246.9f, 155f); farLeg(120f, 250f, 120f)
                floor(85f, HAND_NEAR, HAND_FAR, TOE_NEAR)
            }
        }
        figure("bodyweight_crunch_oblique") {
            // On the back, knees dropped to one side, hands by the head: flat, then the shoulders curled up.
            start {
                hip(50f, 85f); trunk(-90f)
                arms(-6.3f, -156.6f)
                legs(69.6f, 110.4f, 90f)
                floor(85f, HIP, SHOULDER, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
            }
            end {
                hip(50f, 85f); trunk(-60f, -42f)
                arms(41.7f, -108.6f)
                legs(69.6f, 110.4f, 90f)
                floor(85f, HIP, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
            }
        }
        figure("bodyweight_sit_up_oblique") {
            // On the back, knees bent, hands by the head: lying, then sitting up with a turn, one elbow toward the opposite knee.
            start {
                hip(54f, 85f); trunk(-90f)
                arms(-6.3f, -156.6f)
                legs(40f, 140f, 90f)
                floor(85f, HIP, SHOULDER, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
            }
            end {
                hip(54f, 85f); trunk(-8f, 10f)
                nearArm(115f, -58f); farArm(95.7f, -54.6f)
                legs(40f, 140f, 90f)
                floor(85f, HIP, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
            }
        }
        figure("bodyweight_plank_leg_lift") {
            // A forearm plank, body in one line; then one straight leg lifted a little above hip height.
            start {
                place(TOE_NEAR, 22f, 85f); trunk(82.3f)
                arms(180f, 90f)
                legs(262.3f, 262.3f, 160f)
                floor(85f, ELBOW_NEAR, ELBOW_FAR, HAND_NEAR, HAND_FAR, TOE_NEAR, TOE_FAR)
            }
            end {
                place(TOE_FAR, 22f, 85f); trunk(82.3f)
                arms(180f, 90f)
                nearLeg(280.3f, 280.3f, 178f); farLeg(262.3f, 262.3f, 160f)
                floor(85f, ELBOW_NEAR, ELBOW_FAR, HAND_NEAR, HAND_FAR, TOE_FAR)
            }
        }
        figure("bodyweight_plank_shoulder_tap") {
            // In a push-up position: both hands down, then one hand lifted to tap the opposite shoulder.
            start {
                place(HAND_NEAR, 70f, 85f); trunk(66.9f)
                arms(180f, 180f)
                legs(246.9f, 246.9f, 155f)
                floor(85f, HAND_NEAR, HAND_FAR, TOE_NEAR, TOE_FAR)
            }
            end {
                place(HAND_FAR, 70f, 85f); trunk(66.9f)
                nearArm(265.3f, 94.5f); farArm(180f, 180f)
                legs(246.9f, 246.9f, 155f)
                floor(85f, HAND_FAR, TOE_NEAR, TOE_FAR)
            }
        }
        figure("bodyweight_russian_twist") {
            // From the front, seated with the knees up and the torso leaning back: hands together by one hip, then turned to the other.
            start {
                hip(50f, 85f); trunk(-10f)
                front()
                arms(-84.1f, 174.5f)
                nearLeg(25.9f, 154.1f, 90f); farLeg(-25.9f, -154.1f, 270f)
                floor(85f, HIP, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
            }
            end {
                hip(50f, 85f); trunk(10f)
                front()
                arms(84.1f, -174.5f)
                nearLeg(25.9f, 154.1f, 90f); farLeg(-25.9f, -154.1f, 270f)
                floor(85f, HIP, ANKLE_NEAR, TOE_NEAR, ANKLE_FAR, TOE_FAR)
            }
        }
    }
}
