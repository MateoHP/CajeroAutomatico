package Model;

public class Clientes {
	private long numCuenta;
	private String nombre;
	private String correo;
	private double saldo;
	private boolean estatus;
	
	
	public Clientes(long numCuenta, String nombre, String correo, double saldo, boolean estatus) {
		this.numCuenta = numCuenta;
		this.nombre = nombre;
		this.correo = correo;
		this.saldo = saldo;
		this.estatus = estatus;
	}


	@Override
	public String toString() {
		return "Clientes [numCuenta=" + numCuenta + ", nombre=" + nombre + ", correo=" + correo + ", saldo=" + saldo
				+ ", estatus=" + estatus + "]";
	}


	public long getNumCuenta() {
		return numCuenta;
	}


	public void setNumCuenta(long numCuenta) {
		this.numCuenta = numCuenta;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getCorreo() {
		return correo;
	}


	public void setCorreo(String correo) {
		this.correo = correo;
	}


	public double getSaldo() {
		return saldo;
	}


	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}


	public boolean isEstatus() {
		return estatus;
	}


	public void setEstatus(boolean estatus) {
		this.estatus = estatus;
	}
	
}
