package vue;

import dao.ConnexionDB;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;

/**
 * Fenêtre de connexion sécurisée au SGA. Lance la fenêtre principale après
 * authentification réussie.
 *
 * @author Binôme SGA
 * @version 1.0
 */
public class LoginFrame extends JFrame {

	private JTextField txtLogin;
	private JPasswordField txtPassword;
	private JButton btnConnexion;
	private JLabel lblMessage;

	public LoginFrame() {
		initialiserComposants();
		configurerFenetre();
	}

	private void initialiserComposants() {
		// ---- Panel central ----
		JPanel panel = new JPanel(new GridBagLayout());
		panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(8, 8, 8, 8);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		// Logo / Titre
		JLabel lblTitre = new JLabel("Système de Gestion d'Accès", JLabel.CENTER);
		lblTitre.setFont(new Font("Arial", Font.BOLD, 18));
		JLabel lblSousTitre = new JLabel("ISGE-BF — 2025-2026", JLabel.CENTER);
		lblSousTitre.setFont(new Font("Arial", Font.PLAIN, 12));
		lblSousTitre.setForeground(Color.GRAY);

		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.gridwidth = 2;
		panel.add(lblTitre, gbc);
		gbc.gridy = 1;
		panel.add(lblSousTitre, gbc);

		// Séparateur
		gbc.gridy = 2;
		gbc.insets = new Insets(15, 8, 15, 8);
		panel.add(new JSeparator(), gbc);
		gbc.insets = new Insets(8, 8, 8, 8);

		// Login
		gbc.gridwidth = 1;
		gbc.gridx = 0;
		gbc.gridy = 3;
		gbc.weightx = 0.3;
		panel.add(new JLabel("Identifiant :"), gbc);
		txtLogin = new JTextField(15);
		gbc.gridx = 1;
		gbc.weightx = 0.7;
		panel.add(txtLogin, gbc);

		// Mot de passe
		gbc.gridx = 0;
		gbc.gridy = 4;
		gbc.weightx = 0.3;
		panel.add(new JLabel("Mot de passe :"), gbc);
		txtPassword = new JPasswordField(15);
		gbc.gridx = 1;
		gbc.weightx = 0.7;
		panel.add(txtPassword, gbc);

		// Message d'erreur
		lblMessage = new JLabel(" ", JLabel.CENTER);
		lblMessage.setForeground(Color.RED);
		lblMessage.setFont(new Font("Arial", Font.ITALIC, 11));
		gbc.gridx = 0;
		gbc.gridy = 5;
		gbc.gridwidth = 2;
		panel.add(lblMessage, gbc);

		// Bouton connexion
		btnConnexion = new JButton("Se connecter");
		btnConnexion.setFont(new Font("Arial", Font.BOLD, 12));
		btnConnexion.setBackground(new Color(0, 102, 153));
		btnConnexion.setForeground(Color.WHITE);
		btnConnexion.setFocusPainted(false);
		gbc.gridy = 6;
		panel.add(btnConnexion, gbc);

		add(panel, BorderLayout.CENTER);

		// ---- Événements ----
		btnConnexion.addActionListener(e -> tenterConnexion());
		txtPassword.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				if (e.getKeyCode() == KeyEvent.VK_ENTER)
					tenterConnexion();
			}
		});
	}

	private void configurerFenetre() {
		setTitle("SGA — Connexion");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(400, 320);
		setLocationRelativeTo(null);
		setResizable(false);
	}

	private void tenterConnexion() {
		String login = txtLogin.getText().trim();
		String password = new String(txtPassword.getPassword());

		if (login.isEmpty() || password.isEmpty()) {
			lblMessage.setText("Veuillez saisir identifiant et mot de passe.");
			return;
		}

		// Vérification simplifiée — en production : hash SHA-256 + table utilisateurs
		if (authentifier(login, password)) {
			dispose();
			SwingUtilities.invokeLater(() -> new MainFrame(login).setVisible(true));
		} else {
			lblMessage.setText("Identifiant ou mot de passe incorrect.");
			txtPassword.setText("");
		}
	}

	/**
	 * Authentification : teste la connexion Oracle avec les credentials saisis. En
	 * production, vérifier dans une table T_UTILISATEUR avec mot de passe hashé.
	 */
	private boolean authentifier(String login, String password) {
		// Compte admin de démonstration
		if ("admin".equals(login) && "sga2026".equals(password)) {
			try {
				ConnexionDB.getInstance(); // teste la connexion Oracle
				return true;
			} catch (SQLException e) {
				lblMessage.setText("Erreur de connexion à la base de données.");
				return false;
			}
		}
		return false;
	}

	public static void main(String[] args) {
		try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		} catch (Exception ignored) {
		}

		SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
	}
}
