package id.ac.polbeng.depandi.test_kelas 
 
data class Student(val name: String, val age: Int) 
 
fun main() { 
    val meri = Student("Meri", 20) 
    // Destructuring Declaration 
    val(name, age) = meri 
    println("Name = $name") 
    println("Age = $age") 
}
