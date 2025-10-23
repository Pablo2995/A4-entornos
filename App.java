public class App {
    public static void main(String[] args) throws Exception {
        Contador c = new contador (5,20);
        c.contar();
        int resultado = c.sumar();
        System.out.println("La suma es: " + resultado); 
    }
}
