
fun describeTeam(teamName: String?): String {

    return teamName?.let {
        "Team: $it (${it.length} characters)"
    } ?: "Team not registered yet"

}


fun task4() {

    val nickname: String? = null

    val fullName: String = "Lujain Al Darweesh"

    println(fullName.length)

    println(nickname?.length)
    // Prints null because nickname is null and safe call prevents a crash

    println(nickname ?: "no nickname set")

    println(describeTeam("Team Falcon"))

    println(describeTeam(null))


    // Experiment:
    // println(nickname!!.length)
    // Throws KotlinNullPointerException because nickname is null

}

fun main(){
    task4()
}