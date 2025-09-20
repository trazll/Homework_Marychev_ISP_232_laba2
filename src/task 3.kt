fun main() {
    print("Введите число от 1 до 100: ")
    val a = readln().toInt()
    val b = 10..50
    if (a in b) {
        println("Ваше число входит в диапозон от 10 до 50")
    } else {
        println("Ваше число не входит в диапозон от 10 до 50")
    }
}