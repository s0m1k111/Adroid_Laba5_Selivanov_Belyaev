package com.belsel.android_lab_5_belyaev_selivanov

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MainScreen()
        }
    }
}

@Composable
fun TitleBlock() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Левая колонка Текст 1",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF333333)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Левая колонка Текст 2",
            fontSize = 18.sp,
            color = Color(0xFF666666)
        )
    }
}

@Composable
fun ColorRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 24.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {

        Box(
            modifier = Modifier
                .size(100.dp)
                .background(Color(0xFFFF0000))
        )


        Box(
            modifier = Modifier
                .size(100.dp)
                .background(Color(0x8000FF00))
        )


        Box(
            modifier = Modifier
                .size(100.dp)
                .background(Color(0xFF0000FF))
        )
    }
}

@Composable
fun CombinedBlock() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .background(Color(0xFFF0F0F0))
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .background(Color(0xFFFFA500))
                )
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .background(Color(0xFF800080))
                )
            }

            Text(
                text = "Вложенный контейнер",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF222222)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color(0xFFFF69B4))
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Row1",
                        fontSize = 12.sp,
                        color = Color(0xFF444444)
                    )
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color(0xFF00CED1))
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Row2",
                        fontSize = 12.sp,
                        color = Color(0xFF444444)
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {

        TitleBlock()

        Spacer(modifier = Modifier.height(16.dp))


        ColorRow()

        Spacer(modifier = Modifier.height(16.dp))

        CombinedBlock()
    }
}


// делали на паре:
/*class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text(text = "Scaffold example") }
                    )
                },
                floatingActionButton = {
                    FloatingActionButton(onClick = {}) {
                        Text(text = "+")
                    }
                }
            ) { paddingValues ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = "Основное содержимое экрана")
                }
            }

        }
    }
}*/


//предыдущий код
/*val symbols = "Hello world!".filter{it.isLetter()}
Column (
modifier = Modifier
.fillMaxSize()
.padding(8.dp)
.background(color = Color.Green),
verticalArrangement = Arrangement.SpaceEvenly,
horizontalAlignment = Alignment.CenterHorizontally)
{
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement =  Arrangement.SpaceEvenly
    ) {
        for (char in symbols) {
            Text(
                text = char.toString(),
                fontWeight = FontWeight.ExtraBold,
                color = Color.Blue,
                fontSize = 20.sp,
                letterSpacing = 24.sp
            )
        }
    }
    Spacer(modifier = Modifier.height(16.dp))
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement =  Arrangement.SpaceEvenly
    ){
        for(char in symbols.reversed()) {
            Text(
                text = char.toString(),
                fontWeight = FontWeight.ExtraBold,
                color = Color.Red,
                fontSize = 20.sp,
                letterSpacing = 24.sp
            )
        }
    }
}

//предыдущий 2.0

Column (
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = Color.White)
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceEvenly,
                horizontalAlignment = Alignment.CenterHorizontally)
            {
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .background(Color(0xFFFF0000))
                )
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .background(Color(0x80FF0000))
                )
            }
*/



