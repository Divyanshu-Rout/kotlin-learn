fun main () {
    var p1  = Person()
    val name1 = readln()
    val  age1 = readln().toInt()
    p1.name = name1
    p1.age = age1
    println("${p1.name} is ${p1.age}")

}