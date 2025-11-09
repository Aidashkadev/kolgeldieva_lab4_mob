package com.example.p4.task2

class Microwave(name: String) : Appliance(name) {
    override fun turnOn() {
        println("$name: Микроволновка включена")
    }

    override fun turnOff() {
        println("$name: Микроволновка выключена")
    }
}