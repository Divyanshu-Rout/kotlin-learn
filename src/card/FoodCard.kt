package card

class FoodCard(name: String, brand: String, price: Int , val calories: Int) : ProductCard(name, brand , price, ProductType.FOOD) {
    override fun printInfo() {
        super.printInfo()
        println("Calories: $calories")
    }
}