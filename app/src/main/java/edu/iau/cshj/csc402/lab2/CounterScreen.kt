package edu.iau.cshj.csc402.lab2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.iau.cshj.csc402.lab2.ui.theme.AndroidGreen
import edu.iau.cshj.csc402.lab2.ui.theme.ScreenBackground


@Composable
fun AttendanceCounter(
    modifier: Modifier = Modifier
) {

    var count by remember {
        mutableStateOf(0)
    }


    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ScreenBackground)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        Text(
            text = "STUDENTS PRESENT",
            fontSize = 18.sp
        )


        Spacer(
            modifier = Modifier.height(20.dp)
        )


        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
        ) {

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxSize()
            ) {

                Text(
                    text = "$count",
                    fontSize = 52.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }


        Spacer(
            modifier = Modifier.height(30.dp)
        )


        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {


            Button(
                enabled = count > 0,
                onClick = {
                    if (count > 0) {
                        count--
                    }
                }
            ) {

                Text("-")

            }


            Button(
                onClick = {
                    count++
                },
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                    containerColor = AndroidGreen
                )
            ) {

                Text("+")

            }
        }


        Spacer(
            modifier = Modifier.height(16.dp)
        )


        Button(
            enabled = count > 0,
            onClick = {
                count = 0
            }
        ) {

            Text("Reset")

        }


        Spacer(
            modifier = Modifier.height(20.dp)
        )


        Text(
            text =
                if (count == 0) {
                    "Tap + to check a student in."
                } else {
                    "$count of 30 students checked in."
                }
        )

    }

}



@Preview(showBackground = true)
@Composable
fun AttendanceCounterPreview() {
    AttendanceCounter()
}
