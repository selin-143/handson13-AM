package bookingservis.dao

import bookingservis.db.Database
import bookingservis.model.Booking
import bookingservis.util.StatusBooking

class BookingDao {

    fun createTable() {
        Database.connect().use {
            it.createStatement().execute("""
                CREATE TABLE IF NOT EXISTS booking (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    servis_id INTEGER NOT NULL,
                    mekanik_id INTEGER NOT NULL,
                    tanggal TEXT NOT NULL,
                    jam TEXT NOT NULL,
                    status TEXT NOT NULL,
                    FOREIGN KEY (servis_id) REFERENCES servis(id),
                    FOREIGN KEY (mekanik_id) REFERENCES mekanik(id)
                )
            """)
        }
    }

    fun insert(booking: Booking) {
        Database.connect().use {
            it.prepareStatement("""
                INSERT INTO booking
                (servis_id, mekanik_id, tanggal, jam, status)
                VALUES (?, ?, ?, ?, ?)
            """).apply {
                setInt(1, booking.servisId)
                setInt(2, booking.mekanikId)
                setString(3, booking.tanggal)
                setString(4, booking.jam)
                setString(5, booking.status.name)
                executeUpdate()
            }
        }
    }
}