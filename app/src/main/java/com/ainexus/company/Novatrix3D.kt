package com.ainexus.company

import io.github.sceneview.SceneView
import io.github.sceneview.math.Position
import io.github.sceneview.math.Size
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun Novatrix3DScene(modifier: Modifier = Modifier) {
    SceneView(
        modifier = modifier,
        autoFitContent = true
    ) {
        val dark = remember(materialLoader) {
            materialLoader.createColorInstance(
                androidx.compose.ui.graphics.Color(0xFF071321),
                metallic = 0.25f, roughness = 0.4f
            )
        }
        val blue = remember(materialLoader) {
            materialLoader.createColorInstance(
                androidx.compose.ui.graphics.Color(0xFF123B5A),
                metallic = 0.3f, roughness = 0.35f
            )
        }
        val cyanMat = remember(materialLoader) {
            materialLoader.createColorInstance(
                androidx.compose.ui.graphics.Color(0xFF20CBE0),
                metallic = 0.15f, roughness = 0.25f
            )
        }
        val floor = remember(materialLoader) {
            materialLoader.createColorInstance(
                androidx.compose.ui.graphics.Color(0xFF0A1726),
                metallic = 0f, roughness = 0.8f
            )
        }

        CubeNode(
            size = Size(x = 7.5f, y = 0.18f, z = 5.5f),
            position = Position(x = 0f, y = -1.25f, z = 0f),
            materialInstance = floor
        )
        CubeNode(
            size = Size(x = 2.7f, y = 2.8f, z = 2.2f),
            position = Position(x = 0f, y = 0.05f, z = 0f),
            materialInstance = dark
        )
        CubeNode(
            size = Size(x = 1.55f, y = 2.15f, z = 2f),
            position = Position(x = -2.05f, y = -0.25f, z = 0f),
            materialInstance = blue
        )
        CubeNode(
            size = Size(x = 1.55f, y = 2.15f, z = 2f),
            position = Position(x = 2.05f, y = -0.25f, z = 0f),
            materialInstance = blue
        )
        CubeNode(
            size = Size(x = 2.15f, y = 1.65f, z = 0.06f),
            position = Position(x = 0f, y = 0.12f, z = 1.14f),
            materialInstance = cyanMat
        )
        CubeNode(
            size = Size(x = 0.09f, y = 2.55f, z = 0.09f),
            position = Position(x = -1.25f, y = 0.05f, z = 1.12f),
            materialInstance = cyanMat
        )
        CubeNode(
            size = Size(x = 0.09f, y = 2.55f, z = 0.09f),
            position = Position(x = 1.25f, y = 0.05f, z = 1.12f),
            materialInstance = cyanMat
        )
        CubeNode(
            size = Size(x = 1.5f, y = 0.12f, z = 2.3f),
            position = Position(x = 0f, y = 1.52f, z = 0f),
            materialInstance = blue
        )
        CubeNode(
            size = Size(x = 0.12f, y = 0.65f, z = 0.12f),
            position = Position(x = 0f, y = 1.9f, z = 0f),
            materialInstance = cyanMat
        )


        // NOVATRIX_EXTERIOR_V2

        // إطار الواجهة الزجاجية الخارجية
        CubeNode(Size(2.95f, 0.10f, 0.16f), Position(0f, 1.38f, 1.28f), materialInstance = blue)
        CubeNode(Size(2.95f, 0.10f, 0.16f), Position(0f, -0.78f, 1.28f), materialInstance = blue)
        CubeNode(Size(0.12f, 2.15f, 0.16f), Position(-1.43f, 0.30f, 1.28f), materialInstance = cyanMat)
        CubeNode(Size(0.12f, 2.15f, 0.16f), Position(1.43f, 0.30f, 1.28f), materialInstance = cyanMat)

        // طبقات زجاجية على الجناحين
        CubeNode(Size(1.35f, 1.62f, 0.045f), Position(-2.05f, -0.18f, 1.12f), materialInstance = cyanMat)
        CubeNode(Size(1.35f, 1.62f, 0.045f), Position(2.05f, -0.18f, 1.12f), materialInstance = cyanMat)

        // زعانف معمارية جانبية
        CubeNode(Size(0.10f, 2.30f, 0.18f), Position(-2.90f, -0.05f, 0.92f), materialInstance = blue)
        CubeNode(Size(0.10f, 2.30f, 0.18f), Position(2.90f, -0.05f, 0.92f), materialInstance = blue)

        // شريط إضاءة فوق المدخل
        CubeNode(Size(1.95f, 0.045f, 0.08f), Position(0f, -0.91f, 1.82f), materialInstance = cyanMat)

        // منصة خارجية محيطة بالمدخل
        CubeNode(Size(3.35f, 0.12f, 0.85f), Position(0f, -1.32f, 2.95f), materialInstance = dark)
        CubeNode(Size(3.10f, 0.035f, 0.045f), Position(0f, -1.24f, 3.28f), materialInstance = cyanMat)

        // Glass facade and floor divisions
        CubeNode(size = Size(x = 2.62f, y = 0.10f, z = 0.12f), position = Position(x = 0f, y = -0.55f, z = 1.16f), materialInstance = blue)
        CubeNode(size = Size(x = 2.62f, y = 0.10f, z = 0.12f), position = Position(x = 0f, y = 0.42f, z = 1.16f), materialInstance = blue)
        CubeNode(size = Size(x = 2.62f, y = 0.10f, z = 0.12f), position = Position(x = 0f, y = 1.12f, z = 1.16f), materialInstance = blue)
        CubeNode(size = Size(x = 0.10f, y = 2.45f, z = 0.13f), position = Position(x = -0.82f, y = 0.05f, z = 1.17f), materialInstance = cyanMat)
        CubeNode(size = Size(x = 0.10f, y = 2.45f, z = 0.13f), position = Position(x = 0.82f, y = 0.05f, z = 1.17f), materialInstance = cyanMat)

        // Side wing windows and roof ledges
        CubeNode(size = Size(x = 1.28f, y = 1.45f, z = 0.08f), position = Position(x = -2.05f, y = -0.20f, z = 1.04f), materialInstance = cyanMat)
        CubeNode(size = Size(x = 1.28f, y = 1.45f, z = 0.08f), position = Position(x = 2.05f, y = -0.20f, z = 1.04f), materialInstance = cyanMat)
        CubeNode(size = Size(x = 1.72f, y = 0.14f, z = 2.22f), position = Position(x = -2.05f, y = 0.88f, z = 0f), materialInstance = dark)
        CubeNode(size = Size(x = 1.72f, y = 0.14f, z = 2.22f), position = Position(x = 2.05f, y = 0.88f, z = 0f), materialInstance = dark)

        // Main entrance canopy, pillars and steps
        CubeNode(size = Size(x = 1.55f, y = 0.16f, z = 0.72f), position = Position(x = 0f, y = -1.02f, z = 1.43f), materialInstance = blue)
        CubeNode(size = Size(x = 0.12f, y = 0.62f, z = 0.14f), position = Position(x = -0.66f, y = -1.30f, z = 1.65f), materialInstance = cyanMat)
        CubeNode(size = Size(x = 0.12f, y = 0.62f, z = 0.14f), position = Position(x = 0.66f, y = -1.30f, z = 1.65f), materialInstance = cyanMat)
        CubeNode(size = Size(x = 1.85f, y = 0.12f, z = 0.58f), position = Position(x = 0f, y = -1.34f, z = 1.55f), materialInstance = blue)
        CubeNode(size = Size(x = 2.9f, y = 0.08f, z = 2.45f), position = Position(x = 0f, y = 1.02f, z = 0f), materialInstance = dark)

        // Grand entrance stairs
        CubeNode(size = Size(x = 1.95f, y = 0.14f, z = 0.42f), position = Position(x = 0f, y = -1.08f, z = 1.92f), materialInstance = blue)
        CubeNode(size = Size(x = 2.15f, y = 0.12f, z = 0.42f), position = Position(x = 0f, y = -1.13f, z = 2.32f), materialInstance = blue)
        CubeNode(size = Size(x = 2.35f, y = 0.10f, z = 0.32f), position = Position(x = 0f, y = -1.17f, z = 2.66f), materialInstance = blue)

        // Illuminated walkway edges
        CubeNode(size = Size(x = 0.045f, y = 0.035f, z = 1.45f), position = Position(x = -1.28f, y = -1.14f, z = 2.00f), materialInstance = cyanMat)
        CubeNode(size = Size(x = 0.045f, y = 0.035f, z = 1.45f), position = Position(x = 1.28f, y = -1.14f, z = 2.00f), materialInstance = cyanMat)

        // Entrance lighting pillars
        CubeNode(size = Size(x = 0.13f, y = 0.75f, z = 0.13f), position = Position(x = -1.48f, y = -0.78f, z = 2.05f), materialInstance = cyanMat)
        CubeNode(size = Size(x = 0.13f, y = 0.75f, z = 0.13f), position = Position(x = 1.48f, y = -0.78f, z = 2.05f), materialInstance = cyanMat)
    }
}


