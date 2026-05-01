package id.ac.polbeng.Hakimi.test_kelas

open class Mahasiswa(var nama: String, var nrp: Int) {
    open fun info() {
        // Menggunakan string template agar lebih rapi dan aman
        println("$nama\n$nrp")
    }

    // Gunakan override karena toString() adalah fungsi bawaan dari kelas Any
    override fun toString(): String {
        return "Mahasiswa{nama= $nama, nrp= $nrp}"
    }
}

class KetuaHima(nama: String, nrp: Int, val jurusan: String) : Mahasiswa(nama, nrp) {
    // Di Kotlin tidak perlu @Override, cukup keyword override
    override fun info() {
        println("$nama\n$nrp\n$jurusan")
    }
}

fun main() {
    val budi = Mahasiswa("Budi Gunawan", 1106123)
    val anton = KetuaHima("Anton", 1106789, "Teknik Informatika")

    println(anton.toString())
    println()

    anton.info()
    println("Jenis Kelas = ${anton.javaClass.simpleName}")
    println()

    budi.info()
    println("Jenis Kelas = ${budi.javaClass.simpleName}")

    val ucok = KetuaHima("Ucok", 1105239, "Teknik Elektro")
    println()

    ucok.info()
    println("Jenis Kelas = ${ucok.javaClass.simpleName}")
}