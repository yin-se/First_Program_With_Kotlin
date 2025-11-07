package first_project

fun main() {
    // Write your solution here
    println("Earned amount:\n" +
            "Bubblegum: \$202\n" +
            "Toffee: \$118\n" +
            "Ice cream: \$2250\n" +
            "Milk chocolate: \$1680\n" +
            "Doughnut: \$1075\n" +
            "Pancake: \$80\n" +
            "\n")

    val income: Int = 202 + 118 + 2250 + 1680 + 1075 + 80
    println("Income: \$$income")

    println("Staff expenses:")
    val staffExpenses: Int = readln().toInt()

    println("Other expenses: ")
    val otherExpenses: Int = readln().toInt()

    println("Net income: \$${income - staffExpenses - otherExpenses}")
}