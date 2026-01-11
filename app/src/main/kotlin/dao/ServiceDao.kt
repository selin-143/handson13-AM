package bookingservis.dao

import bookingservis.db.Database

class ServisDao {

    fun createTable() {
        Database.connect().use {
            it.createStatement().execute("""
                CREATE TABLE IF NOT EXISTS servis (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nama TEXT NOT NULL
                )
            """)
        }
    }

    fun insert(nama: String) {
        Database.connect().use {
            it.prepareStatement(
                "INSERT INTO servis(nama) VALUES (?)"
            ).apply {
                setString(1, nama)
                executeUpdate()
            }
        }
    }
}