fun main(){
    val fn=outer()
    fn()
    fn()
    fn()
    val func=multiply(5)
    var result=func(6)
    println(result)
}
//ООП Классы,Объекты
//Замыкания
fun outer():()->Unit{
    var n=5
    fun inner(){
        n++
        println(n)
    }
    return ::inner
}
fun multiply(n:Int):(Int)->Int{
    return {m:Int->n*m}
}