package util

import dataclass.SQLData
import java.sql.Connection
import java.sql.DriverManager
import java.sql.ResultSet
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class SQLReader {
    private val url = "jdbc:sqlite:sensor_record_data/temperatures.db"

    private fun formatTime(time: LocalDateTime) = time.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))

    private fun queryDatabase(query: String): MutableList<SQLData> {
        val results = mutableListOf<SQLData>()
        DriverManager.getConnection(url).use { conn: Connection ->
            conn.createStatement().use { stmt ->
                val rs: ResultSet = stmt.executeQuery(query)
                while (rs.next()) {
                    results.add(
                        SQLData(
                            id = rs.getInt("id"),
                            temperature = rs.getDouble("temperature"),
                            createdAt = rs.getString("created_at")
                        )
                    )
                }
            }
        }
        return results
    }

    fun fetchDataTime(time: LocalDateTime): MutableList<SQLData> {
        val formattedTime = formatTime(time)
        val query = "select * from temps where created_at > '$formattedTime'"
        val results = queryDatabase(query)
        return results
    }
}