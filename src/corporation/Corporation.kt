package corporation

import java.io.File

fun main() {

    val file = File("Employee date")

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
            EmployeeOperationType.HIRE_A_EMPLOYEE -> hireEmployee(file)
            EmployeeOperationType.FIRE_A_EMPLOYEE -> fireEmployee(file)
            EmployeeOperationType.SHOW_ALL_EMPLOYEE -> showAllEmployees(file)
        }
    }

}

fun hireEmployee(file: File) {
    print("Enter employee ID: ")
    val employeeId = readLine()!!.toInt()
    print("Enter employee name: ")
    val name = readLine()!!
    print("Enter employee age: ")
    val age = readLine()!!.toInt()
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
            Director(employeeId = employeeId, name = name, age = age)
        }

        EmployeeType.ASSISTANT -> {
            Assistant(employeeId = employeeId, name = name, age = age)
        }
    }

    saveToFile(file, employee)
}

fun saveToFile(file: File, employee: Worker) {
    file.appendText("${employee.employeeId}%${employee.name}%${employee.age}%")
    when (employee) {
        is Assistant -> file.appendText("${EmployeeType.ASSISTANT}\n")
        is Director -> file.appendText("${EmployeeType.DIRECTOR}\n")
    }
}

fun fireEmployee(file: File) {
    val employees = loadData(file)
    print("Enter employee ID to fire: ")
    val employeeId = readLine()!!.toInt()
    val updatedEmployees = employees.filterNot { it.employeeId == employeeId }
    file.writeText("")
    for (employee in updatedEmployees) {
        saveToFile(file, employee)
    }
}

fun showAllEmployees(file: File) {
    val employees = loadData(file)
    if (employees.isEmpty()) {
        println("No employees found")
    }
    for (employee in employees) {
        employee.printInfo()
    }
}

fun loadData(file: File): MutableList<Worker> {
    val employeesList = mutableListOf<Worker>()
    val content = file.readText().trim()
    if (content.isEmpty()) {
        return employeesList
    }
    val employees = content.split("\n")

    for (employee in employees) {
        val properties = employee.split("%")
        val employeeId = properties[0].toInt()
        val name = properties[1]
        val age = properties[2].toInt()
        val type = properties.last()
        val employeeType = EmployeeType.valueOf(type)
        val worker = when (employeeType) {
            EmployeeType.ASSISTANT -> {
                Assistant(employeeId = employeeId, name = name, age = age)
            }

            EmployeeType.DIRECTOR -> {
                Director(employeeId = employeeId, name = name, age = age)
            }
        }
        employeesList.add(worker)
    }
    return employeesList
}