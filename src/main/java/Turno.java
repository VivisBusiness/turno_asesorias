public class Turno {
  private String codigo;
  private String asesor;

  public Turno(String codigo) {
    this.codigo = codigo;
    this.asesor = "Sin asignar";
  }

  public String getCodigo() {
    return codigo;
  }

  public String getAsesor() {
    return asesor;
  }

  public void setAsesor(String asesor) {
    this.asesor = asesor;
  }

  // Muestra la información del turno
  @Override
  public String toString() {
    return "Código: " + codigo + " | Asesor: " + asesor;
  }
}
