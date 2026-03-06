fun main () {
    print("Enter name: ")
    val brandName = readln()
    print("Enter brand: ")
    val brand = readln()
    print("Enter size: ")
    val size = readln().toFloat()
    print("Enter price: ")
    val price = readln().toInt()

    val product = Product()
    product.name = brandName
    product.brand = brand
    product.size = size
    product.price = price

}