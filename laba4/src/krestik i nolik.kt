//import kotlin.random.Random
//
//fun main(){
//    val board = Array(3) {Array(3) {' '} }
//    var currentPlayer = 'X'
//    var moves = 0
//    println("крестики-нолики: ты (X) против компьютера(0)")
//    printBoard(board)
//
//
//}
//
//fun printBoard(board: Array<Array<Char>>) {
//    println("  0 1 2")
//    for (i in board.indices) {
//        print("$i ")
//        println(board[i].joinToString("|") { if (it == ' ') "_" else it.toString() })
//
//    }
//    println()
//    println("твой ход. введите строку и столбец")
//    val row = readln().toInt()
//    val col = readln().toInt()
//    if (row !in 0..2 || col !in 0..2) {
//        println(" неверные координаты. должны быть 0,1,2")
//        return
//    }
//    if (board[row][col] != ' ') {
//        println("ячейка занята. выбери другую")
//        return
//    }
//    board[row][col] = currentPlayer
//
//    fun checkWin(board: Array<Array<Char>>, player: Char): Boolean {
//
//        for (i in 0..2) {
//
//            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
//                return true
//            }
//
//            if (board[0][i] == player && board[i][i] == player && board[2][i] == player) {
//                return true
//            }
//        }
//
//        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
//            return true
//        }
//        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
//            return true
//        }
//        return false
//    }
//
//    fun getComputerMove(board: Array<Array<Char>>): Pair<Int, Int> {
//        val emptyCells = mutableListOf<Pair<Int, Int>>();
//        for (i in 0..2) {
//            for (j in 0..2) {
//                if (board[i][j] == ' ') {
//                    emptyCells.add(Pair(i, j))
//                }
//            }
//        }
//        return emptyCells[Random.nextInt(emptyCells.size)]
//
//    }
//
//    while (true) {
//        if (currentPlayer == 'X') {
//            println("Tвой ход! Введите строку и столбец (0, 1 или 2):")
//            val row = readln().toInt()
//            val col = readln().toInt()
//
//            if (row !in 0..2 || col !in 0..2) {
//                println("Неверные координаты. Повторите попытку.")
//                continue
//            }
//
//            if (board[row][col] != ' ' ) {
//                println("Ячейка уже занята. Попробуй снова.")
//                continue
//            }
//
//            board[row][col] = currentPlayer
//        } else {
//            println("Ход компьютера:")
//            val (row, col) = getComputerMove(board)
//            println("Компьютер выбрал: $row $col")
//            board[row][col] = currentPlayer
//        }
//
//        moves++
//        printBoard(board)
//
//        if (checkWin(board, currentPlayer)) {
//            println(if (currentPlayer == 'X') "Ты победил!" else "Компьютер победил!"
//                break
//        } else if (moves == 9) {
//            println("Ничья!"
//                break
//        }
//        currentPlayer = if (currentPlayer == 'X') '0' else 'X'
//    }
//
//    println("Игра окончена.")
//}
