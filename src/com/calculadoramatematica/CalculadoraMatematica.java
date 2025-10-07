/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.calculadoramatematica;
import java.util.Scanner;



public class CalculadoraMatematica { //Creacion de mi clase
    
  private double a; 
  private double b; 
 
public CalculadoraMatematica(){ //Constructor por defecto
  
    this.a=0.0;
    this.b=0.0;               
} 
  
public void calculadoraMatematica(double a,double b){  //Constructor
  
    this.a=a;
    this.b=b;               
}

public void setA(double num1){ //Asigno valor a variable de clase a

    this.a = num1;

}

public double getA(){ //Obtengo ese valor
    return this.a;
}

public void setB(double num2){ //Asigno valor a variable de clase b

    this.b = num2;

}

public double getB(){ //Obtengo ese valor
    return this.b;
}


public  double sumar(){ //funcion para sumar
   
return a+b; //Suma a+b
}

public double restar(){ //funcion para restar

return a-b; //Resta a-b
}

public double multiplicacion (){ //funcion para multiplicar

return a*b; //Multiplica a*b
}

public double division(){ // funcion division

   
    
return a/b;} //Divide a/b 




public static void main(String[] args) {
    int opcion;
    Scanner input = new Scanner(System.in);  //Instaciar el Scanner. 
    CalculadoraMatematica calculadora = new CalculadoraMatematica(); //Instanciar mi calculadora

    do{  //Do para control de menu.

        System.out.println("1. Pedir numeros");
        System.out.println("2. Sumar ");
        System.out.println("3.Restar");
        System.out.println("4.Multiplicar");
        System.out.println("5.Dividir");
        System.out.println("0. Salir");

        opcion = input.nextInt(); //Input para introducir la opcion.

        switch(opcion){
            case 1:
                pedirNumeros(input, calculadora);  //LLamar a la funcion para introducir numeros.
                break;
            case 2:


                  System.out.println("Resultado:"+(calculadora.sumar())); //LLamar a la funcion para sumar.

            break;

            case 3:

             System.out.println("Resultado:"+(calculadora.restar())); //LLamar a la funcion para restar.
            break;

            case 4:
                System.out.println("Resultado:"+(calculadora.multiplicacion())); //LLamar a la funcion para multiplicar.
            break;  

            case 5:

            if(calculadora.getB()==0){System.out.println("Error, no se puede dividir entre 0"); //En caso de una division entre 0 que no es valido.
            break;
            }
             System.out.println(calculadora.division()); //LLamar a la funcion dividir.
            break;  

            case 0:

              return;


        }

    }while(opcion!=0); //Para salir del programa.


}

public static void pedirNumeros(Scanner a1, CalculadoraMatematica calculadora){ //Para la introduccion de numeros.

System.out.println("Ingresa el primer valor: ");
double a = a1.nextDouble();                          //Leer variable a
System.out.println("Ingresa el segundo valor: ");
double b = a1.nextDouble();   //Leer vaiable b.
    

calculadora.calculadoraMatematica(a, b); //llamar al metodo para usar las variables.


}

}