@Composable
fun NovatrixInteriorScene(modifier: Modifier = Modifier) {
    SceneView(
        modifier = modifier,
        autoFitContent = true
    ) {
        val floor = remember(materialLoader) {
            materialLoader.createColorInstance(Color(0xFF10243A), metallic = 0f, roughness = 0.8f)
        }
        val wall = remember(materialLoader) {
            materialLoader.createColorInstance(Color(0xFF1A3B55), metallic = 0.15f, roughness = 0.55f)
        }
        val desk = remember(materialLoader) {
            materialLoader.createColorInstance(Color(0xFF263D52), metallic = 0.25f, roughness = 0.45f)
        }
        val cyanMat = remember(materialLoader) {
            materialLoader.createColorInstance(Color(0xFF20CBE0), metallic = 0.2f, roughness = 0.3f)
        }

        val uniformMat = remember(materialLoader) {
            materialLoader.createColorInstance(Color(0xFF087FA8), metallic = 0.15f, roughness = 0.5f)
        }
        val skinMat = remember(materialLoader) {
            materialLoader.createColorInstance(Color(0xFFD9A47D), metallic = 0f, roughness = 0.8f)
        }

        // أرضية المقر
        CubeNode(
            size = Size(8f, 0.16f, 7f),
            position = Position(0f, -1.1f, 0f),
            materialInstance = floor
        )

        // الجدار الخلفي والجدران الجانبية
        CubeNode(Size(8f, 2.4f, 0.16f), Position(0f, 0.1f, -3.4f), materialInstance = wall)
        CubeNode(Size(0.16f, 2.4f, 7f), Position(-3.9f, 0.1f, 0f), materialInstance = wall)
        CubeNode(Size(0.16f, 2.4f, 7f), Position(3.9f, 0.1f, 0f), materialInstance = wall)


        // NOVATRIX_ARCHITECTURE_V1

        // أعمدة معمارية داخلية
        CubeNode(Size(0.22f, 2.2f, 0.22f), Position(-3.55f, 0f, -2.65f), materialInstance = wall)
        CubeNode(Size(0.22f, 2.2f, 0.22f), Position(3.55f, 0f, -2.65f), materialInstance = wall)
        CubeNode(Size(0.22f, 2.2f, 0.22f), Position(-3.55f, 0f, 2.65f), materialInstance = wall)
        CubeNode(Size(0.22f, 2.2f, 0.22f), Position(3.55f, 0f, 2.65f), materialInstance = wall)

        // إطار السقف المفتوح
        CubeNode(Size(7.5f, 0.12f, 0.14f), Position(0f, 1.18f, -3.25f), materialInstance = wall)
        CubeNode(Size(7.5f, 0.12f, 0.14f), Position(0f, 1.18f, 3.25f), materialInstance = wall)
        CubeNode(Size(0.14f, 0.12f, 6.4f), Position(-3.72f, 1.18f, 0f), materialInstance = wall)
        CubeNode(Size(0.14f, 0.12f, 6.4f), Position(3.72f, 1.18f, 0f), materialInstance = wall)

        // إضاءة محيطية علوية
        CubeNode(Size(6.8f, 0.035f, 0.035f), Position(0f, 0.95f, -3.28f), materialInstance = cyanMat)
        CubeNode(Size(6.8f, 0.035f, 0.035f), Position(0f, 0.95f, 3.28f), materialInstance = cyanMat)
        CubeNode(Size(0.035f, 0.035f, 5.8f), Position(-3.78f, 0.95f, 0f), materialInstance = cyanMat)
        CubeNode(Size(0.035f, 0.035f, 5.8f), Position(3.78f, 0.95f, 0f), materialInstance = cyanMat)

        // فواصل داخلية بين مناطق العمل
        CubeNode(Size(0.10f, 1.1f, 2.4f), Position(-1.3f, -0.55f, -1.8f), materialInstance = cyanMat)
        CubeNode(Size(0.10f, 1.1f, 2.4f), Position(1.3f, -0.55f, -1.8f), materialInstance = cyanMat)
        CubeNode(Size(2.5f, 1.1f, 0.10f), Position(-2.55f, -0.55f, 0.2f), materialInstance = wall)
        CubeNode(Size(2.5f, 1.1f, 0.10f), Position(2.55f, -0.55f, 0.2f), materialInstance = wall)

        // مكتب الاستقبال الأمامي
        CubeNode(Size(2.0f, 0.35f, 0.65f), Position(0f, -0.72f, 2.35f), materialInstance = desk)
        CubeNode(Size(1.5f, 0.06f, 0.08f), Position(0f, -0.50f, 2.35f), materialInstance = cyanMat)

        // ستة مكاتب للأقسام
        CubeNode(Size(1.15f, 0.18f, 0.65f), Position(-2.35f, -0.65f, -2.25f), materialInstance = desk)
        CubeNode(Size(1.15f, 0.18f, 0.65f), Position(0f, -0.65f, -2.25f), materialInstance = desk)
        CubeNode(Size(1.15f, 0.18f, 0.65f), Position(2.35f, -0.65f, -2.25f), materialInstance = desk)
        CubeNode(Size(1.15f, 0.18f, 0.65f), Position(-2.35f, -0.65f, 0.45f), materialInstance = desk)
        CubeNode(Size(1.15f, 0.18f, 0.65f), Position(0f, -0.65f, 0.45f), materialInstance = desk)
        CubeNode(Size(1.15f, 0.18f, 0.65f), Position(2.35f, -0.65f, 0.45f), materialInstance = desk)

        // شاشات العمل
        CubeNode(Size(0.48f, 0.38f, 0.06f), Position(-2.35f, -0.35f, -2.48f), materialInstance = cyanMat)
        CubeNode(Size(0.48f, 0.38f, 0.06f), Position(0f, -0.35f, -2.48f), materialInstance = cyanMat)
        CubeNode(Size(0.48f, 0.38f, 0.06f), Position(2.35f, -0.35f, -2.48f), materialInstance = cyanMat)
        CubeNode(Size(0.48f, 0.38f, 0.06f), Position(-2.35f, -0.35f, 0.22f), materialInstance = cyanMat)
        CubeNode(Size(0.48f, 0.38f, 0.06f), Position(0f, -0.35f, 0.22f), materialInstance = cyanMat)
        CubeNode(Size(0.48f, 0.38f, 0.06f), Position(2.35f, -0.35f, 0.22f), materialInstance = cyanMat)

        // 18 موظفاً: مجسمات أولية بأجسام ورؤوس
        val employeePositions = listOf(
            Triple(-2.8f, -1.15f, -1.25f),
            Triple(-2.35f, -1.15f, -1.25f),
            Triple(-1.9f, -1.15f, -1.25f),
            Triple(-0.45f, -1.15f, -1.25f),
            Triple(0f, -1.15f, -1.25f),
            Triple(0.45f, -1.15f, -1.25f),
            Triple(1.9f, -1.15f, -1.25f),
            Triple(2.35f, -1.15f, -1.25f),
            Triple(2.8f, -1.15f, -1.25f),
            Triple(-2.8f, -1.15f, 1.35f),
            Triple(-2.35f, -1.15f, 1.35f),
            Triple(-1.9f, -1.15f, 1.35f),
            Triple(-0.45f, -1.15f, 1.35f),
            Triple(0f, -1.15f, 1.35f),
            Triple(0.45f, -1.15f, 1.35f),
            Triple(1.9f, -1.15f, 1.35f),
            Triple(2.35f, -1.15f, 1.35f),
            Triple(2.8f, -1.15f, 1.35f)
        )

        // 18 human-shaped employee models
        employeePositions.forEach { (x, y, z) ->
            // Legs
            CubeNode(
                size = Size(0.15f, 0.42f, 0.16f),
                position = Position(x - 0.09f, -0.81f, z),
                materialInstance = uniformMat
            )
            CubeNode(
                size = Size(0.15f, 0.42f, 0.16f),
                position = Position(x + 0.09f, -0.81f, z),
                materialInstance = uniformMat
            )

            // Torso
            CubeNode(
                size = Size(0.38f, 0.50f, 0.22f),
                position = Position(x, -0.36f, z),
                materialInstance = uniformMat
            )

            // Arms
            CubeNode(
                size = Size(0.12f, 0.42f, 0.14f),
                position = Position(x - 0.25f, -0.38f, z),
                materialInstance = uniformMat
            )
            CubeNode(
                size = Size(0.12f, 0.42f, 0.14f),
                position = Position(x + 0.25f, -0.38f, z),
                materialInstance = uniformMat
            )

            // Head
            CubeNode(
                size = Size(0.22f, 0.24f, 0.22f),
                position = Position(x, 0.00f, z),
                materialInstance = skinMat
            )
        }
    }
}

