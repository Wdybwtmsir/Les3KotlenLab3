fun main(){
    val comp1 = Computer("Intel Core i5", 3200.0, 8192)
    val comp2 = ExtendedComputer("Intel Core i7", 3600.0, 16384, 512)

    println("1-й уровень:")
    comp1.printInfo()
    println("\n2-й уровень:")
    comp2.printInfo()
}
open class Computer(
    val processorName: String,
    val frequency: Double,
    val memory: Int
) {
    open fun getQuality(): Double {
        return 0.1 * frequency + memory
    }

    open fun printInfo() {
        println("Процессор: $processorName")
        println("Частота: $frequency МГц")
        println("Память: $memory Мб")
        println("Качество Q = ${getQuality()}")
    }
}

class ExtendedComputer(
    processorName: String,
    frequency: Double,
    memory: Int,
    val hardDriveSize: Int
) : Computer(processorName, frequency, memory) {

    override fun getQuality(): Double {
        return super.getQuality() + 0.5 * hardDriveSize
    }

    override fun printInfo() {
        super.printInfo()
        println("Объём винчестера: $hardDriveSize Гб")
        println("Качество Qр = ${getQuality()}")
    }
}