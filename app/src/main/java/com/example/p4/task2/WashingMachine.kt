package com.example.p4.task2

class WashingMachine(name: String) : Appliance(name) {
    override fun turnOn() {
        println("$name: Стиральная машина включена")
    }

    override fun turnOff() {
        println("$name: Стиральная машина выключена")
    }
}