public class PaidState implements OrderState{
    @Override
    public void next(Order context) {
        context.setState(new ShippedState());
    }

    @Override
    public void printStatus() {
        System.out.println("Заказ оплачен");
    }
}
