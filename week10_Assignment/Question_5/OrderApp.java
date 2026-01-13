package week10_Assignment.Question_5;

public class OrderApp
{
    public static void main(String[] args)
    {
        System.out.println("========== E-Commerce Order System ==========\n");
        
        NormalOrder order1 = new NormalOrder(101, "Ram Sharma", 5000.0);
        System.out.println("Normal Order 1:");
        System.out.println(order1.toString());
        System.out.println("Final Amount: Rs." + order1.calculateFinalAmount());
        System.out.println();
        
        NormalOrder order2 = new NormalOrder(102, "Sita Thapa", 3000.0);
        System.out.println("Normal Order 2 (with discount):");
        System.out.println(order2.toString());
        System.out.println("Final Amount (with Rs.500 discount): Rs." + order2.calculateFinalAmount(500.0));
        System.out.println();
        
        PremiumOrder order3 = new PremiumOrder(201, "Hari Bahadur", 8000.0);
        System.out.println("Premium Order 1:");
        System.out.println(order3.toString());
        System.out.println("Final Amount: Rs." + order3.calculateFinalAmount());
        System.out.println();
        
        PremiumOrder order4 = new PremiumOrder(202, "Gita Poudel", 10000.0);
        System.out.println("Premium Order 2 (with discount):");
        System.out.println(order4.toString());
        System.out.println("Final Amount (with Rs.1000 discount): Rs." + order4.calculateFinalAmount(1000.0));
        System.out.println();
        
        System.out.println("========== Invoice Summary ==========");
        System.out.println("Total Orders Processed: 4");
        System.out.println("Normal Orders: 2");
        System.out.println("Premium Orders: 2");
    }
}
