import java.time.LocalDate;
import java.util.List;

public class Order
{
    private Customer customer;
    private int id;
    private LocalDate orderDate;
    private List<Product> products;

    public Order(Customer customer, int id, LocalDate orderDate, List<Product> products) {
        this.customer = customer;
        this.id = id;
        this.orderDate = orderDate;
        this.products = products;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public double getTotalPrice()
    {
        double price = 0;

        for (Product product : this.getProducts())
        {
            price += product.getPrice();
        }

        return price + 2.5;
    }
}
