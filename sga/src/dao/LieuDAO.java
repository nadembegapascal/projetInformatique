package dao;

import model.Lieu;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO pour la gestion des Lieux. Partie commune — opérations CRUD sur T_LIEU.
 *
 * @author Binôme SGA
 * @version 1.0
 */
public class LieuDAO {

	public boolean creer(Lieu l) throws SQLException {
		String sql = "INSERT INTO T_LIEU (ID_LIEU, LIBELLE, EMPLACEMENT, HORAIRE_OUV, MAX_SIMULTANE, STATUT) "
				+ "VALUES (SEQ_LIEU.NEXTVAL, ?, ?, ?, ?, ?)";

		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {
			ps.setString(1, l.getLibelle());
			ps.setString(2, l.getEmplacement());
			ps.setString(3, l.getHoraireOuverture());
			ps.setInt(4, l.getMaxSimultane());
			ps.setString(5, l.getStatut());
			int rows = ps.executeUpdate();
			ConnexionDB.commit();
			return rows > 0;
		}
	}

	public List<Lieu> listerTous() throws SQLException {
		String sql = "SELECT ID_LIEU, LIBELLE, EMPLACEMENT, HORAIRE_OUV, MAX_SIMULTANE, STATUT "
				+ "FROM T_LIEU ORDER BY LIBELLE";
		List<Lieu> liste = new ArrayList<>();
		try (Statement st = ConnexionDB.getInstance().createStatement(); ResultSet rs = st.executeQuery(sql)) {
			while (rs.next())
				liste.add(mapper(rs));
		}
		return liste;
	}

	public Lieu trouverParId(int idLieu) throws SQLException {
		String sql = "SELECT ID_LIEU, LIBELLE, EMPLACEMENT, HORAIRE_OUV, MAX_SIMULTANE, STATUT "
				+ "FROM T_LIEU WHERE ID_LIEU = ?";

		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {
			ps.setInt(1, idLieu);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next())
					return mapper(rs);
			}
		}
		return null;
	}

	public boolean modifier(Lieu l) throws SQLException {
		String sql = "UPDATE T_LIEU SET LIBELLE=?, EMPLACEMENT=?, HORAIRE_OUV=?, "
				+ "MAX_SIMULTANE=?, STATUT=? WHERE ID_LIEU=?";

		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {
			ps.setString(1, l.getLibelle());
			ps.setString(2, l.getEmplacement());
			ps.setString(3, l.getHoraireOuverture());
			ps.setInt(4, l.getMaxSimultane());
			ps.setString(5, l.getStatut());
			ps.setInt(6, l.getIdLieu());
			int rows = ps.executeUpdate();
			ConnexionDB.commit();
			return rows > 0;
		}
	}

	private Lieu mapper(ResultSet rs) throws SQLException {
		return new Lieu(rs.getInt("ID_LIEU"), rs.getString("LIBELLE"), rs.getString("EMPLACEMENT"),
				rs.getString("HORAIRE_OUV"), rs.getInt("MAX_SIMULTANE"), rs.getString("STATUT"));
	}

	public boolean supprimer(int idLieu) throws SQLException {
		String sql = "DELETE FROM T_LIEU WHERE ID_LIEU = ?";

		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {

			ps.setInt(1, idLieu);

			int rows = ps.executeUpdate();
			ConnexionDB.commit();

			return rows > 0;
		}
	}
}
