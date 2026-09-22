package edu.iau.cshj.csc402.lab2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.iau.cshj.csc402.lab2.ui.theme.AndroidGreen
import edu.iau.cshj.csc402.lab2.ui.theme.ScreenBackground


data class Course(
    val code: String,
    val title: String,
    val credits: Int,
    val days: String
)


@Composable
fun CourseListScreen(
    modifier: Modifier = Modifier
) {

    val courses = remember {

        listOf(
            Course(
                "CSC 402",
                "Mobile Application Programming",
                3,
                "Mon / Wed"
            ),

            Course(
                "CSC 311",
                "Database Systems",
                4,
                "Sun / Tue"
            ),

            Course(
                "CSC 340",
                "Operating Systems",
                3,
                "Mon / Wed"
            ),

            Course(
                "MATH 202",
                "Discrete Mathematics",
                3,
                "Sun / Thu"
            ),

            Course(
                "ENG 214",
                "Technical Writing",
                2,
                "Tue"
            ),

            Course(
                "PHYS 105",
                "General Physics II",
                4,
                "Sun / Tue"
            ),

            Course(
                "ISLM 101",
                "Islamic Culture",
                2,
                "Thu"
            )
        )
    }


    LazyColumn(

        modifier = modifier
            .fillMaxSize()
            .background(ScreenBackground),

        contentPadding = PaddingValues(16.dp),

        verticalArrangement = Arrangement.spacedBy(10.dp)

    ) {

        items(courses) { course ->

            CourseRow(course)

        }

    }
}



@Composable
fun CourseRow(
    course: Course
) {

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {

        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),

            verticalAlignment = Alignment.CenterVertically
        ) {


            Box(
                modifier = Modifier
                    .width(5.dp)
                    .height(70.dp)
                    .background(AndroidGreen)
            )


            Spacer(
                modifier = Modifier.width(12.dp)
            )


            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = course.code,
                    fontSize = 18.sp
                )

                Text(
                    text = course.title,
                    maxLines = 1
                )

                Text(
                    text = course.days,
                    color = Color.Gray
                )

            }


            Text(
                text = "${course.credits} cr"
            )
        }
    }
}



@Preview(showBackground = true)
@Composable
fun CourseListPreview() {
    CourseListScreen()
}
