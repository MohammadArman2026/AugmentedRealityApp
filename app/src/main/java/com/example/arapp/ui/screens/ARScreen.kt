package com.example.arapp.ui.screens

import android.view.MotionEvent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.google.ar.core.Config
import com.google.ar.core.Frame
import com.google.ar.core.TrackingFailureReason
import io.github.sceneview.ar.ARScene
import io.github.sceneview.ar.arcore.createAnchorOrNull
import io.github.sceneview.ar.arcore.isValid
import io.github.sceneview.ar.node.AnchorNode
import io.github.sceneview.ar.rememberARCameraNode
import io.github.sceneview.model.ModelInstance
import io.github.sceneview.node.ModelNode
import io.github.sceneview.node.Node
import io.github.sceneview.rememberCollisionSystem
import io.github.sceneview.rememberEngine
import io.github.sceneview.rememberMaterialLoader
import io.github.sceneview.rememberModelLoader
import io.github.sceneview.rememberNodes
import io.github.sceneview.rememberOnGestureListener
import io.github.sceneview.rememberView

@Composable
fun ARScreen(drill: String) {
    val engine = rememberEngine()
    val modelLoader = rememberModelLoader(engine = engine)
    val materialLoader = rememberMaterialLoader(engine = engine)
    val cameraNode = rememberARCameraNode(engine = engine)
    val childNodes = rememberNodes()
    val view = rememberView(engine = engine)
    val collisionSystem = rememberCollisionSystem(view = view)
    val planeRenderer = remember {
        mutableStateOf(true)
    }
//    val modelInstance=remember {
//        mutableStateOf<ModelInstance?>(null)
//    }
    val trackingFailureReason = remember {
        mutableStateOf<TrackingFailureReason?>(null)
    }
    val frame = remember {
        mutableStateOf<Frame?>(null)
    }

    val placedModelNode = remember { mutableStateOf<Node?>(null) }



    ARScene(
        modifier = Modifier.fillMaxSize(),
        childNodes = childNodes,
        engine = engine,
        view = view,
        modelLoader = modelLoader,
        collisionSystem = collisionSystem,
        planeRenderer = planeRenderer.value,
        cameraNode = cameraNode,
        materialLoader = materialLoader,

        onTrackingFailureChanged = { reason ->
            trackingFailureReason.value = reason
        },

        onSessionUpdated = { _, upDatedFrame ->
            frame.value = upDatedFrame
        },

        sessionConfiguration = { session, config ->
            config.depthMode = when (session.isDepthModeSupported(Config.DepthMode.AUTOMATIC)) {
                true -> Config.DepthMode.AUTOMATIC
                else -> Config.DepthMode.DISABLED
            }
            config.lightEstimationMode = Config.LightEstimationMode.ENVIRONMENTAL_HDR
        },

        onGestureListener = rememberOnGestureListener(
            onSingleTapConfirmed = { motionEvent: MotionEvent, node: Node? ->

                if (node == null) {
                    val hitTestResult = frame.value?.hitTest(motionEvent.x, motionEvent.y)
                    hitTestResult?.firstOrNull {
                        it.isValid(
                            depthPoint = false,
                            point = false
                        )
                    }?.createAnchorOrNull()?.let { anchor ->

                        // 1️⃣ Remove the old model if exists (only one model allowed)
                        placedModelNode.value?.let { oldNode ->
                            childNodes.remove(oldNode)
                            oldNode.destroy() // Free resources
                        }

                        val anchorNode = AnchorNode(engine, anchor)

                        // 3️⃣ Load model instance from assets (drill is your filename)
                        val modelInstance: ModelInstance = modelLoader
                            .createInstancedModel(getModelPath(drill), 1)
                            .first()

                        // 4️⃣ Create ModelNode and attach to anchor
                        val modelNode = ModelNode(
                            modelInstance = modelInstance,
                            scaleToUnits = 0.3f // Scale to ~20 cm
                        ).apply {
                            isEditable = true // Optional: allow gestures
                        }

                        // Add model node to anchor
                        anchorNode.addChildNode(modelNode)

                        placedModelNode.value = anchorNode
                        childNodes += anchorNode
                    }
                }
            }
        )
    )
}

fun getModelPath(drill: String): String{
    return if(drill=="drill1"){
        "models/outline_cube.glb"
    }else if(drill=="drill2"){
        "models/sphere.glb"
    }else{
        "models/cone.glb"
    }
}