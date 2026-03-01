package FractionProgram;

import java.util.Comparator;

public class FractionСomparator implements Comparator<Fraction> {
    public int compare(Fraction fraction_a, Fraction fraction_b) {
        if (fraction_a.get_numerator() * fraction_b.get_denominator() > fraction_b.get_numerator() * fraction_a.get_denominator()) { return 1; }
        if (fraction_a.get_numerator() * fraction_b.get_denominator() < fraction_b.get_numerator() * fraction_a.get_denominator()) { return -1; }
        return 0;
    }
}
