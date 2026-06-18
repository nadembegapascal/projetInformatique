package dao;

import model.TypeAcces;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO pour la gestion des Types d'Accès. Sujet 1 — opérations CRUD sur
 * T_TYPE_ACCES.
 *
 * @author Binôme SGA
 * @version 1.0
 */
public class TypeAccesDAO {

	public boolean creer(TypeAcces t) throws SQLException {
		String sql = "INSERT INTO T_TYPE_ACCES (ID_TYPE, LIBELLE, DESCRIPTION) "
				+ "VALUES (SEQ_TYPE_ACCES.NEXTVAL, ?, ?)";

		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {
			ps.setString(1, t.getLibelle());
			ps.setString(2, t.getDescription());
			int rows = ps.executeUpdate();
			ConnexionDB.commit();
			return rows > 0;
		}
	}

	public List<TypeAcces> listerTous() throws SQLException {
		String sql = "SELECT ID_TYPE, LIBELLE, DESCRIPTION FROM T_TYPE_ACCES ORDER BY LIBELLE";
		List<TypeAcces> liste = new ArrayList<>();
		try (Statement st = ConnexionDB.getInstance().createStatement(); ResultSet rs = st.executeQuery(sql)) {
			while (rs.next())
				liste.add(mapper(rs));
		}
		return liste;
	}

	public TypeAcces trouverParId(int idType) throws SQLException {
		String sql = "SELECT ID_TYPE, LIBELLE, DESCRIPTION FROM T_TYPE_ACCES WHERE ID_TYPE = ?";
		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {
			ps.setInt(1, idType);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next())
					return mapper(rs);
			}
		}
		return null;
	}

	public boolean modifier(TypeAcces t) throws SQLException {
		String sql = "UPDATE T_TYPE_ACCES SET LIBELLE=?, DESCRIPTION=? WHERE ID_TYPE=?";
		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {
			ps.setString(1, t.getLibelle());
			ps.setString(2, t.getDescription());
			ps.setInt(3, t.getIdType());
			int rows = ps.executeUpdate();
			ConnexionDB.commit();
			return rows > 0;
		}
	}

	/**
	 * Supprime un type d'accès uniquement s'il n'est associé à aucun accès. Vérifie
	 * l'intégrité référentielle avant suppression.
	 *
	 * @param idType identifiant du type
	 * @return true si supprimé, false si des accès y sont liés
	 */
	public boolean supprimer(int idType) throws SQLException {
		// Vérification d'intégrité
		String checkSql = "SELECT COUNT(*) FROM T_ACCES WHERE ID_TYPE = ?";
		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(checkSql)) {
			ps.setInt(1, idType);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next() && rs.getInt(1) > 0)
					return false; // accès liés, refus
			}
		}
		String sql = "DELETE FROM T_TYPE_ACCES WHERE ID_TYPE = ?";
		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {
			ps.setInt(1, idType);
			int rows = ps.executeUpdate();
			ConnexionDB.commit();
			return rows > 0;
		}
	}

	private TypeAcces mapper(ResultSet rs) throws SQLException {
		return new TypeAcces(rs.getInt("ID_TYPE"), rs.getString("LIBELLE"), rs.getString("DESCRIPTION"));
	}
}
