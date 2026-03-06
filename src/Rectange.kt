// primary constructor
class Rectangle (
    var height: Int,
    var width: Int
) {
    // primary constructor must be called directly or indirectly
    // ** indirect
    constructor() : this(0)
    // ** direct
    constructor(size: Int) : this(size, size)

    fun draw  () {
        repeat(height) {
            repeat(width) {
                print("* ")
            }
            println("")
        }
    }
}