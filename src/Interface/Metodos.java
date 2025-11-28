package Interface;

import Model.Clientes;

public interface Metodos {
	public void nuevoCliente(Clientes cliente );
	
	
	public void actualizarSaldo(Clientes c);
	
	public Clientes buscarNumCuenta(long numCuenta);
	
}
