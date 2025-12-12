import java.time.LocalDate;
public class OrderRequest {
    public String userName;
    public int productId;
    public int qty;
    public double price;
    public String address;
    public boolean urgentFlag;
    public String notes;
    public LocalDate date;
    public OrderRequest(String userName, int productId, int qty, double price,
                        String address, boolean urgentFlag, String notes,
                        LocalDate date) {
        this.userName = userName;
        this.productId = productId;
        this.qty = qty;
        this.price = price;
        this.address = address;
        this.urgentFlag = urgentFlag;
        this.notes = notes;
        this.date = date;
    }
}