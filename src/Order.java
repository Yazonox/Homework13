import java.util.Arrays;
import java.util.Objects;

public class Order {

    private String customer;
    private Product[] basket;

    public Order(String customer, Product[] basket) {
        this.customer = customer;
        this.basket = basket;
    }

    @Override
    public String toString() {
        return "Покупатель: " + this.customer + ",  корзина: " + Arrays.toString(this.basket);
    }

    @Override
    public boolean equals(Object ord) {
        if (this == ord) {
            return true;
        }

        if (ord == null || getClass() != ord.getClass()) {
            return false;
        }

        Order order1 = (Order) ord;

        int i = 0;
        boolean res = true;

        for (Product element : this.basket) {
            if (element == null) {
                System.out.println("Сравниваемый продукт отсутствует в корзине");
                res = false;
                break;
            }
            if (element != null && element.equals(order1.basket[i])) {
                i++;
            } else {
                res = false;
                break;
            }
        }
        boolean casEquals = Objects.equals(customer, order1.customer);
        return casEquals == true && res == true;

    }
}
