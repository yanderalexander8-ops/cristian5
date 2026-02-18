import java.util.Hashtable;

public class PreciosProductos {
    public static void main(String[] args) {

        Hashtable<String, Double> precios = new Hashtable<>();

        
        precios.put("Pan", 1.50);
        precios.put("Leche", 2.00);
        precios.put("Arroz", 3.25);

      
        System.out.println("Lista de precios:");
        System.out.println(precios);

      
        System.out.println("Precio del Pan: $" + precios.get("Pan"));

        
        precios.remove("Leche");

        
        System.out.println("Precios actualizados:");
        System.out.println(precios);
    }
}
