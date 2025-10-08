import java.util.Scanner;

public class NumeroArmstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Pedir el número al usuario
        System.out.print("Ingrese un número: ");
        int numero = sc.nextInt();
        
        int temp = numero;
        int suma = 0;

        // Calcular la cantidad de dígitos
        int digitos = String.valueOf(numero).length();

        // Lógica con WHILE: descomponer el número y elevar cada dígito
        while (temp > 0) {
            int digito = temp % 10; // obtener el último dígito
            suma += Math.pow(digito, digitos); // elevarlo y sumar
            temp /= 10; // quitar el último dígito
        }

        // Verificación con IF–ELSE
        if (suma == numero) {
            System.out.println(numero + " es un número de Armstrong.");
        } else {
            System.out.println(numero + " no es un número de Armstrong.");
        }

        sc.close();
    }
}
