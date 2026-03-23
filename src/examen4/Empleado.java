package examen4;

import java.util.Objects;

public class Empleado {
	

	private String dni;
	private String nombre;
	private double salarioBase;
	private double porcentajeBonificacion;
	private static double precioHorasExtra=10;//Lo inicializo en 10 como ejemplo
	private int horasExtra=2;//Lo inicializo en 2 como ejemplo
	
	/**
	 * Constructor principal para el programa
	 * @param dni
	 * @param nombre
	 * @param salarioBase
	 * @param porcentajeBonificacion
	 */
	public Empleado(String dni, String nombre, double salarioBase, double porcentajeBonificacion) {
		
		this.dni = dni;
		this.nombre = nombre;
		this.salarioBase = salarioBase;
		this.porcentajeBonificacion = porcentajeBonificacion;
		
	}


	//------GETTERS Y SETTERS--------
	
	public String getDni() {
		return dni;
	}


	public void setDni(String dni) {
		this.dni = dni;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public double getSalarioBase() {
		return salarioBase;
	}


	public void setSalarioBase(double salarioBase) {
		this.salarioBase = salarioBase;
	}


	public double getPorcentajeBonificacion() {
		return porcentajeBonificacion;
	}


	/**
	 * Actualiza el porcentaje si está comprendido entre los límites
	 * @param porcentajeBonificacion
	 */
	public void setPorcentajeBonificacion(double porcentajeBonificacion) {
		if (porcentajeBonificacion>0&&porcentajeBonificacion<30) {
			this.porcentajeBonificacion = porcentajeBonificacion;
		}else {
			System.out.println("El porcentaje debe de estar entre 0 y 30%");
		}
		
	}


	public static double getPrecioHorasExtra(double precio) {
		return precioHorasExtra;
	}


	public void setPrecioHorasExtra(double precioHorasExtra) {
		Empleado.precioHorasExtra = precioHorasExtra;
	}


	public int getHorasExtra() {
		return horasExtra;
	}


	public void setHorasExtra(int horasExtra) {
		this.horasExtra = horasExtra;
	}
	
	
	//-------Funciones adicionales---------
	
	/** @return el importe de la bonificación*/
	public double importeBonificacion(){
		return salarioBase*porcentajeBonificacion/100.0;
	}
	
	/**
	 * 
	 * @return el complemento que se le da al empleado por trabajar más
	 */
	public double complementoHorasExtra() {
		return horasExtra*precioHorasExtra;
	}
	
	/**
	 * 
	 * @return lo que gana el empleado en total
	 */
	public double ingresoTotal() {
		return salarioBase + importeBonificacion() + complementoHorasExtra();
	}
	
	
	@Override
	public String toString() {
	    return dni + " - " + nombre + "\n" +
	           "SalarioBase: " + salarioBase + " | Bonificación: " + complementoHorasExtra() +
	           " (" + porcentajeBonificacion + "%)\n" +
	           "Horas extra: " + horasExtra + " | Total bruto: " + ingresoTotal();
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(dni);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Empleado other = (Empleado) obj;
		return Objects.equals(dni, other.dni);
	}
	
	/**
	 * 
	 * @return true si el empleado tiene un porcentaje de bonificación mayor a 15
	 */
	public boolean recargoPremiumSuperior() {
		return porcentajeBonificacion>15;
	}
}
