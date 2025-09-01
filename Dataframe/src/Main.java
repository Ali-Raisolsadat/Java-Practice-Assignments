import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String inputFile = "C:\\Users\\AliPe\\Documents\\Java Practice\\Dataframe\\src\\sample_data.txt";
        String outputFile = "C:\\Users\\AliPe\\Documents\\Java Practice\\Dataframe\\src\\sample_output.csv";
        String delimiter = "\\|";

        List<Column<?>> schema = List.of(
                new StringColumn("name"),
                new IntColumn("age"),
                new DoubleColumn("height"),
                new DoubleColumn("weight"),
                new BooleanColumn("employed")
        );

        DataFrame df = new DataFrame(schema);

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {
            String line = br.readLine(); // read header and ignore
            while ((line = br.readLine()) != null) {
                String[] values = line.split(delimiter);
                if (values.length != schema.size()) {
                    System.err.println("Skipping line: " + line);
                    continue;
                }
                df.addRow(values);
            }
            df.writeCSV(outputFile);
            System.out.println("CSV written successfully to " + outputFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}