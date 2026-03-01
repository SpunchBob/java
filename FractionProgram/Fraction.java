package FractionProgram;

import java.lang.Math;

public class Fraction 
{
    private int Numerator;
    private int Denominator;

    public Fraction(int numerator, int denominator) 
    {
        this.Denominator = denominator;
        this.Numerator = numerator; 
    }

    public void set_numerator(int numerator) { this.Numerator = numerator; }
    public void set_denominator(int denominator) { this.Denominator = denominator; }

    public int get_numerator() { return this.Numerator; }
    public int get_denominator() { return this.Denominator; }

    private int GetGreatesCommmonDivisor(int numerator, int denominator) {
            if (numerator != 0 && denominator != 0)
            {
                if (numerator > denominator)
                    numerator = numerator % denominator;
                else
                    denominator = denominator % numerator;

                return GetGreatesCommmonDivisor(Math.abs(numerator), Math.abs(denominator));
            }
            else
                return numerator + denominator;
    }

    private void Reduction() 
    {
            int greatesCommmonDivisor = GetGreatesCommmonDivisor(Numerator, Denominator);
            Numerator /= greatesCommmonDivisor;
            Denominator /= greatesCommmonDivisor;
    }

    static public Fraction sum (Fraction fraction_a, Fraction fraction_b) 
    {
        int numerator;
        int denominator;

        if (fraction_a.Denominator == fraction_b.Denominator)
        {
            numerator = fraction_a.Numerator + fraction_b.Numerator;
            denominator = fraction_a.Denominator;
        }
        else 
        {
            numerator = fraction_a.Numerator * fraction_b.Denominator + fraction_b.Numerator * fraction_a.Denominator;
            denominator = fraction_a.Denominator * fraction_b.Denominator;
        }

        Fraction fraction = new Fraction(numerator, denominator);
        fraction.Reduction();
            
        return fraction;
    }

    static public Fraction sub (Fraction fraction_a, Fraction fraction_b) 
    {
        int numerator;
        int denominator;

        if (fraction_a.Denominator == fraction_b.Denominator)
        {
            numerator = fraction_a.Numerator - fraction_b.Numerator;
            denominator = fraction_a.Denominator;
        }
        else
        {
            numerator = fraction_a.Numerator * fraction_b.Denominator - fraction_b.Numerator * fraction_a.Denominator;
            denominator = fraction_a.Denominator * fraction_b.Denominator;
        }

        Fraction fraction = new Fraction(numerator, denominator);
        fraction.Reduction();

        return fraction;
    }
    
    static public Fraction mul (Fraction fraction_a, Fraction fraction_b) 
    {
        int numerator, denominator;

        numerator = fraction_a.Numerator * fraction_b.Numerator;
        denominator = fraction_a.Denominator * fraction_b.Denominator;

        Fraction fraction = new Fraction(numerator, denominator);
        fraction.Reduction();

        return fraction;
    }
        
    static public Fraction div (Fraction fraction_a, Fraction fraction_b)
    {
        int numerator, denominator;

        numerator = fraction_a.Numerator * fraction_b.Denominator;
        denominator = fraction_a.Denominator * fraction_b.Numerator;

        Fraction fraction = new Fraction(numerator, denominator);
        fraction.Reduction();

        return fraction;
    }

}
