public class OrderService {
    private LogService logService;
    public OrderService(LogService logService) { this.logService = logService; }
    public double applyDiscount(UserType type, double bill) {
        switch (type) {
            case REGULAR -> bill -= 10;
            case PREMIUM -> bill -= 2;
            case VIP -> bill -= 1;
        }
        return bill;
    }
    public void processOrder(OrderRequest req, UserType userType, PaymentHandler payment) {
        logService.addLog("Start: " + req.userName);
        int qty = req.urgentFlag ? req.qty + 1 : req.qty;
        if (qty <= 0 || req.price <= 0) {
            System.out.println("Invalid quantity or price");
            return;
        }
        double total = (qty * req.price) + 10 + 20;
        total = applyDiscount(userType, total);
        printReceipt(req, qty, total);
        payment.handlePayment();
        logService.addLog("End: " + req.userName);
    }
    private void printReceipt(OrderRequest req, int qty, double total) {
        System.out.println("----- ORDER REPORT -----");
        System.out.println("User: " + req.userName);
        System.out.println("Product: " + req.productId);
        System.out.println("Quantity: " + qty);
        System.out.println("Total: " + total);
        System.out.println("Date: " + req.date);
    }
}