
data class Course(
    val code: String,
    val title: String,
    val credits: Int,
    val days: String
)


fun task5() {

    val courses = listOf(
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
        )
    )


    // Print every course
    courses.forEach {
        println(it)
    }


    // Courses with 3 credits or more
    println("3 credits or more:")
    courses.filter {
        it.credits >= 3
    }.forEach {
        println(it)
    }


    // Course codes only
    val codes = courses.map {
        it.code
    }

    println(codes)


    // Total credit hours
    val totalCredits = courses.sumOf {
        it.credits
    }

    println("Total credits: $totalCredits")


    // Find course
    println(findCourse(courses, "CSC 402"))
    println(findCourse(courses, "CSC 999"))


    // Copy example
    val updatedCourse = courses[0].copy(credits = 4)

    println(updatedCourse)

    println(courses[0])
}


fun findCourse(list: List<Course>, code: String): String {

    return list.firstOrNull {
        it.code == code
    }?.title ?: "Course not found"

}


fun main() {
    task5()
}