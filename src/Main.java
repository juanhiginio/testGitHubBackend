//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Manager manager = new Manager();
        manager.addNumero(5);
        manager.addNumero(6);
        manager.addNumero(7);
        manager.addNumero(8);
        manager.addNumero(9);
        manager.addNumero(10);
        System.out.println("La suma de los números del arreglo es: " + manager.getSuma());
    }
}