package oop_160870_MuhammadRizkyHardani.week14

data class User(val name: String, val email: String, val age: Int)

class UserManager {
    fun validateUser(user: User): Boolean =
        user.email.contains("@") && user.age >= 18

    fun saveUserToDatabase(user: User) {
        println("INSERT INTO users VALUES ('${user.name}', '${user.email}')")
    }

    fun sendWelcomeEmail(user: User) {
        println("Sending email to: ${user.email}")
    }
}