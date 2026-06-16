package castro.utilizacion;

import castro.framework.Accion;

public class AccionUno implements Accion {
    @Override
    public void ejecutar() {
        System.out.println("Ejecutando AccionUno desde el JAR externo!");
    }
    @Override
    public String nombreItemMenu() {
        return "Accion Cliente 1";
    }
    @Override
    public String descripcionItemMenu() {
        return "Traendo datos desde el nuevo proyecto...";
    }
}