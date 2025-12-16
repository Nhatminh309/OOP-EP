package isd.aims.main.entity.report;

public class ProfitReportRow {
    private int id;
    private String title;
    private int price;
    private int value;
    private int qty;
    private int profit;

    public ProfitReportRow(int id, String title, int price, int value, int qty) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.value = value;
        this.qty = qty;
        this.profit = (price - value) * qty;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public int getPrice() { return price; }
    public int getValue() { return value; }
    public int getQty() { return qty; }
    public int getProfit() { return profit; }
}
