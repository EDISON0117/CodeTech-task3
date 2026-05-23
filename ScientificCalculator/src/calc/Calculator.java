package calc;

public class Calculator {

    double add(double a, double b) { return a + b; }
    double sub(double a, double b) { return a - b; }
    double mul(double a, double b) { return a * b; }

    double div(double a, double b) {
        if (b == 0) { System.out.println("Cannot divide by zero."); return 0; }
        return a / b;
    }

    double mod(double a, double b) {
        if (b == 0) { System.out.println("Cannot mod by zero."); return 0; }
        return a % b;
    }

    double power(double a, double b)  { return Math.pow(a, b); }
    double sqrt(double a)             {
        if (a < 0) { System.out.println("Cannot sqrt negative number."); return 0; }
        return Math.sqrt(a);
    }
    double cbrt(double a)             { return Math.cbrt(a); }
    double log(double a)              {
        if (a <= 0) { System.out.println("Log input must be positive."); return 0; }
        return Math.log10(a);
    }
    double ln(double a)               {
        if (a <= 0) { System.out.println("Ln input must be positive."); return 0; }
        return Math.log(a);
    }
    double abs(double a)              { return Math.abs(a); }
    double floor(double a)            { return Math.floor(a); }
    double ceil(double a)             { return Math.ceil(a); }
    double round(double a)            { return Math.round(a); }
    double factorial(int n) {
        if (n < 0)  { System.out.println("Factorial not defined for negative."); return 0; }
        if (n > 20) { System.out.println("Input too large (max 20)."); return 0; }
        double result = 1;
        for (int i = 2; i <= n; i++) result *= i;
        return result;
    }

    double sin(double deg)  { return Math.sin(Math.toRadians(deg)); }
    double cos(double deg)  { return Math.cos(Math.toRadians(deg)); }
    double tan(double deg)  {
        if (deg % 180 == 90) { System.out.println("Tan undefined at " + deg); return 0; }
        return Math.tan(Math.toRadians(deg));
    }
    double asin(double a)   {
        if (a < -1 || a > 1) { System.out.println("asin input must be between -1 and 1."); return 0; }
        return Math.toDegrees(Math.asin(a));
    }
    double acos(double a)   {
        if (a < -1 || a > 1) { System.out.println("acos input must be between -1 and 1."); return 0; }
        return Math.toDegrees(Math.acos(a));
    }
    double atan(double a)   { return Math.toDegrees(Math.atan(a)); }
    double sinh(double a)   { return Math.sinh(a); }
    double cosh(double a)   { return Math.cosh(a); }
    double tanh(double a)   { return Math.tanh(a); }

    double degToRad(double deg) { return Math.toRadians(deg); }
    double radToDeg(double rad) { return Math.toDegrees(rad); }

    double pi()  { return Math.PI; }
    double e()   { return Math.E; }
}