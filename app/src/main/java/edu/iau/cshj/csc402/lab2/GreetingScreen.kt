package edu.iau.cshj.csc402.lab2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import edu.iau.cshj.csc402.lab2.ui.theme.AndroidGreen
import edu.iau.cshj.csc402.lab2.ui.theme.ScreenBackground


@Composable
fun GreetingCard(
    modifier: Modifier = Modifier
) {

    var name by remember {
        mutableStateOf("")
    }

    var submittedName by remember {
        mutableStateOf("")
    }


    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ScreenBackground)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        OutlinedTextField(
            value = name,
            onValueChange = {
                name = it
            },
            label = {
                Text("Your name")
            },
            singleLine = true
        )


        Spacer(
            modifier = Modifier.height(16.dp)
        )


        Button(
            enabled = name.isNotBlank(),
            onClick = {
                submittedName = name.trim()
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Show greeting")

        }


        Spacer(
            modifier = Modifier.height(24.dp)
        )


        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {


                if (submittedName.isBlank()) {

                    Text(
                        text = "Enter your name above"
                    )

                } else {


                    Text(
                        text = "Marhaba, $submittedName!"
                    )


                    Text(
                        text = "Your name has ${submittedName.length} letters."
                    )


                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )


                    Box(
                        modifier = Modifier
                            .background(
                                AndroidGreen,
                                RoundedCornerShape(20.dp)
                            )
                            .padding(
                                horizontal = 16.dp,
                                vertical = 8.dp
                            )
                    ) {

                        Text(
                            text = "CSC 402 - Lab 2"
                        )
                    }
                }
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun GreetingCardPreview() {
    GreetingCard()
}
