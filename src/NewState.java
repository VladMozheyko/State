public class NewState implements OrderState{
    @Override
    public void next(Order context) {
        context.setState(new PaidState());
    }

    @Override
    public void printStatus() {
        System.out.println("Заказ создан");
    }
}
