package dao;

import model.Badge;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO pour la gestion des Badges (cartes Léo). Partie commune — opérations CRUD
 * sur T_BADGE.
 *
 * @author Binôme SGA
 * @version 1.0
 */
public class BadgeDAO {

	// ----------------------------------------------------------------
	// CREATE
	// ----------------------------------------------------------------

	/**
	 * Crée un nouveau badge et l'associe à une personne. Le trigger
	 * TRG_BADGE_UNICITE_ACTIF empêche 2 badges actifs pour 1 personne.
	 *
	 * @param b badge à créer
	 * @return true si création réussie
	 * @throws SQLException en cas d'erreur SQL (dont violation de contrainte)
	 */
	public boolean creer(Badge b) throws SQLException {
		String sql = "INSERT INTO T_BADGE (NUM_BADGE, DATE_EMISSION, DATE_EXPIRATION, STATUT, ID_PERSONNE) "
				+ "VALUES (?, ?, ?, ?, ?)";

		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {
			ps.setString(1, b.getNumBadge());
			ps.setDate(2, new java.sql.Date(b.getDateEmission().getTime()));
			ps.setDate(3, b.getDateExpiration() != null ? new java.sql.Date(b.getDateExpiration().getTime()) : null);
			ps.setString(4, b.getStatut());
			ps.setInt(5, b.getIdPersonne());

			int rows = ps.executeUpdate();
			ConnexionDB.commit();
			return rows > 0;
		}
	}

	// ----------------------------------------------------------------
	// READ
	// ----------------------------------------------------------------

	/** Retourne tous les badges actifs avec le nom de la personne associée. */
	public List<Badge> listerActifs() throws SQLException {
		String sql = "SELECT b.NUM_BADGE, b.DATE_EMISSION, b.DATE_EXPIRATION, b.STATUT, "
				+ "       b.ID_PERSONNE, p.NOM || ' ' || p.PRENOM AS NOM_PERSONNE " + "FROM T_BADGE b "
				+ "JOIN T_PERSONNE p ON b.ID_PERSONNE = p.ID_PERSONNE " + "WHERE b.STATUT = 'ACTIF' "
				+ "ORDER BY b.NUM_BADGE";
		return executerRequete(sql);
	}

	/** Retourne tous les badges (tous statuts). */
	public List<Badge> listerTous() throws SQLException {
		String sql = "SELECT b.NUM_BADGE, b.DATE_EMISSION, b.DATE_EXPIRATION, b.STATUT, "
				+ "       b.ID_PERSONNE, p.NOM || ' ' || p.PRENOM AS NOM_PERSONNE " + "FROM T_BADGE b "
				+ "JOIN T_PERSONNE p ON b.ID_PERSONNE = p.ID_PERSONNE " + "ORDER BY b.STATUT, b.NUM_BADGE";
		return executerRequete(sql);
	}

	/** Retourne les badges d'une personne donnée. */
	public List<Badge> listerParPersonne(int idPersonne) throws SQLException {
		String sql = "SELECT b.NUM_BADGE, b.DATE_EMISSION, b.DATE_EXPIRATION, b.STATUT, "
				+ "       b.ID_PERSONNE, p.NOM || ' ' || p.PRENOM AS NOM_PERSONNE " + "FROM T_BADGE b "
				+ "JOIN T_PERSONNE p ON b.ID_PERSONNE = p.ID_PERSONNE "
				+ "WHERE b.ID_PERSONNE = ? ORDER BY b.DATE_EMISSION DESC";

		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {
			ps.setInt(1, idPersonne);
			return extraireResultats(ps.executeQuery());
		}
	}

	/** Trouve un badge par son numéro. */
	public Badge trouverParNumero(String numBadge) throws SQLException {
		String sql = "SELECT b.NUM_BADGE, b.DATE_EMISSION, b.DATE_EXPIRATION, b.STATUT, "
				+ "       b.ID_PERSONNE, p.NOM || ' ' || p.PRENOM AS NOM_PERSONNE " + "FROM T_BADGE b "
				+ "JOIN T_PERSONNE p ON b.ID_PERSONNE = p.ID_PERSONNE " + "WHERE b.NUM_BADGE = ?";

		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {
			ps.setString(1, numBadge);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next())
					return mapper(rs);
			}
		}
		return null;
	}

	// ----------------------------------------------------------------
	// UPDATE — changement de statut
	// ----------------------------------------------------------------

	/**
	 * Change le statut d'un badge (ACTIF / SUSPENDU / REVOQUE / EXPIRE).
	 *
	 * @param numBadge numéro du badge
	 * @param statut   nouveau statut
	 * @return true si la mise à jour a réussi
	 */
	public boolean changerStatut(String numBadge, String statut) throws SQLException {
		String sql = "UPDATE T_BADGE SET STATUT = ? WHERE NUM_BADGE = ?";

		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {
			ps.setString(1, statut);
			ps.setString(2, numBadge);
			int rows = ps.executeUpdate();
			ConnexionDB.commit();
			return rows > 0;
		}
	}

	// ----------------------------------------------------------------
	// DELETE logique
	// ----------------------------------------------------------------

	/**
	 * Suppression logique d'un badge (horodatage + motif).
	 *
	 * @param numBadge numéro du badge
	 * @param motif    raison de la suppression
	 * @return true si réussi
	 */
	public boolean supprimer(String numBadge, String motif) throws SQLException {
		String sql = "UPDATE T_BADGE SET STATUT='REVOQUE', DATE_SUPPRESSION=SYSDATE, "
				+ "MOTIF_SUPPRESSION=? WHERE NUM_BADGE=?";

		try (PreparedStatement ps = ConnexionDB.getInstance().prepareStatement(sql)) {
			ps.setString(1, motif);
			ps.setString(2, numBadge);
			int rows = ps.executeUpdate();
			ConnexionDB.commit();
			return rows > 0;
		}
	}

	// ----------------------------------------------------------------
	// Utilitaires privés
	// ----------------------------------------------------------------

	private List<Badge> executerRequete(String sql) throws SQLException {
		try (Statement st = ConnexionDB.getInstance().createStatement(); ResultSet rs = st.executeQuery(sql)) {
			return extraireResultats(rs);
		}
	}

	private List<Badge> extraireResultats(ResultSet rs) throws SQLException {
		List<Badge> liste = new ArrayList<>();
		while (rs.next())
			liste.add(mapper(rs));
		return liste;
	}

	private Badge mapper(ResultSet rs) throws SQLException {
		Badge b = new Badge(rs.getString("NUM_BADGE"), rs.getDate("DATE_EMISSION"), rs.getDate("DATE_EXPIRATION"),
				rs.getString("STATUT"), rs.getInt("ID_PERSONNE"));
		b.setNomPersonne(rs.getString("NOM_PERSONNE"));
		return b;
	}
}
