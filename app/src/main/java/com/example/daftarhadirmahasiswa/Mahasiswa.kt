package com.example.daftarhadirmahasiswa

data class Mahasiswa(
    val nama: String,
    val nim: String,
    val Status: Status
)
enum class Status{
    HADIR,
    ALFA,
    TIDAKHADIR,
    SAKIT

}