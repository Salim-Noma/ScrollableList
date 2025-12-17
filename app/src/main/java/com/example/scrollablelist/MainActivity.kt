package com.example.scrollablelist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.scrollablelist.ui.theme.ScrollableListTheme // update your theme package

// Data class
data class ImageItem(
    val title: String,
    val description: String,
    val imageRes: Int
)

// Sample image list
val imageList = listOf(
    ImageItem("Image 1", "Description for image 1", R.drawable.pic1),
    ImageItem("Image 2", "Description for image 2", R.drawable.pic2),
    ImageItem("Image 3", "Description for image 3", R.drawable.pic3),
    ImageItem("Image 4", "Description for image 4", R.drawable.pic4),
    ImageItem("Image 5", "Description for image 5", R.drawable.pic5),
    ImageItem("Image 6", "Description for image 6", R.drawable.pic6),
    ImageItem("Image 7", "Description for image 7", R.drawable.pic7),
    ImageItem("Image 8", "Description for image 8", R.drawable.pic8),
    ImageItem("Image 9", "Description for image 9", R.drawable.pic9),
    ImageItem("Image 10", "Description for image 10", R.drawable.pic10)
)

// Single ImageListScreen function with modifier
@Composable
fun ImageListScreen(
    items: List<ImageItem>,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items) { item ->
            ImageListItem(item)
        }
    }
}

// Composable for a single item
@Composable
fun ImageListItem(item: ImageItem) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(item.imageRes),
            contentDescription = item.title,
            modifier = Modifier.size(80.dp),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.width(16.dp))

        Column {
            Text(text = item.title)
            Text(text = item.description)
        }
    }
}

// Greeting composable (optional)
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ScrollableListTheme {
        Greeting("Android")
    }
}

// MainActivity
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ScrollableListTheme {
                Scaffold { paddingValues ->
                    ImageListScreen(
                        items = imageList,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues)
                    )
                }
            }
        }
    }
}
