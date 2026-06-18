package dao;

import model.Acces;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO pour la gestion des Points d'Accès. Sujet 1 — opérations CRUD sur T_ACCES
 * avec jointures TYPE et LIEU. Règle métier : 1 accès → 1 seul lieu (garantie
 * par FK en base).
 *
 * @author Binôme SGA
 * @version 1.0
 */
public class AccesDAO {

	// SQL de base avec jointures pour avoir les libellés type et lieu
	private static final String SQL_SELECT = "SELECT a.ID_ACCES, a.LIBELLE, a.DESCRIPTION, a.ID_TYPE, a.ID_LIEU, "
			+ "       t.LIBELLE AS LIBELLE_TYPE, l.LIBELLE AS LIBELLE_LIEU " + "FROM T_ACCES a "
			+ "JOIN T_TYPE_ACCES t ON a.ID_TYPE = t.ID_TYPE " + "JOIN T_LIEU       l ON a.ID_LIEU = l.ID_LIEU ";

	// ----------------------------------------------------------------
	// CREATE
	// ----------------------------------------------------------------

	/**
	 * Crée un nouveau point d'accès.
	 *
	 * @param a accès à créer
	 * @return true si insertion réussie
	 * @throws SQLException en cas d'erreur SQL
	 */
	public boolean creer(Acces a) throws SQLException {
		String sql = "INSERT INTO T_ACCES (ID_ACCES, LIBELLE, DESCRIPTION, ID_TYPE, ID_LIEU) "
				+ "VALUES (SEQ_ACCES.NEXTVAL, ?, ?, ?, ?)";

		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {
			ps.setString(1, a.getLibelle());
			ps.setString(2, a.getDescription());
			ps.setInt(3, a.getIdType());
			ps.setInt(4, a.getIdLieu());
			int rows = ps.executeUpdate();
			ConnexionDB.commit();
			return rows > 0;
		}
	}

	// ----------------------------------------------------------------
	// READ
	// ----------------------------------------------------------------

	/**
	 * Retourne tous les accès, toutes catégories confondues.
	 *
	 * @return liste de tous les accès avec libellés type et lieu
	 * @throws SQLException en cas d'erreur SQL
	 */
	public List<Acces> listerTous() throws SQLException {
		return executerRequete(SQL_SELECT + "ORDER BY l.LIBELLE, a.LIBELLE");
	}

	/**
	 * Retourne les accès d'un lieu donné (filtre par ID_LIEU).
	 *
	 * @param idLieu identifiant du lieu
	 * @return liste des accès du lieu
	 * @throws SQLException en cas d'erreur SQL
	 */
	public List<Acces> listerParLieu(int idLieu) throws SQLException {
		String sql = SQL_SELECT + "WHERE a.ID_LIEU = ? ORDER BY a.LIBELLE";
		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {
			ps.setInt(1, idLieu);
			return extraireResultats(ps.executeQuery());
		}
	}

	/**
	 * Retourne les accès d'un type donné (filtre par ID_TYPE).
	 *
	 * @param idType identifiant du type
	 * @return liste des accès du type
	 * @throws SQLException en cas d'erreur SQL
	 */
	public List<Acces> listerParType(int idType) throws SQLException {
		String sql = SQL_SELECT + "WHERE a.ID_TYPE = ? ORDER BY a.LIBELLE";
		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {
			ps.setInt(1, idType);
			return extraireResultats(ps.executeQuery());
		}
	}

	/**
	 * Recherche multi-critères : libellé, type ou lieu (recherche partielle,
	 * insensible à la casse).
	 *
	 * @param critere texte de recherche
	 * @return liste des accès correspondants
	 * @throws SQLException en cas d'erreur SQL
	 */
	public List<Acces> rechercher(String critere) throws SQLException {
		String motif = "%" + critere.toUpperCase() + "%";
		String sql = SQL_SELECT + "WHERE UPPER(a.LIBELLE) LIKE ? " + "   OR UPPER(t.LIBELLE) LIKE ? "
				+ "   OR UPPER(l.LIBELLE) LIKE ? " + "ORDER BY a.LIBELLE";

		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {
			ps.setString(1, motif);
			ps.setString(2, motif);
			ps.setString(3, motif);
			return extraireResultats(ps.executeQuery());
		}
	}

	/**
	 * Trouve un accès par son identifiant.
	 *
	 * @param idAcces identifiant de l'accès
	 * @return Acces ou null si non trouvé
	 * @throws SQLException en cas d'erreur SQL
	 */
	public Acces trouverParId(int idAcces) throws SQLException {
		String sql = SQL_SELECT + "WHERE a.ID_ACCES = ?";
		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {
			ps.setInt(1, idAcces);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next())
					return mapper(rs);
			}
		}
		return null;
	}

	// ----------------------------------------------------------------
	// UPDATE
	// ----------------------------------------------------------------

	/**
	 * Met à jour un accès existant. La règle "1 accès → 1 seul lieu" est garantie
	 * par la FK en base.
	 *
	 * @param a accès avec les nouvelles valeurs (id obligatoire)
	 * @return true si la mise à jour a réussi
	 * @throws SQLException en cas d'erreur SQL
	 */
	public boolean modifier(Acces a) throws SQLException {
		String sql = "UPDATE T_ACCES SET LIBELLE=?, DESCRIPTION=?, ID_TYPE=?, ID_LIEU=? " + "WHERE ID_ACCES=?";

		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {
			ps.setString(1, a.getLibelle());
			ps.setString(2, a.getDescription());
			ps.setInt(3, a.getIdType());
			ps.setInt(4, a.getIdLieu());
			ps.setInt(5, a.getIdAcces());
			int rows = ps.executeUpdate();
			ConnexionDB.commit();
			return rows > 0;
		}
	}

	// ----------------------------------------------------------------
	// DELETE physique (les accès peuvent être supprimés physiquement)
	// ----------------------------------------------------------------

	/**
	 * Supprime physiquement un accès.
	 *
	 * @param idAcces identifiant de l'accès à supprimer
	 * @return true si suppression réussie
	 * @throws SQLException en cas d'erreur SQL
	 */
	public boolean supprimer(int idAcces) throws SQLException {
		String sql = "DELETE FROM T_ACCES WHERE ID_ACCES = ?";
		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {
			ps.setInt(1, idAcces);
			int rows = ps.executeUpdate();
			ConnexionDB.commit();
			return rows > 0;
		}
	}

	// ----------------------------------------------------------------
	// Utilitaires privés
	// ----------------------------------------------------------------

	private List<Acces> executerRequete(String sql) throws SQLException {
		try (Statement st = ConnexionDB.getInstance().createStatement(); ResultSet rs = st.executeQuery(sql)) {
			return extraireResultats(rs);
		}
	}

	private List<Acces> extraireResultats(ResultSet rs) throws SQLException {
		List<Acces> liste = new ArrayList<>();
		while (rs.next())
			liste.add(mapper(rs));
		return liste;
	}

	private Acces mapper(ResultSet rs) throws SQLException {
		Acces a = new Acces(rs.getInt("ID_ACCES"), rs.getString("LIBELLE"), rs.getString("DESCRIPTION"),
				rs.getInt("ID_TYPE"), rs.getInt("ID_LIEU"));
		a.setLibelleType(rs.getString("LIBELLE_TYPE"));
		a.setLibelleLieu(rs.getString("LIBELLE_LIEU"));
		return a;
	}
}
