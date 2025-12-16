package com.kotlindb


// database in memory
val db: MutableMap<Int, Member> = mutableMapOf()
var currentID: Int = 0


// data class to represent the object
data class Member(var name: String, var password: String)


// function to add users in the database
fun addUsersToDb(user: Member) {
    currentID += 1
    db[currentID] = user

    //map[key] = value is equivalent to map.put(key, value)—both add or update an entry.
    //In a MutableMap, keys have no fixed position—assigning a value to a new key creates it dynamically, and access is always by key, not by index.
}




// func to creating user and generating a password
fun creatingUser() {
    print("Write your first and last name: ")
    val fullName = readln()

    print("Write birth year: ")
    val birthYear = readln()

    val firstName = fullName.split(" ")

    // generating name and password
    val username = "${fullName.replace("\\s".toRegex(), "")}${birthYear.takeLast(2)}"
    val password = "${firstName[0]}${birthYear.takeLast(2)}*"

    addUsersToDb(Member(username, password))
    //creating a Member object (instance)  dynamically (with parameters) and passing it directly to the function without storing it in a variable, saving both memory and code.
}

// find user by name
fun searchUser() {
    print("Write the first name you're looking for: ")
    val partialName = readln()

    db.filterValues { it.name.contains(partialName, ignoreCase = true) }
        .forEach { (key, member) ->
            println("Found '$partialName' in $member (ID = $key)")
        }
}

// delete the user by ID
fun deleteUserById(id: Int) {
    if (db.remove(id) != null) {
        println("User with ID $id has been removed.")
    } else {
        println("ID $id not found.")
    }
}

//update user
fun updateUserById(id: Int) {
    val user = db[id]
    if (user != null) {
        print("Enter new username: ")
        user.name = readln()

        print("Enter new password: ")
        user.password = readln()

        println("User with ID $id has been updated.")
    } else {
        println("ID $id not found.")
    }
}


fun main() {
    println("Initial DB: $db")

    var checking = true
    while (checking) {
        print("Do you want to add names or not? y/n: ")
        val response = readln()
        if (response == "y") {
            creatingUser()
        } else {
            checking = false
        }
    }

    println("\nSearching users...")
    searchUser()

    println("\nFinal DB: $db")
}
