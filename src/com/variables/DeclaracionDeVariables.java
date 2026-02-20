package com.variables;

import java.util.Scanner;

public class DeclaracionDeVariables {

	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);
		
		//1. Declaracion y Uso de Variables

		System.out.println("DECLARACIÓN Y USO DE VARIABLES");
		
		System.out.print("\nIngrese un número entero: ");
		int numeroEntero = entrada.nextInt();
		
		System.out.print("Ingrese un número decimal: ");
		double numeroDecimal = entrada.nextDouble();
		
		entrada.nextLine(); //Limpiar buffer
		
		System.out.print("Ingrese su nombre: ");
		String nombreUsuario = entrada.nextLine();
		
		System.out.print("Ingrese true o false: ");
		boolean valorBooleano = entrada.nextBoolean();
		
		System.out.println("\nValores ingresados:");
		
		System.out.println("Entero: " +numeroEntero);
		System.out.println("Double: " +numeroDecimal);
		System.out.println("Nombre: " +nombreUsuario);
		System.out.println("Boolean: " +valorBooleano);
		
		//2. Operaciones Matemáticas
		
		System.out.println("\nOPERACIONES MATEMÁTICAS");
		
		System.out.print("\nIngrese el primer número entero: ");
		int num1 = entrada.nextInt();
		System.out.print("Ingrese el segundo número entero: ");
		int num2 = entrada.nextInt();
		
		System.out.print("\nOPERACIONES CON INT");
		System.out.println("\nSuma: " +(num1+num2));
		System.out.println("Resta: "+(num1-num2));
		System.out.println("Multiplicación: "+(num1*num2));
		System.out.println("División: "+(num1/num2)); //La división entre enteros elimina la parte decimal
		
		System.out.println("\nOPERACIONES CON DOUBLE");
		double d1 = num1;
		double d2 = num2;
		
		System.out.println("Suma: " +(d1+d2));
		System.out.println("Resta: " +(d1-d2));
		System.out.println("Multiplicación: " +(d1*d2));
		System.out.println("División: " +(d1/d2));
		
		System.out.println("\nOPERACIONES CON FLOAT");
		float f1 = num1;
		float f2 = num2;
		
		System.out.println("Suma: " +(f1+f2));
		System.out.println("Resta: " +(f1-f2));
		System.out.println("Multiplicación: " +(f1*f2));
		System.out.println("División: " +(f1/f2));
		
		System.out.println("\nOPERACIONES CON SHORT");
		short s1 = (short) num1;
		short s2 = (short) num2;
		
		System.out.println("Suma: " +(s1+s2));
		System.out.println("Resta: " +(s1-s2));
		System.out.println("Multiplicación: " +(s1*s2));
		System.out.println("División: " +(s1/s2));
		
		System.out.println("\nOPERACIONES CON BYTE");
		byte b1 = (byte) num1;
		byte b2 = (byte) num2;
		
		System.out.println("Suma: " +(b1+b2));
		System.out.println("Resta: " +(b1-b2));
		System.out.println("Multiplicación: " +(b1*b2));
		System.out.println("División: " +(b1/b2));
		
		//3. Operaciones Lógicas
		
		System.out.println("\nOPERACIONES LÓGICAS");
		System.out.print("\nIngrese el primer número: ");
		int log1 = entrada.nextInt();
		System.out.print("Ingrese el segundo número: ");
		int log2 = entrada.nextInt();
		
		System.out.println("\n¿El primer número es mayor que el segundo número? " +(log1 > log2));
		System.out.println("¿El primer número es menor que el segundo número? " +(log1 < log2));
		System.out.println("¿El primer número es igual que el segundo número? " +(log1 == log2));
		
		System.out.println("\n¿Ambos números son mayores que 0?: " +(log1 > 0 && log2 > 0));
		System.out.println("¿Uno de los dos números es mayor que 0?: " +(log1 > 0 || log2 > 0));
		
		//4.Clasificación de Edad
		
		System.out.println("\nCLASIFICACIÓN DE EDAD");
		System.out.print("Ingrese su edad: ");
		int edad = entrada.nextInt();
		
		System.out.println();
		if (edad < 12) {
			System.out.println("Niño");
		} else if (edad <=17) {
			System.out.println("Adolescente");
		} else if (edad <=59) {
			System.out.println("Adulto");
		} else {
			System.out.println("Adulto mayor");
		}
		
		//5. Día de la Semana
		
		System.out.println("\nDÍA DE LA SEMANA");
		System.out.print("Ingrese un número del 1 al 7: ");
		int dia = entrada.nextInt();
		
		System.out.println();
		switch (dia) {
		case 1:
			System.out.println("Lunes");
			break;
		case 2:
			System.out.println("Martes");
			break;
		case 3:
			System.out.println("Miércoles");
			break;
		case 4:
			System.out.println("Jueves");
			break;
		case 5:
			System.out.println("Viernes");
			break;
		case 6:
			System.out.println("Sábado");
			break;
		case 7:
			System.out.println("Domingo");
			break;
			default: System.out.println("Número inválido");
		}
		
		//6. Verificación de Acceso
		
				System.out.println("\nVERIFICACIÓN DE ACCESO");
				entrada.nextLine(); //Limpiar buffer
				
				System.out.print("Ingrese Usuario: ");
				String usuario = entrada.nextLine();
				System.out.print("Ingrese Contraseña: ");
				String contraseña = entrada.nextLine();
				
				String usuarioCorrecto = "emy";
				String contraseñaCorrecta = "2026";
				
				if
				(usuario.equals(usuarioCorrecto) && contraseña.equals(contraseñaCorrecta)){
					//Se usa métodos equals() para comparar correctamente cadenas de texto
					System.out.println("Acceso concedido");
				} else if
				(usuario.equals(usuarioCorrecto)) {
					System.out.println("Contraseña incorrecta");
				} else {
					System.out.println("Usuario no registrado");
				}
				entrada.close();
	}

}
