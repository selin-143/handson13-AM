package bookingservis.dao

import bookingservis.db.Database

class MekanikDao {

    fun createTable() {
        Database.connect().use {
            it.createStatement().execute("""
                CREATE TABLE IF NOT EXISTS mekanik (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nama TEXT NOT NULL
                )
            """)
        }
    }

    fun insert(nama: String) {
        Database.connect().use {
            it.prepareStatement(
                "INSERT INTO mekanik(nama) VALUES (?)"
            ).apply {
                setString(1, nama)
                executeUpdate()
            }
        }
    }
}