
import java.util.Scanner;

public class LiquidContainers2 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        Container contenedor1 = new Container();
        Container contenedor2 = new Container();

        while (true) {
            System.out.println("First: " + contenedor1);
            System.out.println("Second: " + contenedor2);
            System.out.print("> ");

            String input = scan.nextLine();
            if (input.equals("quit")) {
                break;
            }
            
            String[] string = input.split(" ");
            
            String comando = string[0];
            int cantidad = Integer.valueOf(string[1]);
            
            if (comando.equals("add")) {
                contenedor1.add(cantidad);
            } else if (comando.equals("move")) {
                if (cantidad > contenedor1.contains()) {
                    cantidad = contenedor1.contains();
                }
                
                contenedor2.add(cantidad);
                contenedor1.remove(cantidad);
                
            } else if (comando.equals("remove")) {
                contenedor2.remove(cantidad);
            }
        }
    }

}
