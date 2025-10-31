package tema2_prueba;

import java.util.Scanner;

public class PiramideSumas {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String resp = null;

		do {
			int num = leerEntero(sc, "Introduzca un número: "); //ARM20251031 - Falta punto y coma (;) al final
																//de la instrucción.

			while (num < 0 && num > 20) {
				num = leerEntero(sc, "**Valor fuera de rango** Introduzca un número entre 0 y 20: ");
			}

			System.out.println("\nSu pirámide de sumas es la siguiente:\n" + piramide(num));

			System.out.print("¿Quiere hacer otra pirámide? (s/n) ");
			String resp1 = sc.next().trim().toUpperCase(); //ARM20251031 - Hay que cambiar el nombre de la variable
															//porque esta duplicada.

		} while (resp.equals("S")); //ARM20251031 - Le faltaba cerra el parentesis.

		borrarConsola();
		System.out.println("¡¡¡PROGRAMA FINALIZADO!!!");

		sc.close();
	}

	private static int leerEntero(Scanner sc, String mensaje) {
		System.out.print(mensaje);
		while (!sc.hasNextInt()) {
			System.out.print("**Valor no válido** Introduzca un número entero: ");
			sc.next();
		}
		return sc.nextInt();
	}

	public static void borrarConsola() {
		for (int i = 0; i < 50; i++) { //ARM20251031 - Hay que cambiar el , por el ;.
			System.out.println();
		}
	}

	public static String piramide(int num) {
		String res = "";
		int n = num;

		while (n < 0) {
			int cont = 1;
			int total = 0;
			res += n + " => 0 ";

			while (cont <= n)
				res += "+ " + cont + " ";
			total += cont;
			cont += 1;

			if (n != 0) {
				res += "= " + total;
			}

			res += "\n";
			n -= 1;
		}

		return res; //ARM20251031 - No se llama resultado, se llama res.
	}

}
