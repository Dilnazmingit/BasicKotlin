

//
//fun oneThousandOne(){
//    //1001
//    val A:Int=readLine()!!.toInt()
//    val B:Int=readLine()!!.toInt()
//    val X:Int=A+B
//    println("X = $X")
//
//}



//fun main(args: Array<String>) {
//    //oneThousandOne()
//    //twoThousandTwo()
//    addition(5.0,5.0)
//
//}
//fun addition(a:Double, b:Double):Double{
//    val sum=a+b
//    println(sum)
//    return 0.0
//}
//
//fun main() {
//
//    val A:Double = 5.0
//    val B:Double = 7.1
//    val c:Double = 5.0+3.5
//    val d:Double = 7.1+7.5
//
//    val MEDIA:Double = c+d/11.0
//    println("MEDIA=${"%.4f".format(MEDIA)}")
//
//}
//1006
fun main() {

    val A:Double = 5.0*2
    val B:Double = 6.0*3
    val C:Double = 7.0*5
    val MEDIA:Double = A+B+C/10.0 
    println("MEDIA=${"%.4f".format(MEDIA)}")

////////////////////////////////////   1008
    val Number = readLine()!!.toInt()
    val salary = readLine()!!.toInt()
    val workingHours = readLine()!!.toDouble()
    val amount = salary *workingHours
    println ("Number = $Number")
    println ("Salary = U$ %.2f".format(amount))
//////////////////////

    val sellersName = readLine()!!.toString()
    val fixedSalary = readLine()!!.toDouble()
    val totalSales = readLine()!!.toDouble()
    val comission =totalSales * 0.15
    val finalsalary = fixedSalary + comission
    println("Total = R$ %.2f".format(finalsalary))
}
