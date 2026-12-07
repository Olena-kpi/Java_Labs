package workshop.task_2_2;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.IntStream;

/**
 * Created by olenasyrota on 6/28/16.
 */
public class Order {

    private static int nextOrderNumber = 1;

    private final int orderNumber;
    private final List<LineItem> lineItems = new ArrayList<>();
    private boolean isDelivered;

    public Order() {
        this.orderNumber = nextOrderNumber;
        nextOrderNumber += 1;
    }

    public static void resetNextOrderNumber() {
        nextOrderNumber = 1;
    }

    public void deliver() {
        this.isDelivered = true;
    }

    public boolean isDelivered() {
        return this.isDelivered;
    }

    public void addLineItem(LineItem aLineItem) {
        this.lineItems.add(aLineItem);
    }

    /* Додає в замовлення quantity однакових позицій. */
    public void addLineItems(int quantity, String name, double value) {
        IntStream.range(0, quantity).forEach(i -> this.lineItems.add(new LineItem(name, value)));
    }

    public List<LineItem> getLineItems() {
        return this.lineItems;
    }

    @Override
    public String toString() {
        return "order " + this.orderNumber + " items: " + this.lineItems.size();
    }

    /* Загальна вартість усіх позицій замовлення. */
    public double getValue() {
        return this.lineItems.stream().mapToDouble(LineItem::getValue).sum();
    }

    /* Вартість найдорожчої позиції (0, якщо позицій немає). */
    public double getMostExpensiveItemValue() {
        return this.lineItems.stream().mapToDouble(LineItem::getValue).max().orElse(0.0);
    }
}
