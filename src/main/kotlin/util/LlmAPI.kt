package util

import dataclass.SQLData
import io.github.ollama4j.OllamaAPI
import io.github.ollama4j.models.response.OllamaResult

class LlmAPI {

    fun buildPrompt(data: MutableList<SQLData>) = "These are the temperatures gathered from a Sensor of the past hour" +
            "at 5 minute increments. If there are any irregularities at all return one word ERROR, else print PASS. Data here: $data"

    fun queryLLM(prompt: String): OllamaResult? {
        val host = "http://localhost:11434/"
        val ollamaAPI = OllamaAPI(host)
        val response: OllamaResult? = ollamaAPI.generate(
            "gemma3:4b",
            prompt,
            null
        )
        return response
    }
}