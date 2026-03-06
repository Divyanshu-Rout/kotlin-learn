package files

import java.io.File

/**
 * Take user input for todo list until user enters 0
 * save it in a file
 * Previous list items should not be deleted
 */
fun main() {
    val file = File("test.txt")
//    file.writeText("")
    val fileCode = FileCode.entries

    fun saveItems () {
            println("Enter todo item: ")
            val item = readLine()!!
            file.appendText(item + "\n")
    }
    fun printList () {
        val content = file.readText().trim().split("\n")
        for ((index, item) in content.withIndex()) {
            println("$index - $item")
        }
    }
    while(true) {
        print("Enter code: ")
        for((index, value) in fileCode.withIndex()) {
            print("$index - ${value.title}")
            if (index < fileCode.size - 1) {
                print(", ")
            } else {
                print(": ")
            }
        }
        val fileOperationIndex = readLine()!!.toInt()
        val fileOperationCode = fileCode[fileOperationIndex]
        when(fileOperationCode) {
            FileCode.EXIT -> break
            FileCode.ADD_NEW_ITEM -> saveItems()
            FileCode.SHOW_ALL_ITEM -> printList()
        }
    }
}