object Main extends App {
    class Animal
    class Dog extends Animal

    // TODO: make Box covariant in T (so Box[Dog] is a Box[Animal])
    class Box[+T](val value: T)

    val dogBox: Box[Dog] = new Box(new Dog)
    // TODO: assign dogBox directly to animalBox (no cast) -- requires Box to be covariant
    val animalBox: Box[Animal] = dogBox
    println(animalBox.value.getClass.getSimpleName)
}
