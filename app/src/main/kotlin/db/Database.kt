package bookingservis.db

import java.sql.Connection
import java.sql.DriverManager

object Database {

    private const val DB_URL = "jdbc:sqlite:booking_servis.db"

    init {
        Class.forName("org.sqlite.JDBC")
    }

    fun connect(): Connection {
        val conn = DriverManager.getConnection(DB_URL)
        conn.createStatement().execute("PRAGMA foreign_keys = ON")
        return conn
    }
}