package interfaz;

import java.util.Scanner;

import dao.DaoDepartamento;
import dao.DaoUsuario;
import jdbc.ConexionJdbc;
import pojos.Departamento;

public class Ejercicio5_2_testValidarUsuario {
	
	public static void main(String[] args) {
		
		// Interfaz --> Pojo --> DAO
		ConexionJdbc conJdbc = null;
		
		// Entrada
		String nombreUsuario, password = null;
		Boolean esValido = false; // --> Lo que nos devuelve
		DaoUsuario daoUsuario = new DaoUsuario();
		
		// Pedir datos al usuario
		Scanner tec = new Scanner(System.in);
		System.out.print("Nombre del usuario (username): ");
		nombreUsuario = tec.nextLine();
		
		System.out.print("Password: ");
		password = tec.nextLine();
		
		try {

			// Conectar con la BD
			conJdbc = new ConexionJdbc("Configuracion/PropiedadesInventario");
			conJdbc.conectar();
			esValido = daoUsuario.testUsuario(nombreUsuario, password);
			
			// Salida
			if(esValido == true) {
				System.out.println("Usuario correcto");
			} else {
				System.out.println("Usuario incorrecto");
			}
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
			conJdbc.desconectar();
		}
	}
}
