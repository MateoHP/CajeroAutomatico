package Main;

import java.util.Scanner;

import Implementacion.LogicaMetodos;
import Model.Clientes;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner lectura = null;
		long numCuenta;
		String nombre;
		String correo;
		Double saldo;
		boolean estatus;
		int menuPrinc;
		final double SALDO_INICIAL = 0.0;
		Clientes cliente;
		
		LogicaMetodos imp = new LogicaMetodos();
		
		do {
			System.out.println("*******BIENVENIDO AL CAJERO BANORTE PRUEBA 1*******");
			System.out.println("1 -- DAR DE ALTA A NUEVO CLIENTE");
			System.out.println("2 -- CONSULTAR SALDO");
			System.out.println("3 -- DEPOSITAR EFECTIVO EN CUENTA");
			System.out.println("4 -- RETIRAR EN EFECTIVO");
			System.out.println("5 -- SALIR");
			System.out.println("");
			System.out.println("");
			
			lectura = new Scanner(System.in);
			menuPrinc = lectura.nextInt();
			
			switch (menuPrinc) {
			case 1:
				try {
					System.out.println("****** INFORMACIÓN DE NUEVO CLIENTE ******");
					System.out.println("Ingrese el número de cuenta: ");
					lectura = new Scanner(System.in);
					numCuenta = lectura.nextLong();
					
					System.out.println("Ingrese el nombre del cliente: ");
					lectura = new Scanner(System.in);
					nombre = lectura.nextLine();
							
					System.out.println("Ingresa el correo del cliente: ");
					lectura = new Scanner(System.in);
					correo = lectura.nextLine();
					
					System.out.println("Ingresa el estatus del cliente");
					lectura = new Scanner(System.in);
					System.out.println("1 -- 				Activo\n*Cualquier otra tecla* -- 	Inactivo");
					int opcionEstatus = lectura.nextInt();
					if (opcionEstatus == 1) 
						estatus = true;
					else
						estatus = false;
					
					//Crear objeto
					cliente = new Clientes(numCuenta, nombre, correo, SALDO_INICIAL, estatus);
					
					//Agregar a la lista
					imp.nuevoCliente(cliente);
					
				} catch (Exception e) {
					// TODO: handle exception
					System.out.println("Error al guardar " + e.getCause());
				}
				break;
			case 2:
				try {
					System.out.println("****** CONSULTAR SALDO ******");
					System.out.println("Ingrese el número de cuenta: ");
					lectura = new Scanner(System.in);
					numCuenta = lectura.nextLong();
					
					cliente = imp.buscarNumCuenta(numCuenta);
					if ( cliente != null ) {
						System.out.println("Su saldo es de: " + cliente.getSaldo() );
					}
				} catch (Exception e) {
					// TODO: handle exception
					System.out.println("Numero de cuenta erroneo");
				}
				break;
			case 3:
				try {
					System.out.println("****** DEPOSITAR EFECTIVO EN CUENTA ******");
					System.out.println("Ingrese el número de cuenta: ");
					lectura = new Scanner(System.in);
					numCuenta = lectura.nextLong();
					
					//Buscar
					cliente = imp.buscarNumCuenta(numCuenta);
					
					if ( cliente != null ) {
						//Proceso de edición
						System.out.println("Ingrese la cantidad a depositar: ");
						lectura = new Scanner(System.in);
						double deposito = lectura.nextDouble();
						if (deposito > 0) {
							//Actualizar objeto
							saldo = cliente.getSaldo() + deposito;
							cliente.setSaldo(saldo);
							
							//Actualizar en la lista
							imp.actualizarSaldo(cliente);
							System.out.println("Depósito Existoso!");
							System.out.println("Su saldo es de: " + saldo + "$");
						}else
							System.out.println("La cantidad a depositar debe ser mayor a 0.0$");
					}
				} catch (Exception e) {
					// TODO: handle exception
					System.out.println("Error al depositar saldo " + e.getCause());
				}
				break;
			case 4:
				try {
					System.out.println("****** RETIRAR EFECTIVO DE CUENTA ******");
					System.out.println("Ingrese el número de cuenta: ");
					lectura = new Scanner(System.in);
					numCuenta = lectura.nextLong();
					
					//Buscar
					cliente = imp.buscarNumCuenta(numCuenta);
					
					if ( cliente != null ) {
						//Proceso de edición
						System.out.println("Ingrese la cantidad a retirar: ");
						lectura = new Scanner(System.in);
						double retiro = lectura.nextDouble();
						if (retiro > 0) {
							if (cliente.getSaldo() > retiro) {
								//Actualizar objeto
								saldo = cliente.getSaldo() - retiro;
								cliente.setSaldo(saldo);
							
								//Actualizar en la lista
								imp.actualizarSaldo(cliente);
								System.out.println("Retiro Existoso!");
								System.out.println("Su saldo es de: " + saldo + "$");
							}else {
								System.out.println("Saldo insuficiente :(");	
							}
						}else
							System.out.println("La cantidad a retirar debe ser mayor a 0.0$");
					}
				} catch (Exception e) {
					// TODO: handle exception
					System.out.println("Error al retirar efectivo " + e.getCause());
				}
				break;
			case 5:
				System.out.println("¡Hasta luego!");
				break;
			}
			
		} while (menuPrinc < 5);
	}

}
