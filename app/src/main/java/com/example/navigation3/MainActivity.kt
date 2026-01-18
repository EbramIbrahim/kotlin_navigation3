package com.example.navigation3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.example.navigation3.navigation3.screen.NavigationRoot
import com.example.navigation3.ui.theme.Navigation3Theme

data object UserListScreen
data class UserDetailsScreen(val id: Int)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Navigation3Theme {
                NavigationRoot()
            }
        }
    }
}


@Composable
fun UserListScreen(
    navigateToUserDetails: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(vertical = 32.dp, horizontal = 8.dp)
    ) {

        items(10) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .border(shape = RectangleShape, width = 1.dp, color = Color.Transparent),

                contentAlignment = Alignment.Center,
            ) {
                Text(
                    modifier = Modifier.clickable {
                        navigateToUserDetails(it)
                    },
                    text = "User $it",
                    style = TextStyle(fontSize = 18.sp, color = Color.Black)
                )
            }
        }
    }
}


@Composable
fun UserDetails(id: Int) {

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(
            text = "User $id",
            style = TextStyle(fontSize = 18.sp, color = Color.Black)
        )
    }

}







