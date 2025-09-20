fun main() {
    print("Введите ваш уровень: ")
    val level = readln().toInt()
    val a = 10 until 50
    if (level < 10) {
        println("Новичок! Вы получаете +10 HP.")
    } else if (level in a) {
        println("Опытный! Вы получаете +30 HP.")
    } else {
        println("Легенда! Вы получаете +100 HP.")
    }
}