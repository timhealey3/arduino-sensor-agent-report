import dataclass.SQLData
import util.LlmAPI
import util.ReportActions
import util.SQLReader
import java.time.Duration
import java.time.LocalDateTime

fun main() {
    // get the time of the last hour
    val lastHourDateTime = LocalDateTime.now().minus(Duration.ofHours(1000))
    // get sql data
    val sqlData = SQLReader()
    val lastHourData: MutableList<SQLData> = sqlData.fetchDataTime(lastHourDateTime)
    // build prompt
    val llm = LlmAPI()
    val prompt = llm.buildPrompt(lastHourData)
    // query LLM
    val llmResult = llm.queryLLM(prompt)
    val response = llmResult?.response.toString()
    // decide agent action
    val actions = ReportActions()
    actions.chooseAction(response)
}