//1
fun showGameLogo() {
    println("=== EPIC QUEST ===")
}

//2
fun showEnemy(name: String, level: Int) {
    println("Враг: $name (Уровень: $level)")
}

//3
fun spawnEnemy(name: String, health: Int = 100, isBoss: Boolean = false) {
    println("Враг: $name (Здоровье: $health HP${if (isBoss) " | БОСС!" else ""}")
}

//5
fun calculateXP(level: Int): Int {
    return level * 1000
}

//6
fun checkInventory(item: String): Boolean {
    val inventory = listOf("Меч", "Щит", "Лук", "Кольчуга")
    return item in inventory
}

//7
fun castSpell() {
    println("Каст случайного заклинания!")
}

fun castSpell(spell: String) {
    println("Каст заклинания $spell!")
}

fun castSpell(spell: String, power: Int) {
    println("Каст $spell с силой $power!")
}

//8
fun createWeapon(name: String): String {
    return "Оружие: $name"
}

fun createWeapon(name: String, damage: Int): String {
    return "Оружие: $name (Урон: $damage)"
}

fun createWeapon(damage: Int, isMagic: Boolean): String {
    return "${if (isMagic) "Магическое" else "Обычное"} оружие (Урон: $damage)"
}

//9
fun heal() {
    println("Лечение: +10 HP")
}
fun heal(amount: Int) {
    println("Лечение: +$amount HP")
}
fun heal(amount: Int, isPotion: Boolean) {
    if (isPotion) {
        println("Выпито зелье (+$amount HP)")
    } else {
        println("Заклинание лечения (+$amount HP)")
    }
}

fun main() {
    //1
    showGameLogo()
    showGameLogo()

    //2
    showEnemy(name = "Гоблин", level = 2)
    showEnemy(name = "Ведьма", level = 5)

    //3
    spawnEnemy(name = "Скелет")
    spawnEnemy(name = "Дракон", isBoss = true)

    //4
    spawnEnemy(name = "Тролль", health = 300)
    spawnEnemy(name = "Чистое зло", health = 500, isBoss = true)

    //5
    val xpForLevel5 = calculateXP(level = 5)
    println("Опыт для 5 уровня: $xpForLevel5")

    //6
    println("Дневник в инвентаре: ${checkInventory("Дневник")}")
    println("Зелье в инвентаре: ${checkInventory("Зелье")}")

    //7
    castSpell()
    castSpell(spell = "Огненный шар")
    castSpell(spell = "Ледяная стрела", power = 25)

    //8
    println(createWeapon("Меч"))
    println(createWeapon("Лук", 15))
    println(createWeapon(20, true))

    //9
    heal()
    heal(amount = 50)
    heal(amount = 100, isPotion = true)
    heal(amount = 75, isPotion = false)
}