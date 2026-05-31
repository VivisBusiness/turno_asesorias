public class Nodo {
  Turno turno;
  Nodo siguiente;

  public Nodo(Turno turno) {
    this.turno = turno; // Guarda el turno recibido
    this.siguiente = null;
  }
}
