package src;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hola Mundo - commit 1 para el reto");
        Saludo saludo = new Saludo();
        saludo.mostrarSaludo();

        Despedida d = new Despedida();
        d.mostrarDespedida();
    }
}
