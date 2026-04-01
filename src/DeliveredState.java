public class DeliveredState implements OrderState {
    @Override
    public void next(Order context) {
        System.out.println("Заказ уже доставлен");
    }

    @Override
    public void printStatus() {
        System.out.println("Заказ доставлен");
    }
}
