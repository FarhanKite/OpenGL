package com.raywenderlich.opengl01

import android.opengl.GLSurfaceView
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.view.WindowCompat.enableEdgeToEdge
import com.raywenderlich.opengl01.ui.theme.OpenGL01Theme

class MainActivity : ComponentActivity() {
    private lateinit var glView: GLSurfaceView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            OpenGLView()
        }
    }
}

@Composable
fun OpenGLView(modifier: Modifier = Modifier) {
    AndroidView(factory = { context ->
        MyGLSurfaceView(context)
//        GLSurfaceView(context).apply {
//            setEGLContextClientVersion(2)
//            setRenderer(MyGLRenderer())
//            renderMode = GLSurfaceView.RENDERMODE_CONTINUOUSLY
//        }
    }, modifier = modifier)
}