import java.util.*;

abstract class Column<T> {
    protected String name;
    protected List<T> values;

    public Column(String name) {
        values = new ArrayList<>();
        this.name = name;
    }

    public String getName() {
        return name;
    }

    protected abstract T parse(String str);

    public abstract String formatValue(T value);

    public void addValueFromString(String str) {
        values.add(parse(str));
    }

    public List<T> getValues() {
        return values;
    }
}
