import java.util.Hashtable;

public class AgendaTelefonica {
    public static void main(String[] args) {

        Hashtable<String, String> agenda = new Hashtable<>();

        
        agenda.put("Ana", "1234");
        agenda.put("Luis", "5678");
        agenda.put("Carlos", "9999");

       
        System.out.println("Agenda:");
        System.out.println(agenda);

      
        System.out.println("Teléfono de Luis: " + agenda.get("Luis"));

        
        agenda.remove("Carlos");

        
        System.out.println("Agenda actualizada:");
        System.out.println(agenda);
    }
}
