package corporation

fun main() {

    val workerRepository = WorkerRepository()

    while (true) {
        val operationTypes = EmployeeOperationType.entries
        print("Enter operation type: ")
        for ((index, value) in operationTypes.withIndex()) {
            print("$index: ${value.title}")
            if (index < operationTypes.size - 1) {
                print(", ")
            } else {
                print(": ")
            }
        }
        val code = readLine()!!.toInt()
        val operationType = EmployeeOperationType.entries[code]

        when (operationType) {
            EmployeeOperationType.EXIT -> break
            EmployeeOperationType.HIRE_A_EMPLOYEE -> hireEmployee(workerRepository)
            EmployeeOperationType.FIRE_A_EMPLOYEE -> fireEmployee(workerRepository)
            EmployeeOperationType.SHOW_ALL_EMPLOYEE -> showAllEmployees(workerRepository)
            EmployeeOperationType.CHANGE_SALARY -> changeSalary(workerRepository)
        }
    }

}

private fun changeSalary(workerRepository: WorkerRepository) {
    val employees = workerRepository.loadData()
    println("Enter employee ID to change salary: ")
    val employeeId = readLine()!!.toInt()
    println("Enter new salary: ")
    val salary = readLine()!!.toInt()
    workerRepository.emptyFile()
    for (employee in employees) {
        if (employeeId == employee.employeeId) {
            employee.setSalary(salary)
        }
        workerRepository.saveToFile(employee)
    }
}

fun hireEmployee(workerRepository: WorkerRepository) {
    print("Enter employee ID: ")
    val employeeId = readLine()!!.toInt()
    print("Enter employee name: ")
    val name = readLine()!!
    print("Enter employee age: ")
    val age = readLine()!!.toInt()
    print("Enter employee salary: ")
    val salary = readLine()!!.toInt()
    val employeeTypes = EmployeeType.entries
    print("Enter employee type code: ")
    for ((index, value) in employeeTypes.withIndex()) {
        print("$index: ${value.title}")
        if (index < employeeTypes.size - 1) {
            print(", ")
        } else {
            print(": ")
        }
    }
    val code = readLine()!!.toInt()
    val employeeType = EmployeeType.entries[code]
    val employee = when (employeeType) {
        EmployeeType.DIRECTOR -> {
            Director(employeeId = employeeId, name = name, age = age, salary)
        }

        EmployeeType.ASSISTANT -> {
            Assistant(employeeId = employeeId, name = name, age = age, salary)
        }
    }
    workerRepository.saveToFile(employee)
}


fun fireEmployee(workerRepository: WorkerRepository) {
    val employees = workerRepository.loadData()
    print("Enter employee ID to fire: ")
    val employeeId = readLine()!!.toInt()
    val updatedEmployees = employees.filterNot { it.employeeId == employeeId }
    workerRepository.emptyFile()
    for (employee in updatedEmployees) {
        workerRepository.saveToFile(employee)
    }
}

fun showAllEmployees(workerRepository: WorkerRepository) {
    val employees = workerRepository.loadData()
    if (employees.isEmpty()) {
        println("No employees found")
    }
    for (employee in employees) {
        employee.printInfo()
    }
}