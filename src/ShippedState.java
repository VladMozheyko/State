public class ShippedState implements OrderState{
    @Override
    public void next(Order context) {
        context.setState(new DeliveredState());

    }

    @Override
    public void printStatus() {
        System.out.println("Заказ отправлен!");
    }
}
