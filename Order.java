package restaurantorderingsystems;

import java.util.ArrayList;
import java.util.List;

public class Order extends OrderObservableAPI {
    private List<OrderObserverAPI> observers = new ArrayList<>();
    private List<MenuItemAPI> itemsInOrder = new ArrayList<>();
    private String orderDetails = "";
    private boolean isCancelled = false;

    @Override
    public void addItemToOrder(MenuItemAPI item) {
        System.out.println("Add " + item + " to Order.\n");
        itemsInOrder.add(item);
    }

    @Override
    public void removeItemFromOrder(MenuItemAPI item) {
        itemsInOrder.remove(item);
    }

    @Override
    public void placeOrder() {
        for (MenuItemAPI item : itemsInOrder) {
            this.orderDetails += item.getName() + "|";
        }
        notifyObservers();
    }

    public void cancelOrder() {
        this.isCancelled = true;
        this.orderDetails = "CANCELLED";
        notifyObservers();
    }

    public OrderMemento saveToMemento() {
        return new OrderMemento(this.itemsInOrder, this.orderDetails, this.isCancelled);
    }

    public void restoreFromMemento(OrderMemento memento) {
        if (memento == null) {
            return;
        }
        this.itemsInOrder = memento.getItemsSnapshot();
        this.orderDetails = memento.getOrderDetailsSnapshot();
        this.isCancelled = memento.isCancelledSnapshot();
        notifyObservers();
    }

    public boolean isCancelled() {
        return isCancelled;
    }

    @Override
    public void addObserver(OrderObserverAPI observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(OrderObserverAPI observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (OrderObserverAPI observer : observers) {
            observer.update(orderDetails);
        }
    }

    @Override
    public void setPaymentProcessor(PaymentProcessorAPI paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
        System.out.println("Set payment strategy \"" + this.paymentProcessor.getStrategy().getName() + "\" to Order.\n");
    }

    @Override
    public void processPayment(double amount) {
        paymentProcessor.processPayment(amount);
    }

    @Override
    public String toString() {
        String detail = "";
        for (MenuItemAPI item : itemsInOrder) {
            detail += item;
        }
        return detail;
    }
}