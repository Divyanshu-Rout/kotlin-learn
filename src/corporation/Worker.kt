package corporation

open class Worker(
    val employeeId: Int,
    val name: String,
    val age: Int,
    private var salary: Int = 15000,
    val type: EmployeeType
) {

    fun setSalary(salary: Int) {
        if (salary < this.salary) {
            println("Salary is lower than before")
        } else {
            this.salary = salary
        }
    }

    fun getSalary() = this.salary

    open fun work () {
        println("I am working")
    }
    fun printInfo () {
        println(this)
    }

    override fun toString(): String {
        return "${name}, my age is $age, my employee Id is $employeeId and I am a ${type.name} and salary is $salary!"
    }
}