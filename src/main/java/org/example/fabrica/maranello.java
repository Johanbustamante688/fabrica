package org.example.fabrica;

import java.util.HashMap;
import java.util.Scanner;

public class maranello {

    static void main() {

        Scanner leer = new Scanner(System.in);
        System.out.println("***** Maranello INC, 🚘 *****");
        System.out.println("\n Fabricamos tu carro a la medida...");

        //PEDIR DATOS DEL CHASIS
        System.out.println("\n Creando un chasis...");

        System.out.print("Digite el material del chasis: ");
        String materialChasis=leer.nextLine();
        System.out.print("Digite la resistencia del chasis: ");
        String resistenciaChasis= leer.nextLine();
        System.out.print("Digita el id del chasis: ");
        Integer idChasis=leer.nextInt();

        HashMap<String,Object>chasis=new HashMap<>();
        chasis.put("id", idChasis);
        chasis.put("material", materialChasis);
        chasis.put("resistencia", resistenciaChasis);

        //Pedir los datos del motor
        System.out.println("\n Creando un motor...");

        System.out.print("Digita la potencia del motor: ");
        Double potenciaMotor= leer.nextDouble();
        System.out.print("Digita el id del motor: ");
        Integer idMotor=leer.nextInt();
        HashMap<String,Object>motor=new HashMap<>();
        motor.put("id", idMotor);
        motor.put("potencia", potenciaMotor);

        //pedir los datos de la llanta
        System.out.println("\n Creando llantas...");

        leer.nextLine();
        System.out.print("Digita el material de la llanta; ");
        String materialLlanta= leer.nextLine();
        System.out.print("Digita la resistencia de la llanta: ");
        String resistenciaLlanta= leer.nextLine();
        System.out.print("Digita el id de la llanta: ");
        Integer idLlanta= leer.nextInt();
        HashMap<String,Object> llanta =new HashMap<>();
        llanta.put("id", idLlanta);
        llanta.put("material", materialLlanta);
        llanta.put("resistencia", resistenciaLlanta);

        //Llamo las funciones
        Double costoChasis=construir_chasis(chasis);
        Double costoMotor=construir_motor(motor);
        Double costoLlanta=construir_llanta(llanta);

        Double totalUnitario=evaluar_costo_unitario(costoChasis,costoMotor,costoLlanta);
        Double totalProduccion=calcular_costo_produccion(totalUnitario);

        System.out.println("El lote costaria: " + totalProduccion);

    }

    public static Double construir_chasis(HashMap<String,Object>chasis){
        //si el material es fibra el costo es de 2.5 millones USD
        //si el material es adamantium el costo es de 10 millones USD

        Double costoMaterial=0.0;
        if (chasis.get("material").equals("fibra")){
            costoMaterial=2.5;
        }else if (chasis.get("material").equals("adamantium")) {
            costoMaterial=10.0;
        }else{
            System.out.println("El material es ilegal");
        }

        //si la resistencia es alta el costo es de 500 mil USD
        //si la resistencia es media el costo es de 250 mil USD

        Double costoResistencia=0.0;
        if (chasis.get("resistencia").equals("alta")){
            costoResistencia=0.5;
        }else if (chasis.get("resistencia").equals("media")) {
            costoResistencia=0.25;
        }else{
            System.out.println("La resistencia es invalida");
        }
        return (costoMaterial+costoResistencia);
    }

    public static Double construir_motor(HashMap<String,Object>motor){

        //si la potencia --> 2500 --> 1 millon
        //si la potencia ---> 500 mil USD
        Double costoMotor=0.0;

        if ((Double)motor.get("potencia")>2500){
            costoMotor=1.0;

        }else{
            costoMotor=0.5;
        }

        return (costoMotor);
    }

    public static Double construir_llanta(HashMap<String,Object>llanta){

        //si el material es hule la llanta cuesta 200 mil
        //si el material es nanobots 1 millon
        Double costoMaterial=0.0;
        if (llanta.get("material").equals("hule")){
            costoMaterial=0.2;
        } else if (llanta.get("material").equals("nanobots")) {
            costoMaterial=1.0;
        }else
            System.out.println("Material ilegal");


        //la resistencia si es duro 2 millones
        //la resistencia si es medio 1 millon
        //la resistencia si es blanda 500 mil
        Double costoResistencia=0.0;
        if (llanta.get("resistencia").equals("blando")){
            costoResistencia=0.5;
        } else if (llanta.get("resistencia").equals("medio")) {
            costoResistencia=1.0;
        }else if (llanta.get("resistencia").equals("duro")){
            costoResistencia=2.0;
        }else{
            System.out.println("Resistencia Ilegal");
        }
        return (costoResistencia+costoMaterial);
    }

    public static Double evaluar_costo_unitario(Double costoChasis,Double costoMotor,Double costoLlanta){
        return costoChasis+costoMotor+costoLlanta;
    }
    public static Double calcular_costo_produccion(Double costoUnidad){
        return costoUnidad*100;
    }
}
