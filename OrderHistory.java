package restaurantorderingsystems;

import java.util.ArrayDeque;
import java.util.Deque;

public class OrderHistory {
    private final Deque<OrderMemento> history = new ArrayDeque<>();

    public void saveMemento(OrderMemento memento) {
        history.push(memento);
    }

    public OrderMemento undo() {
        if (history.isEmpty()) {
            return null;
        }
        return history.pop();
    }
}