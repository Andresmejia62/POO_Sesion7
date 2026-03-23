package main;

import models.Persona;

import java.time.LocalDate;
import java.time.Period;

public class Main
{
    public static void main(String[] args) {
        Persona andres = new Persona("Andres","Mejia", LocalDate.of(2007, 1, 9), true);

        System.out.println(andres);

        int edad = Period.between(andres.getFechaNacimiento(), hoy).getYears();
        System.out.println(andres.getNombres() + " tiene " + edad + " años");
    }
}
