public class StringColumn extends Column<String> {
    public StringColumn(String name) {
        super(name);
    }

    @Override
    protected String parse(String str) {
        return str;
    }

    @Override
    public String formatValue(String value) {
        return "\"" + value + "\"";
    }
}
