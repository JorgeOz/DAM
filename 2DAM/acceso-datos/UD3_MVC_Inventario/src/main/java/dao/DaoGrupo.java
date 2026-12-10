package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import excepciones.BusinessException;
import jdbc.ConexionJdbc;
import pojos.Grupo;

public class DaoGrupo extends DaoGenerico<Grupo, String> {

	// Sobreescribir método grabar() que viene de la clase DaoGenerico
	@Override
	public void grabar(Grupo g) throws BusinessException {

		PreparedStatement pstm = null;
		String sql;

		// Obtengo la conexión a la BD
		Connection con = ConexionJdbc.getConnection();

		try {
			// El id del grupo es un String que se informa a mano, no es autogenerado
			sql = "INSERT INTO grupo(idgrupo, nombre) VALUES(?,?)";
			pstm = con.prepareStatement(sql);
			pstm.setString(1, g.getIdgrupo());
			pstm.setString(2, g.getNombre());
			pstm.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
			throw new BusinessException("ERROR AL INSERTAR");
		} finally {
			ConexionJdbc.cerrar(pstm);
		}
	}

	// Sobreescribir método actualizar() que viene de la clase DaoGenerico
	@Override
	public void actualizar(Grupo g) throws BusinessException {

		PreparedStatement pstm = null;
		String sql;

		// Obtengo la conexión a la BD
		Connection con = ConexionJdbc.getConnection();

		try {
			sql = "UPDATE grupo SET nombre=? WHERE idgrupo=?";
			pstm = con.prepareStatement(sql);
			pstm.setString(1, g.getNombre());
			pstm.setString(2, g.getIdgrupo());

			if (pstm.executeUpdate() == 0) {
				throw new BusinessException("ELEMENTO NO ENCONTRADO");
			}

		} catch (SQLException e) {
			e.printStackTrace();
			throw new BusinessException("ERROR AL ACTUALIZAR");
		} finally {
			ConexionJdbc.cerrar(pstm);
		}
	}

	// Sobreescribir método borrar() que viene de la clase DaoGenerico
	@Override
	public void borrar(String id) throws BusinessException {

		PreparedStatement pstm = null;
		String sql;

		// Obtengo la conexión a la BD
		Connection con = ConexionJdbc.getConnection();

		try {
			sql = "DELETE FROM grupo WHERE idgrupo=?";
			pstm = con.prepareStatement(sql);
			pstm.setString(1, id);

			if (pstm.executeUpdate() == 0) {
				throw new BusinessException("ELEMENTO NO ENCONTRADO");
			}

		} catch (SQLException e) {
			e.printStackTrace();
			throw new BusinessException("ERROR AL BORRAR");
		} finally {
			ConexionJdbc.cerrar(pstm);
		}
	}

	// Borrar por objeto (Llama al de arriba)
	@Override
	public void borrar(Grupo g) throws BusinessException {
		borrar(g.getIdgrupo());
	}

	// Sobreescribir método buscarPorId() que viene de la clase DaoGenerico
	@Override
	public Grupo buscarPorId(String id) throws BusinessException {

		PreparedStatement pstm = null;
		String sql;
		ResultSet rs = null;
		Grupo result = null;

		// Obtengo la conexión a la BD
		Connection con = ConexionJdbc.getConnection();

		try {
			sql = "SELECT * FROM grupo WHERE idgrupo=?";
			pstm = con.prepareStatement(sql);
			pstm.setString(1, id);
			rs = pstm.executeQuery();

			// Salida --> Construir Pojo de salida a partir del ResultSet
			if (rs.first()) {
				result = new Grupo();
				result.setIdgrupo(rs.getString("idgrupo"));
				result.setNombre(rs.getString("nombre"));
			}

		} catch (SQLException e) {
			e.printStackTrace();
			throw new BusinessException("ERROR AL CONSULTAR");
		} finally {
			ConexionJdbc.cerrar(pstm);
		}
		return result;
	}

	// Sobreescribir método buscarTodos() que viene de la clase DaoGenerico
	@Override
	public List<Grupo> buscarTodos() throws BusinessException {

		PreparedStatement pstm = null;
		String sql;
		ResultSet rs = null;
		List<Grupo> result = new ArrayList<Grupo>();

		// Obtengo la conexión a la BD
		Connection con = ConexionJdbc.getConnection();

		try {
			sql = "SELECT * FROM grupo ORDER BY idgrupo";
			pstm = con.prepareStatement(sql);
			rs = pstm.executeQuery();

			// Salida --> Construir Pojo de salida a partir del ResultSet
			while (rs.next()) {
				Grupo g = new Grupo();
				g.setIdgrupo(rs.getString("idgrupo"));
				g.setNombre(rs.getString("nombre"));
				result.add(g);
			}

		} catch (SQLException e) {
			e.printStackTrace();
			throw new BusinessException("ERROR AL CONSULTAR");
		} finally {
			ConexionJdbc.cerrar(pstm);
		}
		return result;
	}

	// Sobreescribir método grabarOActualizar() que viene de la clase DaoGenerico
	@Override
	public void grabarOActualizar(Grupo g) throws BusinessException {

		if (buscarPorId(g.getIdgrupo()) == null) {
			grabar(g);
		} else {
			actualizar(g);
		}
	}
}
