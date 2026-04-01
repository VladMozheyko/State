//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        /*
        Паттрен "Состояние" - "State"
        1) Создать контракт с перезодом к следующему состоянию и обработкой состояния
        2) Создать класс(контекст) для состояний. С композицией состояния и вызовами обработки состояния
        3) Создаем конкретные состояния, которые реализуют контракт состояния

        ДЗ
        1) Придумать своб предметную область для паттерна и реализовать его

         */



        Order order = new Order();

        NewState newState = new NewState();
        order.setState(newState);
        order.printStatus();
        order.next();

        order.printStatus();
        order.next();

        order.printStatus();
        order.next();

        order.printStatus();
        order.next();

        order.printStatus();
        order.next();
    }
}