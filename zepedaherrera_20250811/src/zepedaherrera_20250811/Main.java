/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package zepedaherrera_20250811;

/**
 *
 * @author UFG
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    //variables globales:
    public static int horasEnUnDia = 24;
    public static int segundosEnUnaHora = 3600;
    public static int segundosEnUnMinuto = 60;
    
    public static void main(String[] args) {
        // TODO code application logic here
        
        //variable local:
        int segundosTotales = 91111;
        //se asigna el valor de dias a la variable local
        int dias = calcularDias(segundosTotales);
        int segundosRestantesDespuesDeExtraerDias = obtenersSegundosRestantesDespuesDeExtraerDias(segundosTotales);
        
        int horas = calcularHoras(segundosRestantesDespuesDeExtraerDias);
        int segundosRestantesDespuesDeExtraeHoras = obtenerSegundosRestantesDespuesDeExtraerHoras(segundosRestantesDespuesDeExtraerDias);
        
        int minutos = calcularMinutos(segundosRestantesDespuesDeExtraeHoras);
        int segundosFinales = obtenerSegundosRestantesDespuesDeExtraerMinutos(segundosRestantesDespuesDeExtraeHoras);
        
        
        System.out.println("(usted a solicitado calcular los dias,horas, minutos, y segundos a partir de un numero mayo a 86400");
        System.out.println("Usted ha indicado el valor actual de segundos como "+segundosTotales);
        System.out.println("Dias: "+dias);
        System.out.println("Horas: "+horas);
        System.out.println("Minutos"+minutos);
        System.out.println("Segundos: "+segundosFinales);
        
    }
    
    /*Modulo para calcular la cantidad de dias*/
    public static int calcularDias(int segundosTotales){
        return segundosTotales/ (Main.horasEnUnDia*Main.segundosEnUnaHora);
    }
    //Modulo para calcular los segundos restantes despues de extraer los dias
    public static int obtenersSegundosRestantesDespuesDeExtraerDias(int segundosTotales){
        return segundosTotales % (Main.horasEnUnDia*Main.segundosEnUnaHora);
        
    }
    //Modulo para calcular las horas
    public static int calcularHoras(int segundosRestantes){
        return segundosRestantes/Main.segundosEnUnaHora;
    }
    //Modulo para calcular los segundos restantes despues de extraer las horas
    public static int obtenerSegundosRestantesDespuesDeExtraerHoras(int segundosRestantes){
        return segundosRestantes % Main.segundosEnUnaHora;
    }
    //Modulo para calcular la cantidad de minutos a partir de los segundos restantes
    public static int calcularMinutos(int segundosRestantes){
        return segundosRestantes/Main.segundosEnUnMinuto;
    }
    //Modulo para calcular los segundos restantes de toda la operacion
    public static int obtenerSegundosRestantesDespuesDeExtraerMinutos(int segundosRestantes){
        return segundosRestantes % Main.segundosEnUnMinuto;
    }
    
    
}
