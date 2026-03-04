/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PROGRAMAS;

import java.util.Scanner;

/**
 *
 * @author OPER
 */
public class Calculo {
public static void main(String[] args){
    String empleado;
double venta1,venta2,venta3,tv;
Scanner lectura=new Scanner(System.in);
    System.out.println("Creacion de mi primer programa");
     System.out.print("Ingresar empleado:");
empleado=lectura.next();
    System.out.print("Ingresar venta1:");
venta1=lectura.nextDouble();
    System.out.print("Ingresar venta2:");
    venta3=lectura.nextDouble();
    System.out.print("Ingresar venta3:");
venta2=lectura.nextDouble();
    tv = venta1 + venta2 + venta3;
    double promtv = tv/3;
    System.out.println("El toral de ventas es:"+tv);
    System.out.println("El promedio de ventas es:"+promtv);
}      
}
