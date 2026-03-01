package FractionProgram;

import java.util.Vector;
import java.lang.System;

public class FractionProgram 
{

    public static void main(String[] args) 
    {     
        Vector<Fraction> fractions = new Vector<Fraction>();
        fractions.add(new Fraction(1, 2));
        fractions.add(new Fraction(1, -2));
        fractions.add(new Fraction(2, 8));
        fractions.add(new Fraction(3, 1));
        fractions.add(new Fraction(1, 5));
        fractions.add(new Fraction(2, 4));
        fractions.add(new Fraction(1, 3));
        
        System.out.println("До сортировки: ");

        for (Fraction fraction : fractions) 
        {
            System.out.printf("%d|%d\n", fraction.get_numerator(), fraction.get_denominator());
        }
        
        fractions.sort(new FractionСomparator());

        System.out.println("после сортировки: ");

        for (Fraction fraction : fractions) 
        {
            System.out.printf("%d|%d\n", fraction.get_numerator(), fraction.get_denominator());
        }

    }

}
