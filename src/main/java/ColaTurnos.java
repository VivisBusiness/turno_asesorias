public class ColaTurnos {

  private Nodo frente;
  private Nodo fin;

  public ColaTurnos() {
    frente = null;
    fin = null;
  }

  public boolean estaVacia() {
    return frente == null;
  }

  // Agrega un turno al final de la cola
  public void agregarTurno(Turno turno) {
    Nodo nuevo = new Nodo(turno);
    if (estaVacia()) {
      frente = nuevo;
      fin = nuevo;

    } else {
      fin.siguiente = nuevo;
      fin = nuevo;
    }
  }

  // Atiende y elimina el primer turno
  public Turno atenderTurno() {
    if (estaVacia()) {
      return null;
    }
    Turno turno = frente.turno;
    frente = frente.siguiente;
    if (frente == null) {
      fin = null;
    }
    return turno;
  }

  // Busca un turno por código
  public Turno buscarTurno(String codigo) {
    Nodo actual = frente;
    while (actual != null) {
      if (actual.turno.getCodigo().equals(codigo)) {
        return actual.turno;
      }
      actual = actual.siguiente;
    }
    return null;
  }

  // Muestra todos los turnos
  public void mostrarTurnos() {
    if (estaVacia()) {
      System.out.println("No hay turnos registrados.");
      return;
    }
    Nodo actual = frente;
    while (actual != null) {
      System.out.println(actual.turno);
      actual = actual.siguiente;
    }
  }
}
