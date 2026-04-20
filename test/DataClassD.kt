package id.ac.polbeng.depandi.test_kelas 
 
data class Student(val name: String, val age: Int) 
 
fun main(){ 
    val meri = Student("Meri", 20) 
    println(meri.toString()) 
}
