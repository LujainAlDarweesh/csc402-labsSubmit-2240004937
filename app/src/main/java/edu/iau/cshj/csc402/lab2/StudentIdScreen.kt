package edu.iau.cshj.csc402.lab2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.iau.cshj.csc402.lab2.ui.theme.AndroidGreen
import edu.iau.cshj.csc402.lab2.ui.theme.Navy


@Composable
fun StudentIdScreen(
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF4F7FA))
            .padding(16.dp)
    ) {


        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Row(
                modifier = Modifier.padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(CircleShape)
                        .background(Navy),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = "Z",
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }


                Spacer(
                    modifier = Modifier.width(16.dp)
                )


                Column {

                    Text(
                        text = "Zainab",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Engineering"
                    )

                    Text(
                        text = "2280009911",
                        fontFamily = FontFamily.Monospace
                    )


                    Row(
                        modifier = Modifier.padding(top = 8.dp)
                    ) {

                        Box(
                            modifier = Modifier
                                .background(
                                    AndroidGreen,
                                    CircleShape
                                )
                                .padding(
                                    horizontal = 12.dp,
                                    vertical = 5.dp
                                )
                        ) {

                            Text(
                                text = "Level 4"
                            )
                        }


                        Spacer(
                            modifier = Modifier.width(8.dp)
                        )


                        Box(
                            modifier = Modifier
                                .background(
                                    Color.LightGray,
                                    CircleShape
                                )
                                .padding(
                                    horizontal = 12.dp,
                                    vertical = 5.dp
                                )
                        ) {

                            Text(
                                text = "CSHJ"
                            )
                        }
                    }
                }
            }
        }


        HorizontalDivider(
            modifier = Modifier.padding(vertical = 16.dp)
        )


        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                StatItem("4.42", "GPA")

                StatItem("78", "Credits")

                StatItem("Active", "Status")

            }
        }
    }
}



@Composable
fun StatItem(
    value: String,
    label: String
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = value,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = label,
            color = Color.Gray
        )
    }
}



@Preview(showBackground = true)
@Composable
fun StudentIdScreenPreview() {
    StudentIdScreen()
}
