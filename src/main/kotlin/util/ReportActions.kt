package util

import java.io.File
import java.time.LocalDateTime

class ReportActions {
    private val file = "report.txt"

    fun chooseAction(response: String) {
        if (response == "PASS\n" || response == "ERROR\n") {
            pass(response)
        } else {
            throw Exception("An unexpected result was generated: $response")
        }
    }

    fun pass(response: String) {
        val dateTime = LocalDateTime.now()
        File(file).appendText("$dateTime - $response")
    }
}