package examen4;

import java.util.ArrayList;

public class ListadoEmpleados {

	ArrayList<Empleado> plantilla=new ArrayList<>();
	
	
	public ListadoEmpleados() {
		this.plantilla=new ArrayList<>();
	}
	
	/**
	 * Añade un empleado a la plantilla si no existe previamente.
	 * @param e El empleado a añadir.
	 * @return true si se añadió, false si la matrícula ya existía.
	 */
	public boolean añadirEmpleado(Empleado e) {
		 if(!plantilla.contains(e)) {
		        return plantilla.add(e); // Si no existe, lo añade y devuelve true
		    }
		    return false; // Si ya existe, devuelve false
	}
	
	/** Imprime por consola todos los empleados o un aviso si la plantilla está vacía. */
	public void listarTodos() {
		if(plantilla.isEmpty()) {
			System.out.println("La flota está vacía");
		} else {
			for(Empleado e: plantilla) {
				System.out.println(e);
				System.out.println("-------------");
			}
		}
	}
	
	/**
	 * Busca un empleado por su dni sin distinguir mayúsculas.
	 * @param dni Dni a buscar.
	 * @return El objeto Empleado encontrado o null si no existe.
	 */
	public Empleado buscarPorDni(String dni) {
		for(Empleado e : plantilla) {
			if(e.getDni().equalsIgnoreCase(dni)) {
				return e;
			}
		}
		return null;
	}
	
	/**
	 * Busca un empleado por su dni y modifica las horas si lo encuentra.
	 * @param dni Dni a buscar.
	 * @param horas Horas extra del empleado que se quiere modificar
	 * @return true si se consigue modificar, false de lo contario.
	 */
	public boolean modificarHorasExtra(String dni, int horas) {
	    Empleado e = buscarPorDni(dni);
	    if (e != null) {
	        e.setHorasExtra(horas);
	        return true; 
	    }
	    return false; 
	}
	
	
	/**
	 * Modifica el porcentaje de bonificacion de un empleado
	 * @param dni
	 * @param porcentaje
	 * @return true si se ha modificado, false en caso contrario
	 */
	public boolean modificarBonificacion(String dni, double porcentaje) {
	    Empleado e = buscarPorDni(dni);
	    if (e != null) {
	        e.setPorcentajeBonificacion(porcentaje);
	        return true;
	    }
	    return false;
	}
	
	/**
	 * Elimina un empleado de la plantilla mediante su dni.
	 * @param dni El dni del empleado a borrar.
	 * @return true si se encontró y eliminó, false en caso contrario.
	 */
	public boolean eliminarPorDni(String dni) {
		Empleado e = buscarPorDni(dni);
		return plantilla.remove(e); 
	}
	
	/** @return Sumatorio de todos los ingresos por recargos de la plantilla. */
	public double calcularGastoBonificaciones() {
		double suma = 0;
		for(Empleado e : plantilla) {
			suma += e.importeBonificacion();
		}
		return suma;
	}
	
	/** Lista solo aquellos empleados cuya bonificación es mayor a 15%. */
	public void listarEmpleadosDesempeñoAlto() {
	    boolean hayPremium = false;
	    for (Empleado e : plantilla) {
	        if (e.recargoPremiumSuperior()) {
	            System.out.println(e);
	            System.out.println("-------------");
	            hayPremium = true;
	        }
	    }
	    if (!hayPremium) {
	        System.out.println("No hay empleados con bonificación superior a 15%.");
	    }
	}
	
}
