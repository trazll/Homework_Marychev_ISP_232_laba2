fun main() {
    print("Введите ваш возраст: ")
    val age = readln().toInt()
    val a = 12..17
    if (age < 12) {
        println("Вы ребенок.")
    } else if (age in a) {
        println("Вы подросток.")
    } else {
        println("Вы взрослый.")
    }
}