package examen4;

import java.util.Scanner;



/**
 * Clase principal que gestiona la interacción con el usuario a través de consola.
 */
public class Main {
	
	//Llamada a ListadoEmpleado
	private static ListadoEmpleados misEmpleados=new ListadoEmpleados();
	
	//Creación de scanner estático para interactuar con la consola
	private static Scanner reader = new Scanner(System.in);

	public static void main(String[] args) {

		//Para que funcione la aplicación y el usuario interactúe con ella mediante a la consola
		mostrarMenu();

		reader.close();
	}
	
	/**
	 * Bucle principal de la aplicación que procesa las opciones del menú.
	 */
	public static void mostrarMenu() {
		boolean salir = false;
		
		//Hasta que el usuario seleccione la opción 0
		while(!salir) {
			
			
			System.out.println(" ===== MENÚ DE LA PLANTILLA =====");
				System.out.println("1. Añadir empleado");
		        System.out.println("2. Listar todos los empleados");
		        System.out.println("3. Buscar por Dni");
		        System.out.println("4. Modificar horas extra");
		        System.out.println("5. Modificar % bonificación");
		        System.out.println("6. Modificar precio hora extra");
		        System.out.println("7. Eliminar empleado");
		        System.out.println("8. Ver estadísticas");
		        System.out.println("0. Salir");
		        System.out.print("Seleccione una opción: ");
			
	       //Pasamos la opcion por una función para saber si funciona
	        int opcion = leerOpcion();
	        
	        //Opciones con sus funciones correspondientes
	        switch(opcion) {
            case 1 -> menuAnadirEmpleado();
            case 2 -> misEmpleados.listarTodos();
            case 3 -> menuBuscarEmpleado();
            case 4 -> menuModificarHorasExtra();
            case 5 -> menuModificarBonificacion();
            case 6 -> menuModificarPrecioHorasExtra();
            case 7 -> menuEliminarEmpleado();
            case 8 -> menuEstadisticas();
            case 0 -> {
            	//Para salir
            	salir = true;
            	System.out.println("Saliendo...");
            }
            default -> System.out.println("Opción no válida.");
        }
	

		}
	}
	
	//Método para evitar que el programa se colapse si se introducen letras
	private static int leerOpcion() {
		try {
			return Integer.parseInt(reader.nextLine());
		} catch (NumberFormatException e){
			return -1; 
		}
	}
	
	//Método para añadir los empleados (Opción1)
	private static void menuAnadirEmpleado() {
        System.out.print("Introduce el Dni: ");
        String dni = reader.nextLine();
       
        // Validación de existencia antes de pedir más datos
        if (misEmpleados.buscarPorDni(dni) != null) {
            System.out.println("Error: Ya existe un empleado con ese Dni.");
            return; // Salimos de la función
        }

        //Pedimos los datos
        System.out.print("Nombre: ");
        String nombre = reader.nextLine();
        System.out.print("Salario base: ");
        double salarioBase = Double.parseDouble(reader.nextLine());
        System.out.print("Porcentaje de bonificación (0-30): ");
        double porcentajeBonificacion = Double.parseDouble(reader.nextLine());

        //Si el porcentaje entra en los límites se crea el nuevo empleado
        if(porcentajeBonificacion>0&&porcentajeBonificacion<30) {
        	 Empleado nuevo = new Empleado(dni, nombre, salarioBase, porcentajeBonificacion);
             if (misEmpleados.añadirEmpleado(nuevo)) {
                 System.out.println("Empleado registrado con éxito.");
             }
        }else {
        	System.out.println("Error, el porcentaje debe de estar comprendido entre 0-30");
        }
       
    }	
	
	
	//Método para buscar empleados en la plantilla (Opción 3)
	private static void menuBuscarEmpleado() {
		System.out.println("Escribe el Dni:");
		String dni=reader.nextLine();
		
		Empleado empleado=misEmpleados.buscarPorDni(dni);
		
		//Si el dni se encuentra te lo confirma, si no, te dice que no se ha encontrado
		if(empleado==null) {
			System.out.println("No se ha encontrado el Dni");
		}else {
			System.out.println("Se ha encontrado el Dni:");
			System.out.println(empleado);
			
		}
	}
	
	
	//Método para modificar las horas extra de un empleado (Opción 4)
	private static void menuModificarHorasExtra(){
		System.out.println("Escribe el Dni:");
		String dni=reader.nextLine();
		
		
		System.out.println("Nuevo valor de horas extra:");
		int horas=Integer.parseInt(reader.nextLine());
		
		//Si se encuentra el Dni se modifican las horas
		if(misEmpleados.modificarHorasExtra(dni, horas)) {
			System.out.println("Horas modificadas correctamente");
		}else {
			System.out.println("No se encontró el Dni");
		}
	}
	
	
	//Método para modificar la bonificación de un empleado (Opción 5)
	private static void menuModificarBonificacion() {
		System.out.println("Escribe el Dni:");
		String dni=reader.nextLine();
		
		System.out.println("Nuevo porcentaje:");
		int porcentaje=Integer.parseInt(reader.nextLine());
		
		if(misEmpleados.modificarBonificacion(dni, porcentaje)) {
			System.out.println("Bonificación modificada");
		}else {
			System.out.println("No se ha encontrado el Dni");
		}
	}
	
	
	//Método para modificar el precio de las horas extra en general (Opción 6)
	private static void menuModificarPrecioHorasExtra() {
		System.out.println("Nuevo precio de las horas extra:");
		double precio=Double.parseDouble(reader.nextLine());
		
		//Se modifica siempre ya que no tienes que buscar a un empleado al ser estático
		Empleado.getPrecioHorasExtra(precio);
		System.out.println("Modificado con éxito");
	}
	
	
	//Método para poder eliminar a un empleado mediante el Dni. Además te pide confirmarlo
	private static void menuEliminarEmpleado() {
		System.out.println("Escribe el dni:");
		String dni=reader.nextLine();
		
		
		System.out.println("¿Estás seguro de que lo quieres eliminar?");
		System.out.println("Escribe 'confirmar'");
		String respuesta=reader.nextLine();
		
		//Si la respuesta es confirmar y existe el Dni se borra el empleado
		if(respuesta!="confirmar") {
			if(misEmpleados.eliminarPorDni(dni)) {
				System.out.println("Eliminado");
			}else {
				System.out.println("Error, no se ha enocntrado el Dni");
			}
		}
		
	}
	
	private static void menuEstadisticas() {
        System.out.println("--- ESTADÍSTICAS ---");
        System.out.println("Ingreso total por bonificación: " + misEmpleados.calcularGastoBonificaciones() + "€");
        System.out.println("Listado de Empleados con alto desempeño:");
        misEmpleados.listarEmpleadosDesempeñoAlto();
    }
}
	
