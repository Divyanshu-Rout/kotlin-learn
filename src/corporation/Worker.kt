package corporation

open class Worker ( val employeeId: Int, val name: String,val age: Int, val type: EmployeeType) {
    open fun work () {
        println("I am working")
    }
    fun printInfo () {
        println("${name}, my age is $age, my employee Id is $employeeId and I am a ${type.name}!")
    }
}