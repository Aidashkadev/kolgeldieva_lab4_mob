package com.example.p4.task5

interface Authorizable {
    fun authorize(password: String): Boolean
}