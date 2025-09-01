public class IntColumn extends Column<Integer> {
    public IntColumn(String name) {
        super(name);
    }

    @Override
    protected Integer parse(String str) {
        return Integer.parseInt(str.trim());
    }

    @Override
    public String formatValue(Integer value) {
        return String.valueOf(value);
    }
}
