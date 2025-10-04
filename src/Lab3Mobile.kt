fun main (){
    //Задача 11.1 Базовый уровень Вариант 1  и задача 11.2 Базовый уровень вариант 1{
val bancnote=Bancnote(10,5)
    println("Сумма купюр: ${bancnote.totalAmount()}")


    val euroBanknote = EuroBanknote(50,4)
    println("Стоимость купюр в евро: ${euroBanknote.totalCostInEuro()}€")
}
open class Bancnote(
 val nominal:Int,
 val kolichestvo:Int
){
    fun totalAmount():Int{
        return nominal+kolichestvo
    }
}
class EuroBanknote(
    nominal: Int,
    kolichestvo: Int,
) : Bancnote(nominal, kolichestvo) {

    fun totalCostInEuro(): Double {
        return nominal.toDouble() * kolichestvo
    }
}
//}