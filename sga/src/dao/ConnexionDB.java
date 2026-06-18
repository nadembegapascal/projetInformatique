package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Gestionnaire de connexion JDBC vers Oracle Express. Pattern Singleton : une
 * seule connexion partagée dans l'application.
 *
 * @author Binôme SGA
 * @version 1.0
 */
public class ConnexionDB {

	// ----------------------------------------------------------------
	// Paramètres de connexion Oracle Express — adapter selon votre config
	// ----------------------------------------------------------------
	private static final String URL = "jdbc:oracle:thin:@localhost:1521:XE";
	private static final String USER = "SYS";
	private static final String PASSWORD = "1i05jKIL";

	private static Connection instance = null;

	/** Constructeur privé — pattern Singleton */
	private ConnexionDB() {
	}

	/**
	 * Retourne la connexion active (crée une nouvelle si nécessaire).
	 *
	 * @return Connection JDBC vers Oracle
	 * @throws SQLException si la connexion échoue
	 */
	public static Connection getInstance() throws SQLException {
		if (instance == null || instance.isClosed()) {
			try {
				Class.forName("oracle.jdbc.driver.OracleDriver");
				instance = DriverManager.getConnection(URL, USER, PASSWORD);
				instance.setAutoCommit(false); // Gestion manuelle des transactions
			} catch (ClassNotFoundException e) {
				throw new SQLException("Driver Oracle introuvable : " + e.getMessage());
			}
		}
		return instance;
	}

	/** Commit la transaction en cours. */
	public static void commit() {
		try {
			if (instance != null && !instance.isClosed()) {
				instance.commit();
			}
		} catch (SQLException e) {
			System.err.println("[ConnexionDB] Erreur commit : " + e.getMessage());
		}
	}

	/** Rollback la transaction en cours. */
	public static void rollback() {
		try {
			if (instance != null && !instance.isClosed()) {
				instance.rollback();
			}
		} catch (SQLException e) {
			System.err.println("[ConnexionDB] Erreur rollback : " + e.getMessage());
		}
	}

	/** Ferme la connexion proprement. */
	public static void close() {
		try {
			if (instance != null && !instance.isClosed()) {
				instance.close();
				instance = null;
			}
		} catch (SQLException e) {
			System.err.println("[ConnexionDB] Erreur fermeture : " + e.getMessage());
		}
	}
}
