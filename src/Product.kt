class Product {
    var name: String = ""
    var brand: String = ""
    var size: Float = 0f
    var price: Int = 0

    fun printInfo () {
        print("Product name is ${this.name} and brand is ${this.brand} and size is ${this.size} and price is ${this.price}")
    }
}