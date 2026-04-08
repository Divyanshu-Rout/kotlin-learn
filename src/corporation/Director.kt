package corporation

class Director(
    employeeId: Int,
    name: String,
    age: Int = 0,
    salary: Int
) : Worker(
    employeeId = employeeId,
    name = name,
    age = age,
    salary = salary,
    type = EmployeeType.DIRECTOR
), Supplier {
    override fun work() {
        println("I am working")
    }

    override fun supplyThings() {
        println("I am director and I am supplying those things")
    }
}