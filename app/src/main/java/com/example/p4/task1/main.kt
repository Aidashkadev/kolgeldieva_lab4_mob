package com.example.p4.task1

import com.example.p4.task5.Admin
import com.example.p4.task5.Guest
import com.example.p4.task5.checkAccess

fun main() {
    val admin = Admin("Айбек")
    val guest = Guest("Бекзат")

    admin.describe()
    checkAccess(admin)

    guest.describe()
    checkAccess(guest)
}