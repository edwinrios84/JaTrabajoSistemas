package net.cesde;
import java.lang.*;

public class ClsDisenador extends ClsPersona implements IEmpleado,  IBonificacion {
    @Override
    public float fSalario(short sNumHoras) {
        return 0;
    }

    @Override
    public float fExtras(short sNumHoras){
        return 0;
    }
    @Override
    public float fLiquidacion(float fSalario){
        return 0;
    }

    @Override
    public void profesion() {
        System.out.println("\n El empleado de nombre "+this.getsNombre()+" es un "+this.getsProfesion());
    }

    public void contratar(){
        System.out.println(" El diseñador con identificacion "+this.getsIdentificacion()+" esta contratado y su EPS es "+this.getsEps()+" llamar al celular "+this.getsCelular());
    }



}
