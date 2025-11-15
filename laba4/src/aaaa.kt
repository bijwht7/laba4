//fun buffAttack(attack: Int){
//    attack = attack * 2
//}
//fun upgradeWeapon(weapon: MutableList<String>){
//    weapon.add("Ylychesenie +1")
//}

//fun main(){
//    val sword = mutableListOf("Mech")
//    upgradeWeapon(sword)
//    println(sword)
//}

//fun showWarning(message: String): Unit{
//    println("VNIMANIE: $message")
//}
//
//fun main(){
//    showWarning("Nizkiu level zdorovia!!!!!!!")
//}


//fun isPlayerAlive(health: Int): Boolean = health > 0
//
//fun main(){
//    println(isPlayerAlive(10))
//    println(isPlayerAlive(0))
//
//}

//fun applyEffect(effect: (Int) -> Int){
//    val health = 100
//    println("Novoe zdorovie: ${effect(health)}")
//}
//fun main(){
//    applyEffect { it + 20 }
//    applyEffect { it - 50 }
//}


//fun creatCounter(): () -> Int{
//    var count = 0
//    return { ++count }
//}
//
//fun main(){
//    val kills = creatCounter()
//    println(kills())
//    println(kills())
//}


