fun main() {
    val movies = listOf("Интерстеллар", "Однажды в Голливуде", "Бойцовский клуб", "Драйв", "Место под соснами")

    for (movie in movies) {
        println(movie)
    }

    for (movie in movies) {
        println(movie.length)
    }
}