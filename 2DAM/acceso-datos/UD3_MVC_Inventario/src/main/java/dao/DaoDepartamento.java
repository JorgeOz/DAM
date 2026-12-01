package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import excepciones.BusinessException;
import jdbc.ConexionJdbc;
import pojos.Departamento;

public class DaoDepartamento extends DaoGenerico<Departamento, Integer> {

	// Sobreescribir método grabar() que viene de la clase DaoGenerico
	@Override
	public void grabar(Departamento d) throws BusinessException {
		
		PreparedStatement pstm = null;
		String sql;
		ResultSet rs;
		
		// Obtengo la conexión a la BD
		Connection con = ConexionJdbc.getConnection();
		
		try {
			sql = "INSERT INTO departamento(nombre) values(?)";
			pstm = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			pstm.setString(1, d.getNombre());
			pstm.executeUpdate();
			
			// Obtener el valor de la clave primaria
			rs = pstm.getGeneratedKeys();
			
			if (rs.first()) {
				Integer id = rs.getInt(1);
				d.setIddepartamento(id);
				System.out.print("Insertado: " + d.getNombre() + " - " + d.getIddepartamento());
			}
			
		} catch(SQLException e) {
			e.printStackTrace();
			throw new BusinessException("ERROR AL INSERTAR");
		} finally {
			ConexionJdbc.cerrar(pstm);
		}
	}
	
	// Sobreescribir método actualizar() que viene de la clase DaoGenerico
	@Override
	public void actualizar(Departamento d) throws BusinessException {
		
		PreparedStatement pstm = null;
		String sql;
		
		// Obtengo la conexión a la BD
		Connection con = ConexionJdbc.getConnection();
		
		try {
			sql = "UPDATE Departamento SET nombre=? WHERE iddepartamento=?";
			pstm = con.prepareStatement(sql);
			pstm.setString(1, d.getNombre());
			pstm.setInt(2, d.getIddepartamento());
			pstm.executeUpdate();
			
		} catch(SQLException e) {
			e.printStackTrace();
			throw new BusinessException("ERROR AL ACTUALIZAR");
		} finally {
			ConexionJdbc.cerrar(pstm);
		}
	}
	
	// Sobreescribir método borrar() que viene de la clase DaoGenerico
	@Override
	public void borrar(Integer id) throws BusinessException {
		
		PreparedStatement pstm = null;
		String sql;
		
		// Obtengo la conexión a la BD
		Connection con = ConexionJdbc.getConnection();
		
		try {
			sql = "DELETE from Departamento WHERE iddepartamento=?";
			pstm = con.prepareStatement(sql);
			pstm.setInt(1, id);
			pstm.executeUpdate();
			
		} catch(SQLException e) {
			e.printStackTrace();
			throw new BusinessException("ERROR AL BORRAR");
		} finally {
			ConexionJdbc.cerrar(pstm);
		}
	}
	
	// Borrar por objeto (Llama al de arriba)
	@Override
	public void borrar(Departamento d) throws BusinessException {
		borrar(d.getIddepartamento());
	}
	
	// Sobreescribir método buscarPorId() que viene de la clase DaoGenerico
	@Override
	public Departamento buscarPorId(Integer id) throws BusinessException {
		
		PreparedStatement pstm = null;
		String sql;
		ResultSet rs = null;
		Departamento result = null;
		
		// Obtengo la conexión a la BD
		Connection con = ConexionJdbc.getConnection();
		
		try {
			sql = "SELECT * from Departamento WHERE iddepartamento=?";
			pstm = con.prepareStatement(sql);
			pstm.setInt(1, id);
			pstm.executeQuery();
			
			// Salida --> Construir Pojo de salida a partir del ResultSet
			if(rs.first()) {
				result = new Departamento();
				result.setIddepartamento(rs.getInt("iddepartamento"));
				result.setNombre(rs.getString("nombre"));
			}
			
		} catch(SQLException e) {
			e.printStackTrace();
			throw new BusinessException("ERROR AL CONSULTAR");
		} finally {
			ConexionJdbc.cerrar(pstm);
		}
		return null;
	}
	
	// Sobreescribir método buscarTodos() que viene de la clase DaoGenerico
	@Override
	public List<Departamento> buscarTodos() throws BusinessException {
		
		PreparedStatement pstm = null;
		String sql;
		ResultSet rs = null;
		List<Departamento> result = new ArrayList<Departamento>();
		
		// Obtengo la conexión a la BD
		Connection con = ConexionJdbc.getConnection();
		
		try {
			sql = "SELECT * from Departamento";
			pstm = con.prepareStatement(sql);
			pstm.executeQuery();
			
			// Salida --> Construir Pojo de salida a partir del ResultSet
			while(rs.next()) {
				Departamento d = new Departamento();
				d.setIddepartamento(rs.getInt("iddepartamento"));
				d.setNombre(rs.getString("nombre"));
				result.add(d);
			}
			
		} catch(SQLException e) {
			e.printStackTrace();
			throw new BusinessException("ERROR AL CONSULTAR");
		} finally {
			ConexionJdbc.cerrar(pstm);
		}
		return null;
	}
	
	// Sobreescribir método grabarOActualizar() que viene de la clase DaoGenerico
	@Override
	public void grabarOActualizar(Departamento d) throws BusinessException {
		
		if(buscarPorId(d.getIddepartamento()) == null) {
			grabar(d);
		} else {
			actualizar(d);
		}
	}
}
