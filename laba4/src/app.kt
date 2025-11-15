//fun main(){
//    greetPlayer()
//    showChatMessage("Hello")
//}
//fun greetPlayer(){
//    println("Dobro pojalovat in play")
//}
//fun showChatMessage(text: String){
//    println(text)
//}

//fun main(){
//    greetPlayer()
//    showChatMessage("hello")
//    showPlayerStats( "argon ", 150)
//    createCharacter(name="Gendalf", level = 50, classType = "Mage")
//    createCharacter("Naruto")
//    val damage = calculateDamage(150, 1.5)
//    println("DAMAGE: $damage")
//    sum(10, 15.0)
//    greet("Roman")
//    val sum5 = fun(x: Int, y: Int ): Int = x + y
//    println(sum5(10, 15))
//
//    println(fun(x: Int, y: Int ): Int{
//        return x + y
//    }(10,15)
//    )
//    val hello: () -> Unit = {println("Hello")}
//    hello()
//    attack("Goblin")
//    val sum1 = fun(x: Int, y: Int): Int{
//        return x + y
//    }
//    val sum2 = fun(x: Int, y: Int): Int = x + y
//    val sum3 = {x: Int, y: Int -> x + y}
//    val sum4: (Int, Int) -> Int = {x, y -> x + y}
//    val numbers = listOf (3, 4, 56, 12, 45, 67, 90, 12)
//    val doubled = numbers.filter {it % 2 == 0}
//    println(doubled)
//    applyEffect { it + 50 }
//
//
//
//}
//fun applyEffect(effect: (Int) -> Int) {
//    val health = 100
//    println("New health: ${effect(helth)}")
//}
//
//
//val attack = {enemy: String -> println("attack $enemy")}
//val greet = fun(name: String) = println("Hello $name")
//
//fun sum(a: Int, b: Int): Int = a+b
//fun sum(a: Int, b: Int, c: Int): Int = a+b+c
//fun sum(a: Double, b: Double): Double = a+b
//fun sum(a: Int, b: Double): Double = a+b
//fun sum(a: Double, b: Int): Double = a+b
//
//
//
//fun createCharacter(name: String, level: Int = 1, classType: String = "novichok" ){
//    println("name: $name | Level: $level | class: $classType")
//}
//fun calculateDamage(baseDamage: Int, multiplier: Double): Int=(baseDamage * multiplier).toInt()
//
//
//fun greetPlayer(): Unit = println("Dobro pojalovat in play")
//fun showChatMessage(text: String) = println(text)
//fun showChatMessage(text: String, health: Int){
//    println("name: $name | health: $health")
//}