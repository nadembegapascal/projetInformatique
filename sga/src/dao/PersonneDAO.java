package dao;

import model.Personne;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO (Data Access Object) pour la gestion des Personnes. Partie commune —
 * opérations CRUD sur T_PERSONNE.
 *
 * @author Binôme SGA
 * @version 1.0
 */
public class PersonneDAO {

	// ----------------------------------------------------------------
	// CREATE
	// ----------------------------------------------------------------

	/**
	 * Insère une nouvelle personne dans la base.
	 *
	 * @param p la personne à créer
	 * @return true si l'insertion a réussi
	 * @throws SQLException en cas d'erreur SQL
	 */
	public boolean creer(Personne p) throws SQLException {
		String sql = "INSERT INTO T_PERSONNE (ID_PERSONNE, NOM, PRENOM, DATE_NAISSANCE, FONCTION, STATUT) "
				+ "VALUES (SEQ_PERSONNE.NEXTVAL, ?, ?, ?, ?, 1)";

		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {
			ps.setString(1, p.getNom().toUpperCase());
			ps.setString(2, p.getPrenom());
			ps.setDate(3, p.getDateNaissance() != null ? new java.sql.Date(p.getDateNaissance().getTime()) : null);
			ps.setString(4, p.getFonction());

			int rows = ps.executeUpdate();
			ConnexionDB.commit();
			return rows > 0;
		}
	}

	// ----------------------------------------------------------------
	// READ — lire toutes les personnes actives
	// ----------------------------------------------------------------

	/**
	 * Retourne toutes les personnes actives (statut = 1).
	 *
	 * @return liste de Personne
	 * @throws SQLException en cas d'erreur SQL
	 */
	public List<Personne> listerActives() throws SQLException {
		String sql = "SELECT ID_PERSONNE, NOM, PRENOM, DATE_NAISSANCE, FONCTION, STATUT "
				+ "FROM T_PERSONNE WHERE STATUT = 1 ORDER BY NOM, PRENOM";
		return executerRequete(sql);
	}

	/**
	 * Retourne toutes les personnes (actives et inactives).
	 *
	 * @return liste de Personne
	 * @throws SQLException en cas d'erreur SQL
	 */
	public List<Personne> listerToutes() throws SQLException {
		String sql = "SELECT ID_PERSONNE, NOM, PRENOM, DATE_NAISSANCE, FONCTION, STATUT "
				+ "FROM T_PERSONNE ORDER BY NOM, PRENOM";
		return executerRequete(sql);
	}

	/**
	 * Trouve une personne par son identifiant.
	 *
	 * @param idPersonne identifiant de la personne
	 * @return Personne ou null si non trouvée
	 * @throws SQLException en cas d'erreur SQL
	 */
	public Personne trouverParId(int idPersonne) throws SQLException {
		String sql = "SELECT ID_PERSONNE, NOM, PRENOM, DATE_NAISSANCE, FONCTION, STATUT "
				+ "FROM T_PERSONNE WHERE ID_PERSONNE = ?";

		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {
			ps.setInt(1, idPersonne);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next())
					return mapper(rs);
			}
		}
		return null;
	}

	/**
	 * Recherche des personnes par nom, prénom ou fonction (recherche partielle).
	 *
	 * @param critere texte de recherche (insensible à la casse)
	 * @return liste de Personne correspondant au critère
	 * @throws SQLException en cas d'erreur SQL
	 */
	public List<Personne> rechercher(String critere) throws SQLException {
		String motif = "%" + critere.toUpperCase() + "%";
		String sql = "SELECT ID_PERSONNE, NOM, PRENOM, DATE_NAISSANCE, FONCTION, STATUT " + "FROM T_PERSONNE "
				+ "WHERE UPPER(NOM) LIKE ? OR UPPER(PRENOM) LIKE ? OR UPPER(FONCTION) LIKE ? " + "ORDER BY NOM, PRENOM";

		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {
			ps.setString(1, motif);
			ps.setString(2, motif);
			ps.setString(3, motif);
			return extraireResultats(ps.executeQuery());
		}
	}

	// ----------------------------------------------------------------
	// UPDATE
	// ----------------------------------------------------------------

	/**
	 * Met à jour les informations d'une personne existante.
	 *
	 * @param p personne avec les nouvelles valeurs (id obligatoire)
	 * @return true si la mise à jour a réussi
	 * @throws SQLException en cas d'erreur SQL
	 */
	public boolean modifier(Personne p) throws SQLException {
		String sql = "UPDATE T_PERSONNE SET NOM=?, PRENOM=?, DATE_NAISSANCE=?, FONCTION=? " + "WHERE ID_PERSONNE=?";

		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {
			ps.setString(1, p.getNom().toUpperCase());
			ps.setString(2, p.getPrenom());
			ps.setDate(3, p.getDateNaissance() != null ? new java.sql.Date(p.getDateNaissance().getTime()) : null);
			ps.setString(4, p.getFonction());
			ps.setInt(5, p.getIdPersonne());

			int rows = ps.executeUpdate();
			ConnexionDB.commit();
			return rows > 0;
		}
	}

	// ----------------------------------------------------------------
	// DELETE logique (désactivation — jamais de suppression physique)
	// ----------------------------------------------------------------

	/**
	 * Désactive une personne (suppression logique, statut = 0). Aucune suppression
	 * physique n'est autorisée par les règles métier.
	 *
	 * @param idPersonne identifiant de la personne à désactiver
	 * @return true si la désactivation a réussi
	 * @throws SQLException en cas d'erreur SQL
	 */
	public boolean desactiver(int idPersonne) throws SQLException {
		String sql = "UPDATE T_PERSONNE SET STATUT = 0 WHERE ID_PERSONNE = ?";

		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {
			ps.setInt(1, idPersonne);
			int rows = ps.executeUpdate();
			ConnexionDB.commit();
			return rows > 0;
		}
	}

	// ----------------------------------------------------------------
	// Méthodes utilitaires privées
	// ----------------------------------------------------------------

	private List<Personne> executerRequete(String sql) throws SQLException {
		try (Statement st = ConnexionDB.getInstance().createStatement(); ResultSet rs = st.executeQuery(sql)) {
			return extraireResultats(rs);
		}
	}

	private List<Personne> extraireResultats(ResultSet rs) throws SQLException {
		List<Personne> liste = new ArrayList<>();
		while (rs.next())
			liste.add(mapper(rs));
		return liste;
	}

	private Personne mapper(ResultSet rs) throws SQLException {
		return new Personne(rs.getInt("ID_PERSONNE"), rs.getString("NOM"), rs.getString("PRENOM"),
				rs.getDate("DATE_NAISSANCE"), rs.getString("FONCTION"), rs.getInt("STATUT"));
	}
}
