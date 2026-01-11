package bookingservis.model

import bookingservis.util.StatusBooking

data class Booking(
    val id: Int = 0,
    val servisId: Int,
    val mekanikId: Int,
    val tanggal: String,
    val jam: String,
    val status: StatusBooking
)