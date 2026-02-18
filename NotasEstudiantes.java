import java.util.Hashtable;

public class NotasEstudiantes {
    public static void main(String[] args) {

        Hashtable<String, Integer> notas = new Hashtable<>();

        
        notas.put("Pedro", 85);
        notas.put("María", 90);
        notas.put("Juan", 78);

        
        System.out.println("Calificaciones:");
        System.out.println(notas);

        
        System.out.println("Nota de María: " + notas.get("María"));

        
        notas.put("Juan", 82);

        
        System.out.println("Notas actualizadas:");
        System.out.println(notas);
    }
}
