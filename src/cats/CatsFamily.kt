package cats


/*
 Abstract class is like a skeleton parent class you cannot create its instance,
 but you can use it in subclass for inheritance and functions are also required
 to have abstract keyword before it for it to be inherited and all inherited
 classes will have to have override function of that abstract function of the parent
 */
abstract class CatsFamily {
    abstract fun eat()
}