package com.example.arapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.arapp.navigation.descriptionScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController){

    Scaffold (
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {Text(text="AR placement App")},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ){
        Column(modifier=Modifier
            .padding(it)
            .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ){

            Text(
                text = "Choose a Drill",
                fontStyle = FontStyle.Italic,
                fontSize = 24.sp,
                modifier = Modifier.padding( 16.dp)
            )

            val drills = listOf("drill1", "drill2", "drill3")
            drills.forEach { drill ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top=8.dp, bottom=8.dp, start=16.dp,end=16.dp)
                        .clickable { navController.navigate(descriptionScreen(drill)) },
//                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(8.dp),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(drill.uppercase(), fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text(
                            text = "Tap to learn more about $drill",
                            fontSize = 14.sp,
//                            color = Color.Gray
                        )
                    }
                }

            }

        }

    }

}