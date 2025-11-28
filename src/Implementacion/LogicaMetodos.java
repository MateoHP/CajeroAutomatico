package Implementacion;

import java.util.ArrayList;
import java.util.List;

import Interface.Metodos;
import Model.Clientes;

public class LogicaMetodos implements Metodos {
	
	List<Clientes> lista = new ArrayList<Clientes>();

	Clientes cliente;
	
	@Override
	public void nuevoCliente(Clientes cliente) {
		// TODO Auto-generated method stub
		boolean bandera = false;
		for(Clientes c: lista) {
			if (c.getNumCuenta() == cliente.getNumCuenta()||c.getNombre().equals(cliente.getNombre())) {
				System.out.println("Ese registro ya existe");
				bandera = true;
				break;
			}
		}
		if (!bandera) {
			lista.add(cliente);
			System.out.println("Se guardó");
		}
	}

	@Override
	public void actualizarSaldo(Clientes c) {
		// TODO Auto-generated method stub
		for(int i = 0 ; i < lista.size() ; i++) {
			Clientes cliente = lista.get(i);
			if (cliente.getNumCuenta() == c.getNumCuenta()) {
				if (cliente.isEstatus()) {
					lista.set(i, c);
				}else
					System.out.println("El estatus de la cuenta es Inactivo");
				
			}
		}
	}
	
	@Override
	public Clientes buscarNumCuenta(long numCuenta) {
		// TODO Auto-generated method stub
		for(int i = 0 ; i < lista.size() ; i++) {
			Clientes cliente = lista.get(i);
			if (numCuenta == cliente.getNumCuenta())
				return cliente;
			else
				System.out.println("Cliente no encontrado");
		}
		return null;
	}
	
}
