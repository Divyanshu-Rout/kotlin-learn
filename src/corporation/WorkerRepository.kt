package corporation

import java.io.File

class WorkerRepository {

    val file = File("Employee date")

    fun loadData(): MutableList<Worker> {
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
            val salary = properties[3].toInt()
            val type = properties.last()
            val employeeType = EmployeeType.valueOf(type)
            val worker = when (employeeType) {
                EmployeeType.ASSISTANT -> {
                    Assistant(employeeId = employeeId, name = name, age = age, salary)
                }

                EmployeeType.DIRECTOR -> {
                    Director(employeeId = employeeId, name = name, age = age, salary)
                }
            }
            worker.setSalary(salary)
            employeesList.add(worker)
        }
        return employeesList
    }


    fun saveToFile(employee: Worker) {
        file.appendText("${employee.employeeId}%${employee.name}%${employee.age}%${employee.getSalary()}%")
        when (employee) {
            is Assistant -> file.appendText("${EmployeeType.ASSISTANT}\n")
            is Director -> file.appendText("${EmployeeType.DIRECTOR}\n")
        }
    }

    fun emptyFile() {
        file.writeText("")
    }

}