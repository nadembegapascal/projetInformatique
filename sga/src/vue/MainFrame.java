package vue;

import dao.ConnexionDB;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * Fenêtre principale de l'application SGA. Contient la navigation par onglets
 * vers chaque module.
 *
 * @author Binôme SGA
 * @version 1.0
 */
public class MainFrame extends JFrame {

	private final String utilisateur;
	private JTabbedPane onglets;

	public MainFrame(String utilisateur) {
		this.utilisateur = utilisateur;
		initialiserComposants();
		configurerFenetre();
	}

	private void initialiserComposants() {
		setLayout(new BorderLayout());

		// ---- Barre de titre ----
		JPanel barreHaut = new JPanel(new BorderLayout());
		barreHaut.setBackground(new Color(0, 80, 120));
		barreHaut.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));

		JLabel lblAppli = new JLabel("Système de Gestion d'Accès — ISGE-BF");
		lblAppli.setForeground(Color.WHITE);
		lblAppli.setFont(new Font("Arial", Font.BOLD, 15));

		JLabel lblUser = new JLabel("Connecté : " + utilisateur + "   ");
		lblUser.setForeground(new Color(180, 220, 255));
		lblUser.setFont(new Font("Arial", Font.PLAIN, 12));

		JButton btnDeconnexion = new JButton("Déconnexion");
		btnDeconnexion.setFocusPainted(false);
		btnDeconnexion.addActionListener(e -> deconnecter());

		barreHaut.add(lblAppli, BorderLayout.WEST);
		JPanel droite = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 0));
		droite.setOpaque(false);
		droite.add(lblUser);
		droite.add(btnDeconnexion);
		barreHaut.add(droite, BorderLayout.EAST);
		add(barreHaut, BorderLayout.NORTH);

		// ---- Onglets principaux ----
		onglets = new JTabbedPane();
		onglets.setFont(new Font("Arial", Font.PLAIN, 13));

		onglets.addTab("🏠 Accueil", creerPanelAccueil());
		onglets.addTab("👤 Personnes", new PersonnePanel());
		onglets.addTab("🪪 Badges", new BadgePanel());
		onglets.addTab("📍 Lieux", new LieuPanel());
		onglets.addTab("🚪 Types d'accès", new TypeAccesPanel());
		onglets.addTab("🔑 Accès", new AccesPanel());

		add(onglets, BorderLayout.CENTER);

		// ---- Barre de statut ----
		JPanel barreStatut = new JPanel(new FlowLayout(FlowLayout.LEFT));
		barreStatut.setBorder(BorderFactory.createLoweredBevelBorder());
		JLabel lblStatut = new JLabel("  Prêt — SGA v1.0 | ISGE-BF 2025-2026");
		lblStatut.setFont(new Font("Arial", Font.PLAIN, 11));
		barreStatut.add(lblStatut);
		add(barreStatut, BorderLayout.SOUTH);
	}

	private JPanel creerPanelAccueil() {
		JPanel p = new JPanel(new GridBagLayout());
		p.setBackground(Color.WHITE);
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(10, 10, 10, 10);
		gbc.gridx = 0;

		JLabel titre = new JLabel("Bienvenue dans le Système de Gestion d'Accès");
		titre.setFont(new Font("Arial", Font.BOLD, 20));
		titre.setForeground(new Color(0, 80, 120));

		JLabel sous = new JLabel("ISGE-BF — Projet PDL 2025-2026 | Sujet 1 : Gestion des Accès");
		sous.setFont(new Font("Arial", Font.PLAIN, 13));
		sous.setForeground(Color.GRAY);

		String[] modules = { "👤 Personnes  — Créer, modifier, désactiver les utilisateurs",
				"🪪 Badges      — Gérer les cartes Léo (création, suspension, révocation)",
				"📍 Lieux       — Déclarer et maintenir les zones du bâtiment",
				"🚪 Types d'accès — Porte, Barrière, Portillon, Parking, Ascenseur…",
				"🔑 Accès       — Créer et associer les points d'accès physiques aux lieux" };

		gbc.gridy = 0;
		p.add(titre, gbc);
		gbc.gridy = 1;
		p.add(sous, gbc);
		gbc.gridy = 2;
		p.add(new JSeparator(), gbc);

		for (int i = 0; i < modules.length; i++) {
			JLabel lbl = new JLabel(modules[i]);
			lbl.setFont(new Font("Arial", Font.PLAIN, 13));
			gbc.gridy = 3 + i;
			p.add(lbl, gbc);
		}

		JLabel aide = new JLabel("Utilisez les onglets en haut pour naviguer entre les modules.");
		aide.setFont(new Font("Arial", Font.ITALIC, 12));
		aide.setForeground(new Color(100, 100, 180));
		gbc.gridy = 3 + modules.length + 1;
		gbc.insets = new Insets(20, 10, 10, 10);
		p.add(aide, gbc);

		return p;
	}

	private void deconnecter() {
		int rep = JOptionPane.showConfirmDialog(this, "Voulez-vous vraiment vous déconnecter ?", "Déconnexion",
				JOptionPane.YES_NO_OPTION);
		if (rep == JOptionPane.YES_OPTION) {
			ConnexionDB.close();
			dispose();
			SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
		}
	}

	private void configurerFenetre() {
		setTitle("SGA — Système de Gestion d'Accès | ISGE-BF");
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setSize(1100, 700);
		setLocationRelativeTo(null);
		setMinimumSize(new Dimension(900, 600));

		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				int rep = JOptionPane.showConfirmDialog(MainFrame.this, "Quitter l'application ?", "Fermeture",
						JOptionPane.YES_NO_OPTION);
				if (rep == JOptionPane.YES_OPTION) {
					ConnexionDB.close();
					System.exit(0);
				}
			}
		});
	}
}
