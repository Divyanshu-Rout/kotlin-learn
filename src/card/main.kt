package card

import java.io.File

fun main () {
    var registerNewProduct = true
    val file = File("product_card.txt")
    while (registerNewProduct) {
        val operationTypes = OperationType.entries
        print("Enter the operation code:")
        for ((index, operation) in operationTypes.withIndex()) {
            print("$index - ${operation.title}")
            if (index < operationTypes.size - 1) {
                print(", ")
            } else {
                print(": ")
            }
        }
        val code = readLine()!!.toInt()
        val operationType = OperationType.entries[code]
        when (operationType) {
            OperationType.EXIT -> break
            OperationType.REGISTER_NEW_ITEM -> registerProduct( file)
            OperationType.SHOW_ALL_ITEM -> showAllItems( file)
            OperationType.REMOVE_PRODUCT_ITEM -> removeItem( file)
        }
    }
}

fun removeItem (file: File) {
    val cards = loadAllCards(file)
    print("Enter the name of card to remove:")
    val cardName = readLine()!!
    for (card in cards) {
        if (cardName == card.name) {
            cards.remove(card)
            break
        }
    }
    file.writeText("")
    for (card in cards) {
        saveProductToFile(file,card)
    }
}


fun loadAllCards(file: File): MutableList<ProductCard> {
    val cards = mutableListOf<ProductCard>()
    val content = file.readText().trim()
    if (content.isEmpty()) {
        return cards
    }
    val products = content.split("\n")
    for (product in products) {
        val properties = product.split("%")
        val name = properties[0]
        val brand = properties[1]
        val price = properties[2].toInt()
        val type = properties.last()
        val productType = ProductType.valueOf(type)
        val productCard = when(productType) {
            ProductType.FOOD -> {
                val calories = properties[3].toInt()
                FoodCard(name, brand, price, calories)
            }
            ProductType.APPLIANCE -> {
                val wattage = properties[3].toInt()
                ApplianceCard(name, brand, price, wattage)
            }
            ProductType.SHOE -> {
                val size = properties[3].toFloat()
                ShoesCard(name, brand, price, size)
            }
        }
        cards.add(productCard)
    }
    return cards
}


fun saveProductToFile(file: File, productCard: ProductCard) {

    file.appendText("${productCard.name}%${productCard.brand}%${productCard.price}%")
    when (productCard) {
        is FoodCard -> {
            file.appendText("${productCard.calories}%")
        }

        is ApplianceCard -> {
            file.appendText("${productCard.wattage}%$")
        }

        is ShoesCard -> {
            file.appendText("${productCard.size}%")
        }
    }
    file.appendText("${ProductType.FOOD}\n")
}

fun registerProduct( file: File) {
    val productTypes = ProductType.entries
    print("Enter the product type:")
    for ((index, productType) in productTypes.withIndex()) {
        print("$index - $productType")
        if (index < productTypes.size - 1) {
            print(", ")
        } else {
            print(": ")
        }
    }
    val productCode = readLine()!!.toInt()
    val productType = productTypes[productCode]
    println("Enter the product name")
    val name = readLine()!!.toString()
    println("Enter the product brand")
    val brand = readLine()!!.toString()
    println("Enter the product price")
    val price = readLine()!!.toInt()
    val card  = when(productType) {
        ProductType.FOOD -> {
            println("Enter the calories")
            val calories = readLine()!!.toInt()
            FoodCard(name, brand, price, calories)
        }
        ProductType.APPLIANCE -> {
            println("Enter the wattage")
            val wattage = readLine()!!.toInt()
            ApplianceCard(name, brand, price, wattage)
        }
        ProductType.SHOE -> {
            println("Enter the size")
            val size = readLine()!!.toFloat()
            ShoesCard(name, brand, price, size)
        }
    }
    saveProductToFile(file,card)
}

fun showAllItems(file: File) {
    val cards = loadAllCards(file)
    if (cards.isEmpty()) {
        println("There are no products")
    }
    for (productCard in cards) {
        productCard.printInfo()
    }
}
