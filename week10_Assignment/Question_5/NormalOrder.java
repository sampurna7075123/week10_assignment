package week10_Assignment.Question_5;

public class NormalOrder extends Order
{
    public NormalOrder(int orderId, String customerName, double amount)
    {
        super(orderId, customerName, amount);
    }

    public double calculateFinalAmount()
    {
        return super.calculateFinalAmount();
    }

    public double calculateFinalAmount(double discountAmount)
    {
        return super.calculateFinalAmount() - discountAmount;
    }
}