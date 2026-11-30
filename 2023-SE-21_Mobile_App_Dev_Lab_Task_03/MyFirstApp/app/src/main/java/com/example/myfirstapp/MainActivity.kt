
package com.example.myfirstapp

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myfirstapp.ui.theme.MyFirstAppTheme
import androidx.compose.foundation.background
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyFirstAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        RegistrationScreen()
                    }
                }
            }
        }
    }
}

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
    MyFirstAppTheme {
        Greeting("Android")
    }
}


@Composable
fun EventSummary(
    title: String,
    venue: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(text = title)
        Text(text = venue)
    }
}


@Preview(showBackground = true)
@Composable
fun WorkshopEventPreview() {
    EventSummary(
        title = "Annual Technology Workshop",
        venue = "Software Engineering Department"
    )
}


@Preview(showBackground = true)
@Composable
fun SportsEventPreview() {
    EventSummary(
        title = "University Sports Day",
        venue = "University Sports Ground"
    )
}


@Composable
fun CampusEventCard(
    title: String,
    date: String,
    venue: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 2.dp
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.img),
                contentDescription = "Students participating in a university technology workshop",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(96.dp)
                    .clip(RoundedCornerShape(12.dp))
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = date,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Text(
                    text = venue,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}


@Preview(
    name = "Normal Width - 360dp",
    showBackground = true,
    widthDp = 360
)
@Composable
fun CampusEventCardNormalPreview() {
    MyFirstAppTheme {
        CampusEventCard(
            title = "Annual Technology Workshop",
            date = "December 15, 2026",
            venue = "Software Engineering Department, UAJK",
            modifier = Modifier.padding(16.dp)
        )
    }
}


@Preview(
    name = "Narrow Width - 280dp",
    showBackground = true,
    widthDp = 280
)
@Composable
fun CampusEventCardNarrowPreview() {
    MyFirstAppTheme {
        CampusEventCard(
            title = "Annual Inter-University Technology and Innovation Workshop",
            date = "December 15, 2026",
            venue = "Software Engineering Department, University of Azad Jammu and Kashmir, Muzaffarabad",
            modifier = Modifier.padding(12.dp)
        )
    }
}


@Preview(
    name = "Dark Theme - 360dp",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    widthDp = 360
)
@Composable
fun CampusEventCardDarkPreview() {
    MyFirstAppTheme(darkTheme = true) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            CampusEventCard(
                title = "Annual Technology Workshop",
                date = "December 15, 2026",
                venue = "Software Engineering Department, UAJK",
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@Preview(
    name = "Modifier Order Comparison",
    showBackground = true,
    widthDp = 360
)
@Composable
fun ModifierOrderComparisonPreview() {
    MyFirstAppTheme {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Text(
                text = "1. Background Before Padding",
                style = MaterialTheme.typography.titleMedium
            )

            Box(
                modifier = Modifier
                    .background(Color(0xFFFFE0B2))
                    .padding(16.dp)
            ) {
                Text(
                    text = "Campus Technology Workshop",
                    color = Color.Black
                )
            }

            Text(
                text = "2. Padding Before Background",
                style = MaterialTheme.typography.titleMedium
            )

            Box(
                modifier = Modifier
                    .padding(16.dp)
                    .background(Color(0xFFFFE0B2))
            ) {
                Text(
                    text = "Campus Technology Workshop",
                    color = Color.Black
                )
            }
        }
    }
}

