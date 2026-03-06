package problem3;

import java.util.Comparator;
import java.util.List;

public class OrderService {

    public static class Order {
        private String id;
        private int price;

        public Order(String id, int price) {
            this.id = id;
            this.price = price;
        }

        private String getId() {
            return id;
        }

        private int getPrice() {
            return price;
        }
    }


    /**
     * TODO
     *
     * price 내림차순
     * price 같으면 id 오름차순
     *
     * 정렬해서 반환하세요.
     */
    public List<Order> sortOrders(List<Order> orders) {

        orders.sort(
                Comparator.comparing(Order::getPrice).reversed()
                        .thenComparing(Order::getId)
        );

        return orders;
    }
}