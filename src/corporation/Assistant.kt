package corporation

class Assistant(
    employeeId: Int,
    name: String,
    age: Int,
    salary: Int
) : Worker(
    employeeId = employeeId,
    name = name,
    age = age,
    salary = salary,
    type = EmployeeType.ASSISTANT
) {
    override fun work() {
        println("Bringing coffee")
    }

    fun bringCoffee(drinkName: String = "Cappuccino", count: Int): String {
        repeat(count) {
            println("Bringing Coffee")
        }
        return drinkName
    }
}
