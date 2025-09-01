import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class DataFrame {
    private final List<Column<?>> schema;
    private final List<List<Object>> rows; // Each row = list of values

    public DataFrame(List<Column<?>> schema) {
        this.schema = schema;
        this.rows = new ArrayList<>();
    }

    public void addRow(String[] values) {
        if (values.length != schema.size()) {
            throw new IllegalArgumentException("Row length does not match schema size");
        }

        List<Object> row = new ArrayList<>();
        for (int i = 0; i < values.length; i++) {
            row.add(schema.get(i).parse(values[i])); // parse each value correctly
        }
        rows.add(row);
    }

    public void writeCSV(String fileName) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            // Write header
            for (int i = 0; i < schema.size(); i++) {
                writer.write(schema.get(i).getName());
                if (i < schema.size() - 1) writer.write(",");
            }
            writer.newLine();

            // Write rows
            for (List<Object> row : rows) {
                for (int i = 0; i < row.size(); i++) {
                    writer.write(row.get(i).toString()); // row is List<Object>
                    if (i < row.size() - 1) writer.write(",");
                }
                writer.newLine();
            }
        }
    }


}
