package calc;

import java.util.Scanner;

public class Main {
    static Scanner sc  = new Scanner(System.in);
    static Calculator c = new Calculator();

    public static void main(String[] args) {
        System.out.println("==============================");
        System.out.println("     SCIENTIFIC CALCULATOR    ");
        System.out.println("==============================");

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1.  Basic ( + - * / % )");
            System.out.println("2.  Power & Root");
            System.out.println("3.  Log & Ln");
            System.out.println("4.  Trigonometry");
            System.out.println("5.  Inverse Trig");
            System.out.println("6.  Hyperbolic");
            System.out.println("7.  Factorial");
            System.out.println("8.  Rounding ( floor / ceil / round / abs )");
            System.out.println("9.  Constants ( PI / E )");
            System.out.println("10. Degree <-> Radian");
            System.out.println("11. Exit");
            System.out.print("Choose: ");
            String ch = sc.nextLine();

            if (ch.equals("1"))       basicMenu();
            else if (ch.equals("2"))  powerMenu();
            else if (ch.equals("3"))  logMenu();
            else if (ch.equals("4"))  trigMenu();
            else if (ch.equals("5"))  inverseTrigMenu();
            else if (ch.equals("6"))  hyperbolicMenu();
            else if (ch.equals("7"))  factorialMenu();
            else if (ch.equals("8"))  roundMenu();
            else if (ch.equals("9"))  constantsMenu();
            else if (ch.equals("10")) conversionMenu();
            else if (ch.equals("11")) { System.out.println("Bye!"); break; }
            else System.out.println("Invalid choice.");
        }
    }

    static double input(String msg) {
        System.out.print(msg);
        return Double.parseDouble(sc.nextLine());
    }

    static void show(String op, double result) {
        System.out.println("Result (" + op + ") = " + result);
    }

    static void basicMenu() {
        System.out.println("\n1.Add  2.Sub  3.Mul  4.Div  5.Mod");
        System.out.print("Choose: ");
        String ch = sc.nextLine();
        double a = input("Enter A: ");
        double b = input("Enter B: ");

        if      (ch.equals("1")) show("A + B", c.add(a, b));
        else if (ch.equals("2")) show("A - B", c.sub(a, b));
        else if (ch.equals("3")) show("A * B", c.mul(a, b));
        else if (ch.equals("4")) show("A / B", c.div(a, b));
        else if (ch.equals("5")) show("A % B", c.mod(a, b));
        else System.out.println("Invalid.");
    }

    static void powerMenu() {
        System.out.println("\n1.Power  2.Sqrt  3.Cbrt");
        System.out.print("Choose: ");
        String ch = sc.nextLine();

        if (ch.equals("1")) {
            double a = input("Base   : ");
            double b = input("Exp    : ");
            show("A ^ B", c.power(a, b));
        } else if (ch.equals("2")) {
            double a = input("Number : ");
            show("sqrt", c.sqrt(a));
        } else if (ch.equals("3")) {
            double a = input("Number : ");
            show("cbrt", c.cbrt(a));
        } else System.out.println("Invalid.");
    }

    static void logMenu() {
        System.out.println("\n1.Log10  2.Ln");
        System.out.print("Choose: ");
        String ch = sc.nextLine();
        double a = input("Number : ");

        if      (ch.equals("1")) show("log10", c.log(a));
        else if (ch.equals("2")) show("ln",    c.ln(a));
        else System.out.println("Invalid.");
    }

    static void trigMenu() {
        System.out.println("\n1.Sin  2.Cos  3.Tan  (degrees)");
        System.out.print("Choose: ");
        String ch = sc.nextLine();
        double a = input("Angle (degrees): ");

        if      (ch.equals("1")) show("sin", c.sin(a));
        else if (ch.equals("2")) show("cos", c.cos(a));
        else if (ch.equals("3")) show("tan", c.tan(a));
        else System.out.println("Invalid.");
    }

    static void inverseTrigMenu() {
        System.out.println("\n1.asin  2.acos  3.atan  (returns degrees)");
        System.out.print("Choose: ");
        String ch = sc.nextLine();
        double a = input("Value : ");

        if      (ch.equals("1")) show("asin (deg)", c.asin(a));
        else if (ch.equals("2")) show("acos (deg)", c.acos(a));
        else if (ch.equals("3")) show("atan (deg)", c.atan(a));
        else System.out.println("Invalid.");
    }

    static void hyperbolicMenu() {
        System.out.println("\n1.sinh  2.cosh  3.tanh");
        System.out.print("Choose: ");
        String ch = sc.nextLine();
        double a = input("Value : ");

        if      (ch.equals("1")) show("sinh", c.sinh(a));
        else if (ch.equals("2")) show("cosh", c.cosh(a));
        else if (ch.equals("3")) show("tanh", c.tanh(a));
        else System.out.println("Invalid.");
    }

    static void factorialMenu() {
        System.out.print("Enter integer (0-20): ");
        int n = Integer.parseInt(sc.nextLine());
        show("factorial", c.factorial(n));
    }

    static void roundMenu() {
        System.out.println("\n1.Floor  2.Ceil  3.Round  4.Abs");
        System.out.print("Choose: ");
        String ch = sc.nextLine();
        double a = input("Number : ");

        if      (ch.equals("1")) show("floor", c.floor(a));
        else if (ch.equals("2")) show("ceil",  c.ceil(a));
        else if (ch.equals("3")) show("round", c.round(a));
        else if (ch.equals("4")) show("abs",   c.abs(a));
        else System.out.println("Invalid.");
    }

    static void constantsMenu() {
        System.out.println("\n1.PI  2.E");
        System.out.print("Choose: ");
        String ch = sc.nextLine();

        if      (ch.equals("1")) show("PI", c.pi());
        else if (ch.equals("2")) show("E",  c.e());
        else System.out.println("Invalid.");
    }

    static void conversionMenu() {
        System.out.println("\n1.Degree to Radian  2.Radian to Degree");
        System.out.print("Choose: ");
        String ch = sc.nextLine();

        if (ch.equals("1")) {
            double a = input("Degrees: ");
            show("radians", c.degToRad(a));
        } else if (ch.equals("2")) {
            double a = input("Radians: ");
            show("degrees", c.radToDeg(a));
        } else System.out.println("Invalid.");
    }
}