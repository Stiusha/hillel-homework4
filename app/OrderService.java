public class OrderService {
    public double totalSales(double unitPrice, int numberOfSales ) {
        return unitPrice * numberOfSales;
    }

    public double salesByDay(double totalSales, int days) {
        return totalSales / days;
    }

    public void printOrder(int productId, String productName, int days, double totalSales, double salesByDay) {
        System.out.println("Product No " + productId + ": " + productName + ",");
        System.out.println("total sales for " + days + " days is EUR " + String.format("%.2f", totalSales) + ",");
        System.out.println("sales by day is EUR " + String.format("%.2f", salesByDay) + ".");
    }
}
