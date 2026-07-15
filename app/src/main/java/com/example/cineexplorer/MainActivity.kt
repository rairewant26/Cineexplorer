package com.example.cineexplorer

import android.media.Image
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.toColorInt
import com.example.cineexplorer.ui.theme.CineexplorerTheme
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import com.example.cineexplorer.R
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.getValue
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.List

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CineexplorerTheme {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                Scaffold(
                    bottomBar = {
                        NavigationBar {
                            NavigationBarItem(
                                selected = currentDestination?.route == Screen.Home.route,
                                onClick = {
                                    navController.navigate(Screen.Home.route)
                                },
                                icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                                label = { Text("Home") }
                            )

                            NavigationBarItem(
                                selected = currentDestination?.route == Screen.Genre.route,
                                onClick = {
                                    navController.navigate(Screen.Genre.route)
                                },
                                icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = "Genre") },
                                label = { Text("Genre") }
                            )

                            NavigationBarItem(
                                selected = currentDestination?.route == Screen.Profile.route,
                                onClick = {
                                    navController.navigate(Screen.Profile.route)
                                },
                                icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                                label = { Text("Profile") }
                            )
                        }
                    }
                ) { paddingValues ->
                    NavHost(
                        navController = navController,
                        startDestination = Screen.Home.route,
                        modifier = Modifier.padding(paddingValues)
                    ) {
                        composable(Screen.Home.route) {
                            HomeScreen()
                        }
                        composable(Screen.Genre.route) {
                            GenreScreen()
                        }
                        composable(Screen.Profile.route) {
                            ProfileScreen()
                        }
                    }
                }
            }
        }
    }
}

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Genre : Screen("genre")
    object Profile : Screen("profile")
}

data class Movie(
    val title: String,
    val year: String,
    val universe: String,
    val imageRes: Int,
    val rating: String
)

val movies = listOf(
    Movie("The Dark Knight", "2008", "DC", R.drawable.thedarkknight,"4.9"),
    Movie("Spider-Man", "2002", "MARVEL", R.drawable.spiderman,"4.6"),
    Movie("Spider-Man 2", "2004", "MARVEL", R.drawable.spiderman2,"4.8"),
    Movie("Spider-Man 3", "2007", "MARVEL", R.drawable.spiderman3,"4.3"),
    Movie("The Amazing Spider-Man", "2012", "MARVEL", R.drawable.theamazingspiderman,"3.1"),
    Movie("The Amazing Spider-Man 2", "2014", "MARVEL", R.drawable.theamazingspiderman2,"4.1"),
    Movie("Batman Begins", "2005", "DC", R.drawable.batmanbegins,"4.0"),
    Movie("Man of Steel", "2013", "DC", R.drawable.manofsteel,"4.7"),
)


@Preview(showBackground = true)
@Composable
fun CineExplorer(){
    HomeScreen()
}


@Composable
fun HomeScreen() {
    WelcomePage()
}

@Composable
fun WelcomePage() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF080A3D),
                        Color(0xFF3E0E69)
                    )
                )
            )
            .safeDrawingPadding()
            .padding(top = 12.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = "Welcome to CineExplorer",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.ExtraBold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(24.dp))

            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                itemsIndexed(movies) { index, movie ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = "${index + 1}. ${movie.title}",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )

                                Text(
                                    text = movie.year,
                                    fontSize = 19.sp,
                                    color = Color.LightGray
                                )

                                Text(
                                    text = movie.universe,
                                    fontSize = 20.sp,
                                    color = if (movie.universe == "MARVEL")
                                        Color.Red
                                    else
                                        Color.Blue
                                )
                                Text(
                                    text = "Ratings: ${movie.rating}",
                                    color = Color.Yellow,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }

                            Image(
                                painter = painterResource(id = movie.imageRes),
                                contentDescription = movie.title,
                                modifier = Modifier.size(128.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GenreScreen() {

    var searchText by remember { mutableStateOf("") }

    val genres = listOf(
        "Action",
        "Adventure",
        "Comedy",
        "Drama",
        "Fantasy",
        "Sci-Fi",
        "Thriller",
        "Superhero"
    )

    val filteredGenres = genres.filter {
        it.contains(searchText, ignoreCase = true)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF080A3D),
                        Color(0xFF3E0E69)
                    )
                )
            )
            .safeDrawingPadding()
            .padding(12.dp)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {

            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                label = {
                    Text("Search")
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search"
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Genres",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn {

                items(filteredGenres) { genre ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFF1E293B)
                        )
                    ) {

                        Text(
                            text = genre,
                            modifier = Modifier.padding(20.dp),
                            fontSize = 20.sp,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}
@Composable
fun ProfileScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF080A3D),
                        Color(0xFF3E0E69)
                    )
                )
            ).safeDrawingPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Profile ",
                fontSize = 80.sp,
                color = Color.Black

            )

            Text(
                text = "Rewant Rai",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(30.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B))
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Settings",
                        fontSize = 18.sp,
                        color = Color.Gray
                    )
                    Text(
                        text = "Logout",
                        fontSize = 18.sp,
                        color = Color.Red
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Favorite Genre: Superhero",
                        fontSize = 16.sp,
                        color = Color.LightGray
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(onClick = {}) {
                Text("Edit Profile")
            }
        }
    }
}

