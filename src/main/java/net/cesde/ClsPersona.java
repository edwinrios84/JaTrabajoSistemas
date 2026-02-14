package net.cesde;
import java.lang.*;

public abstract class ClsPersona {
    private String sIdentificacion, sNombre, sApellido, sCelular, sEps, sProfesion;

    /*
    * Metodo abstracto, sin cuerpo
     */
    abstract public void profesion();

    public String getsIdentificacion() {
        return sIdentificacion;
    }

    public void setsIdentificacion(String sIdentificacion) {
        this.sIdentificacion = sIdentificacion;
    }

    public String getsNombre() {
        return sNombre;
    }

    public void setsNombre(String sNombre) {
        this.sNombre = sNombre;
    }

    public String getsApellido() {
        return sApellido;
    }

    public void setsApellido(String sApellido) {
        this.sApellido = sApellido;
    }

    public String getsCelular() {
        return sCelular;
    }

    public void setsCelular(String sCelular) {
        this.sCelular = sCelular;
    }

    public String getsEps() {
        return sEps;
    }

    public void setsEps(String sEps) {
        this.sEps = sEps;
    }

    public String getsProfesion() {
        return sProfesion;
    }

    public void setsProfesion(String sProfesion) {
        this.sProfesion = sProfesion;
    }
}
