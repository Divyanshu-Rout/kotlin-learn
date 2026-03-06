package card

class ShoesCard(name: String, brand: String, price: Int, val size: Float) : ProductCard(name, brand , price,
    ProductType.SHOE
) {
    override fun printInfo() {
        super.printInfo()
        println("Size: $size")
    }
}