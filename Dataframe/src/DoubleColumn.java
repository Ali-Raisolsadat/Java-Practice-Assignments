public class DoubleColumn extends Column<Double>{
    public DoubleColumn(String name) {
        super(name);
    }

    @Override
    protected Double parse(String str) {
        return Double.parseDouble(str);
    }

    @Override
    public String formatValue(Double value) {
        return String.valueOf(value);
    }
}
