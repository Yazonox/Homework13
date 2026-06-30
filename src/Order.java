import java.util.Arrays;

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
            if (element.equals(order1.basket[i])) {
                i++;
            } else {
                res = false;
                break;
            }
        }

        return res;

    }
}
