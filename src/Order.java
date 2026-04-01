public class Order {
    private OrderState state;

    public Order() {

    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public void next(){
        state.next(this);
    }

    public void printStatus(){
        state.printStatus();
    }
}
