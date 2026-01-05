public class Main {
    public static void main(String[] args) {
        OrderService orderService = new OrderService();

        double totalSales = orderService.totalSales(400.45, 6);
        double salesByDay = orderService.salesByDay(totalSales, 5);
        orderService.printOrder(1, "smartphone", 5, totalSales, salesByDay);

        totalSales = orderService.totalSales(860.48, 9);
        salesByDay = orderService.salesByDay(totalSales, 7);
        orderService.printOrder(2, "laptop", 7, totalSales, salesByDay);
    }
}