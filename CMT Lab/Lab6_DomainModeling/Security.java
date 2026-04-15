public class Security {
    private String symbol;
    private String name;
    private String exchange;

    public Security(String symbol, String name, String exchange) {
        this.symbol = symbol;
        this.name = name;
        this.exchange = exchange;
    }

    public String getSymbol() { return symbol; }
    public String getName() { return name; }
    public String getExchange() { return exchange; }

    @Override
    public String toString() {
        return "Security[Symbol=" + symbol + ", Name=" + name + ", Exchange=" + exchange + "]";
    }
}
