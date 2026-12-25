package restaurantorderingsystems;

import java.util.ArrayList;
import java.util.List;

public class OrderMemento {
    private final List<MenuItemAPI> itemsSnapshot;
    private final String orderDetailsSnapshot;
    private final boolean cancelledSnapshot;

    public OrderMemento(List<MenuItemAPI> itemsInOrder, String orderDetails, boolean isCancelled) {
        this.itemsSnapshot = new ArrayList<>(itemsInOrder);
        this.orderDetailsSnapshot = orderDetails;
        this.cancelledSnapshot = isCancelled;
    }

    public List<MenuItemAPI> getItemsSnapshot() {
        return new ArrayList<>(itemsSnapshot);
    }

    public String getOrderDetailsSnapshot() {
        return orderDetailsSnapshot;
    }

    public boolean isCancelledSnapshot() {
        return cancelledSnapshot;
    }
}