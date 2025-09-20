fun main() {
    print("Введите символ: ")
    val char = readln().first()
    when {
        char in '0'..'9' -> println("Этот символ является цифрой.")
        char in 'a'..'z' || char in 'A'..'Z' -> println("Этот символ является буквой латинского алфавита.")
        char == ' ' -> println("Этот символ является пробелом.")
        else -> println("Этот символ является спецсимволом.")
    }
}