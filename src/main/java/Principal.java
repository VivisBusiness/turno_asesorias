import java.util.Scanner;

public class Principal {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    ColaTurnos cola = new ColaTurnos();
    int contador = 1;
    int opcion; // Variable para almacenar la opción elegida

    do {
      System.out.println("\n===== SISTEMA DE TURNOS =====");
      System.out.println("1. Generar turno");
      System.out.println("2. Asignar turno a asesor");
      System.out.println("3. Atender y eliminar turno");
      System.out.println("4. Mostrar turnos");
      System.out.println("5. Salir");
      System.out.print("Seleccione una opción: ");

      opcion = sc.nextInt();
      sc.nextLine();

      switch (opcion) {
        case 1:
          String codigo = "T" + contador++; // Genera un código automático
          Turno nuevo = new Turno(codigo);
          cola.agregarTurno(nuevo);
          System.out.println("Turno generado: " + codigo);
          break;

        case 2:
          System.out.print("Código del turno: ");
          String cod = sc.nextLine();
          Turno encontrado = cola.buscarTurno(cod);
          if (encontrado != null) {
            System.out.print("Nombre del asesor: ");
            String asesor = sc.nextLine();
            encontrado.setAsesor(asesor);
            System.out.println("Turno asignado correctamente.");
          } else {
            System.out.println("Turno no encontrado.");
          }
          break;

        case 3:
          Turno atendido = cola.atenderTurno(); // Atiende el primer turno
          if (atendido != null) {
            System.out.println("Turno atendido:");
            System.out.println(atendido);
          } else {
            System.out.println("No existen turnos.");
          }
          break;

        case 4:
          // Muestra todos los turnos
          System.out.println("\nLISTA DE TURNOS");
          cola.mostrarTurnos();
          break;

        case 5:
          System.out.println("Programa finalizado.");
          break;

        default:
          System.out.println("Opción incorrecta.");
      }

    } while (opcion != 5);

    sc.close();
  }
}
