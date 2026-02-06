import java.util.Scanner;

class Complex {
    

    // TODO: parameterized constructor Complex(int real, int imag)
    
        int real;
        int imag;

        Complex(int real, int imag) {
            this.real = real;
            this.imag = imag;
        }
   

    // TODO: Method to add two complex numbers: add(Complex other) returning new Complex
    public Complex add(Complex other) {
        int realSum = this.real + other.real;
        int imagSum = this.imag + other.imag;
        return new Complex(realSum, imagSum);
    }
    // Or static method add(Complex c1, Complex c2)
}

public class ComplexAddition {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int real1 = scanner.nextInt();
        int imag1 = scanner.nextInt();
        int real2 = scanner.nextInt();
        int imag2 = scanner.nextInt();
    
        // TODO: Read real1, imag1
        // TODO: Read real2, imag2
        
        // TODO: Create two Complex objects
        Complex c1 = new Complex(real1, imag1);
        Complex c2 = new Complex(real2, imag2);
        
        // TODO: Add them
        Complex sum = c1.add(c2);
        
        // TODO: Print result in "real + imagi" format (e.g., "6 + 8i")
        System.out.println(sum.real + " + " + sum.imag + "i");
    
}
}
