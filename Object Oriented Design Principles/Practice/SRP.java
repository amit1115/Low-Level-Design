import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<String> items;
    private List<Integer> quantities;
    private List<Double> prices;
    private String status;
    
    public Order()
    {
        this.items = new ArrayList<>();
        this.quantities = new ArrayList<>();
        this.prices = new ArrayList<>();
        this.status = "open";
    }

    public void addItems(String item, int quantity, double price) 
    {
        items.add(item);
        quantities.add(quantity);
        prices.add(price);
    }

    public double totalPrice()
    {
        double total = 0;
        for(int i=0;i<items.size();i++)
        {
            total += quantities.get(i) * prices.get(i);
        }

        return total;
    }

    public void pay(String paymentType, int securityCode)
    {
        if("Debit".equals(paymentType))
        {
            System.out.println("Processing debit payment type");
            System.out.println("Verifying security code :" + securityCode);
            status = "paid";
        }
        else if("Credit".equals(paymentType))
        {
            System.out.println("Processing credit payment type");
            System.out.println("Verifying security code :" + securityCode);
            status = "paid";
        }
        else
        {
            throw new RuntimeException("Unknown Payment Type : " + paymentType);
        }
    }

    public static void main(String[] args) {
        Order order = new Order();
        order.addItems("Books", 1, 100);
        order.addItems("Chips", 10, 200);
        order.addItems("Iphone", 1, 150000);

        System.out.println(order.totalPrice());
        order.pay("Debit", 12345);
    }
}
