package com.biraj.engine

import android.app.Activity
import android.os.Bundle
import android.opengl.GLSurfaceView

class MainActivity : Activity() {

    private lateinit var glView: GLSurfaceView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        glView = GLSurfaceView(this)

        glView.setEGLContextClientVersion(2)

        glView.setRenderer(EngineRenderer())

        glView.renderMode =
            GLSurfaceView.RENDERMODE_CONTINUOUSLY

        setContentView(glView)
    }

    override fun onPause() {
        super.onPause()
        glView.onPause()
    }

    override fun onResume() {
        super.onResume()
        glView.onResume()
    }
}