package net.cesde;

public class ClsProgramador extends ClsPersona implements IEmpleado {
    private static final float fValorHoraNormal = 20000.0f;
    private static final float fValorHoraExtra = 25000.0f; // Asumiendo que es tarifa plena, no solo el recargo
    private static final float fTopeLiquidacion = 1750000.0f;
    @Override
    public float fSalario(short sNumHoras){
//        float fSalarioBasico;
//        if (sNumHoras<=160){
//            fSalarioBasico=sNumHoras*20000;
//        }else{
//            fSalarioBasico=sNumHoras*25000;
//        }
//        return fSalarioBasico;
        return sNumHoras<=160?sNumHoras*fValorHoraNormal:sNumHoras*fValorHoraExtra;
    }

    @Override
    public float fSalario(float fSalario){
        return 0;
    }
    @Override
    public float fLiquidacion(float fSalario){
        float fValidacion=0;
        return fValidacion<=1750000?fSalario*2.8f:fSalario*3.2f;
    }
}
