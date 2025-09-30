package com.saimedev.sample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.clipkit.core.ClipKitDownloader
import com.clipkit.core.network.ApiResponse
import com.clipkit.domain.model.Video
import com.saimedev.sample.theme.ClipKitTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ClipKitTheme {
                VideoDownloaderScreen()
            }
        }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun VideoDownloaderScreen() {
    val clipKitDownloader = ClipKitDownloader()
    var url by remember { mutableStateOf("") }
    var video by remember { mutableStateOf<ApiResponse<Video>>(ApiResponse.Idle()) }
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .safeContentPadding()
            .fillMaxSize()
            .padding(16.dp),
       // verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = url,
            onValueChange = { url = it },
            label = { Text("Video URL") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                scope.launch {
                    video = ApiResponse.Loading()
                    video = clipKitDownloader.downloadVideo(url)

                }
            }, modifier = Modifier.fillMaxWidth()
        ) {
            Text("Download")
        }

        Spacer(modifier = Modifier.padding(20.dp))

        when (video) {
            is ApiResponse.Idle -> Text("Enter URL")
            is ApiResponse.Loading -> CircularProgressIndicator()
            is ApiResponse.Failure -> Text(text = video.error ?: "Error")
            is ApiResponse.Success -> video.data?.let { videoData ->

                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = videoData.title)
                    GlideImage(
                        modifier = Modifier.size(200.dp),
                        model = videoData.quality.firstOrNull()?.qualityUrl?.takeIf { it.isNotEmpty() },
                        contentDescription = "Video Thumbnail"
                    )
                    for (quality in videoData.quality) {
                        Button(onClick = {}) {
                            Text(text = "Download Quality: ${videoData.quality.firstOrNull()?.qualityName.takeIf { it?.isNotEmpty() == true } ?: "Quality"}")
                        }
                    }
                }
            }
        }
    }





}
