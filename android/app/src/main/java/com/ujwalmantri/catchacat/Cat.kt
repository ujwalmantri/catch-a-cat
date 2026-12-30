package com.ujwalmantri.catchacat

data class Cat(
    val id: Int,
    val name: String,
    val locality: String,
    var numberOfSightings: Int = 1
)

fun describe(cat: Cat): String {
    return "${cat.name}, seen ${cat.numberOfSightings} times in ${cat.locality}"
}