package com.example.p4.task5

class Guest(name: String) : User(name) {
    override fun describe() {
        println("Гость: $name")
    }
}