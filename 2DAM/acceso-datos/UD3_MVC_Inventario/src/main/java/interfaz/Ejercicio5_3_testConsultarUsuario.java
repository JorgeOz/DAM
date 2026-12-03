package interfaz;

import java.util.Scanner;

import dao.DaoUsuario;
import jdbc.ConexionJdbc;

public class Ejercicio5_3_testConsultarUsuario {
	
	public static void main(String[] args) {
		
		// Interfaz --> Pojo --> DAO
		ConexionJdbc conJdbc = null;
		
		// Entrada
		int id_usuario;
		String nombreGrupo; // --> Lo que nos devuelve
		DaoUsuario daoUsuario;
		
		// Pedir datos al usuario
		Scanner tec = new Scanner(System.in);
		System.out.print("ID Usuario: ");
		id_usuario = tec.nextInt();
		tec.nextLine();
		
		try {

			// Conectar con la BD
			conJdbc = new ConexionJdbc("Configuracion/PropiedadesInventario");
			conJdbc.conectar();
			
			daoUsuario = new DaoUsuario();
			nombreGrupo = daoUsuario.buscarDepartamentoGrupo(id_usuario);
			
			// Salida
			if (nombreGrupo != null) {
				System.out.println("El usuario pertenece a " + nombreGrupo);
			}
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
			conJdbc.desconectar();
		}
	}
}
