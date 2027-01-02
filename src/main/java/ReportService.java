import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.cfg.JsonNodeFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

public class ReportService {

    private final ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule()).enable(SerializationFeature.INDENT_OUTPUT).disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS).enable(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS).configure(JsonNodeFeature.STRIP_TRAILING_BIGDECIMAL_ZEROES, false).setSerializationInclusion(JsonInclude.Include.NON_NULL);

    public void exportJson(Report report, Path file) throws IOException {
        mapper.writeValue(file.toFile(), report);
    }

    public void exportCsv(List<CategorySummary> summaries, Path file) throws IOException {

        String header = "category,item_count,revenue,average_price";

        String rows = summaries.stream().map(s -> String.join(",", csvField(s.category()), Long.toString(s.itemCount()), s.revenue().toPlainString(), s.averagePrice().toPlainString())).collect(Collectors.joining(System.lineSeparator()));

        Files.writeString(file, header + System.lineSeparator() + rows);
    }

    private String csvField(String text) {

        if (text.contains(",") || text.contains("\"") || text.contains("\n") || text.contains("\r")) {

            return "\"" + text.replace("\"", "\"\"") + "\"";
        }

        return text;
    }

    public Report loadReport(Path file) throws IOException {
        return mapper.readValue(file.toFile(), Report.class);
    }

    public List<Sale> readFromApiResponse(Path file) throws IOException {

        JsonNode root = mapper.readTree(file.toFile());

        if (!"ok".equals(root.path("status").asText())) {
            throw new IllegalStateException("Status odpowiedzi API jest inny niż ok");
        }

        JsonNode sales = root.path("data").path("sales");

        if (!sales.isArray()) {
            throw new IllegalArgumentException("Brak tablicy data.sales");
        }

        return mapper.convertValue(sales, new TypeReference<List<Sale>>() {
        });
    }
}