package com.example.arapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.arapp.navigation.arScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DescriptionScreen(navController: NavController, drill: String){
    val drillNumber=drill.uppercase()
    Scaffold (
        topBar = {
            TopAppBar(
                title = {Text(text="$drillNumber Description")},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ){
        Column(modifier= Modifier.padding(it)){
            Card (modifier = Modifier
//                .height(200.dp)
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, top = 16.dp)
            ){
                Text(text="Drill Description",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    textAlign = TextAlign.Center)

                Text(text=drillDescription(drill),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 8.dp, end = 8.dp, top = 8.dp),
                    fontStyle = FontStyle.Italic,
                    textAlign = TextAlign.Center)
            }

            Card (modifier = Modifier
//                .height(200.dp)
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, top = 16.dp)
            ){
                Text(text="Tips",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    textAlign = TextAlign.Center)

                Text(text="when plane is detected ,tap on the screen and place the 3d model",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 8.dp, end = 8.dp, top = 8.dp),
                    fontStyle = FontStyle.Italic,
                    textAlign = TextAlign.Center)
            }

            Button(
                onClick = {navController.navigate(arScreen(drill))},
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, top = 16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red,
                    contentColor = Color.White
                )
            ) {
                Text("Start AR")
            }
        }
    }
}

@Composable
fun drillDescription(drill: String): String{
    return if(drill=="drill1"){
        "in this drill you will place a cube in the scene"
    }else if(drill=="drill2"){
        "in this drill you will place a sphere in the scene"
    }else{
        "in this drill you will place a cone in the scene"
    }
}

