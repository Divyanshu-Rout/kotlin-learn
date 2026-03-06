package corporation

class Director(employeeId: Int, name: String, age: Int = 0): Worker(employeeId,name, age, EmployeeType.DIRECTOR) {
    override fun work () {
        println("I am working")
    }
}