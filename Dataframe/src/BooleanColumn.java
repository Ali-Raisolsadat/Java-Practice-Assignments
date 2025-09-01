public class BooleanColumn extends Column<Boolean> {
    public BooleanColumn(String name) {
        super(name);
    }

    @Override
    protected Boolean parse(String str) {
        return str.equals("true");
    }

    @Override
    public String formatValue(Boolean value) {
        return value ? "1" : "0";
    }
}
