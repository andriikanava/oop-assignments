import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

public class Store
{
    private List<Order> orders;

    public Store()
    {
        this.orders = new ArrayList<>();
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void addOrder(Order order)
    {
        if (order.getTotalPrice() >= 15)
        {
            this.orders.add(order);
        }
    }

    public Order pickUp(int id, Customer customer)
    {
        for (Order order : this.orders)
        {
            if (order.getId() == id && order.getCustomer() == customer)
            {
                this.orders.remove(order);

                return order;
            }
        }
        return null;
    }

    public double getTotal()
    {
        double total = 0;
        for (Order order : this.getOrders())
        {
            total += order.getTotalPrice();
        }

        return total;
    }

    public void removeOldOrders()
    {
        for (Order order : this.getOrders())
        {
            LocalDate today = LocalDate.now();
            int orderAge = Period.between(order.getOrderDate(), today).getDays();
            if (orderAge == 14)
            {
                this.orders.remove(order);
            }
        }
    }
}
