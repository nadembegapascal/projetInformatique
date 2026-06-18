package vue;

import dao.LieuDAO;
import model.Lieu;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Panel de gestion des Lieux (zones physiques du bâtiment).
 * Partie commune.
 *
 * @author  Binôme SGA
 * @version 1.0
 */

private static final long serialVersionUID=1L;

public class LieuPanel extends JPanel {

	private final LieuDAO dao = new LieuDAO();

	private JTable table;
	private DefaultTableModel modeleTable;

	private JTextField txtLibelle, txtEmplacement, txtHoraire;
	private JSpinner spinMax;
	private JComboBox<String> cbStatut;
	private JButton btnAjouter, btnModifier;
	private JLabel lblMessage;

	private int idSelectionne = -1;

	public LieuPanel() {
		setLayout(new BorderLayout(8, 8));
		setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		JLabel titre = new JLabel("  Gestion des lieux — zones physiques du bâtiment ISGE-BF");
		titre.setFont(new Font("Arial", Font.BOLD, 13));
		titre.setForeground(new Color(0, 80, 120));
		add(titre, BorderLayout.NORTH);
		add(creerTableau(), BorderLayout.CENTER);
		add(creerPanelFormulaire(), BorderLayout.EAST);
		chargerDonnees();
	}

	private JScrollPane creerTableau() {
		String[] cols = { "ID", "Libellé", "Emplacement", "Horaire ouverture", "Max simultané", "Statut" };
		modeleTable = new DefaultTableModel(cols, 0) {
			@Override
			public boolean isCellEditable(int r, int c) {
				return false;
			}
		};
		table = new JTable(modeleTable);
		table.setRowHeight(22);
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		table.getColumnModel().getColumn(0).setMaxWidth(45);
		table.getColumnModel().getColumn(1).setPreferredWidth(200);
		table.getSelectionModel().addListSelectionListener(e -> {
			if (!e.getValueIsAdjusting())
				remplirFormulaire();
		});
		return new JScrollPane(table);
	}

	private JPanel creerPanelFormulaire() {
		JPanel p = new JPanel(new GridBagLayout());
		p.setBorder(BorderFactory.createTitledBorder("Détail / Saisie"));
		p.setPreferredSize(new Dimension(285, 0));
		GridBagConstraints g = new GridBagConstraints();
		g.insets = new Insets(5, 6, 5, 6);
		g.fill = GridBagConstraints.HORIZONTAL;

		txtLibelle = new JTextField(14);
		txtEmplacement = new JTextField(14);
		txtHoraire = new JTextField(14);
		spinMax = new JSpinner(new SpinnerNumberModel(0, 0, 9999, 1));
		cbStatut = new JComboBox<>(new String[] { Lieu.STATUT_OUVERT, Lieu.STATUT_FERME });
		lblMessage = new JLabel(" ");
		lblMessage.setFont(new Font("Arial", Font.ITALIC, 11));

		ajouterLigne(p, g, 0, "Libellé *", txtLibelle);
		ajouterLigne(p, g, 1, "Emplacement", txtEmplacement);
		ajouterLigne(p, g, 2, "Horaires d'ouverture", txtHoraire);
		ajouterLigne(p, g, 3, "Max simultané (0=∞)", spinMax);
		ajouterLigne(p, g, 4, "Statut", cbStatut);

		g.gridx = 0;
		g.gridy = 5;
		g.gridwidth = 2;
		g.insets = new Insets(8, 6, 2, 6);
		p.add(lblMessage, g);

		btnAjouter = new JButton("➕ Ajouter lieu");
		btnModifier = new JButton("✏ Modifier lieu");
		btnModifier.setEnabled(false);

		JPanel btns = new JPanel(new GridLayout(2, 1, 0, 5));
		btns.add(btnAjouter);
		btns.add(btnModifier);
		g.gridy = 6;
		g.insets = new Insets(12, 6, 5, 6);
		p.add(btns, g);

		JButton btnVider = new JButton("✖ Vider");
		btnVider.setFont(new Font("Arial", Font.PLAIN, 11));
		g.gridy = 7;
		g.insets = new Insets(4, 6, 5, 6);
		p.add(btnVider, g);

		btnAjouter.addActionListener(e -> actionAjouter());
		btnModifier.addActionListener(e -> actionModifier());
		btnVider.addActionListener(e -> viderFormulaire());

		return p;
	}

	private void actionAjouter() {
		if (txtLibelle.getText().trim().isEmpty()) {
			afficherErreur("Le libellé est obligatoire.");
			return;
		}
		try {
			Lieu l = new Lieu(0, txtLibelle.getText().trim(), txtEmplacement.getText().trim(),
					txtHoraire.getText().trim(), (int) spinMax.getValue(), (String) cbStatut.getSelectedItem());
			dao.creer(l);
			afficherSucces("Lieu ajouté.");
			viderFormulaire();
			chargerDonnees();
		} catch (Exception ex) {
			afficherErreur("Erreur : " + ex.getMessage());
		}
	}

	private void actionModifier() {
		if (idSelectionne < 0)
			return;
		if (txtLibelle.getText().trim().isEmpty()) {
			afficherErreur("Le libellé est obligatoire.");
			return;
		}
		try {
			Lieu l = new Lieu(idSelectionne, txtLibelle.getText().trim(), txtEmplacement.getText().trim(),
					txtHoraire.getText().trim(), (int) spinMax.getValue(), (String) cbStatut.getSelectedItem());
			dao.modifier(l);
			afficherSucces("Lieu modifié.");
			chargerDonnees();
		} catch (Exception ex) {
			afficherErreur("Erreur : " + ex.getMessage());
		}
	}

	private void chargerDonnees() {
		try {
			List<Lieu> liste = dao.listerTous();
			modeleTable.setRowCount(0);
			for (Lieu l : liste) {
				modeleTable.addRow(
						new Object[] { l.getIdLieu(), l.getLibelle(), l.getEmplacement(), l.getHoraireOuverture(),
								l.getMaxSimultane() == 0 ? "Illimité" : l.getMaxSimultane(), l.getStatut() });
			}
		} catch (Exception ex) {
			afficherErreur("Erreur chargement : " + ex.getMessage());
		}
	}

	private void remplirFormulaire() {
		int ligne = table.getSelectedRow();
		if (ligne < 0)
			return;
		idSelectionne = (int) modeleTable.getValueAt(ligne, 0);
		txtLibelle.setText((String) modeleTable.getValueAt(ligne, 1));
		txtEmplacement.setText((String) modeleTable.getValueAt(ligne, 2));
		txtHoraire.setText((String) modeleTable.getValueAt(ligne, 3));
		Object max = modeleTable.getValueAt(ligne, 4);
		spinMax.setValue("Illimité".equals(max) ? 0 : max);
		cbStatut.setSelectedItem(modeleTable.getValueAt(ligne, 5));
		btnModifier.setEnabled(true);
	}

	private void viderFormulaire() {
		idSelectionne = -1;
		txtLibelle.setText("");
		txtEmplacement.setText("");
		txtHoraire.setText("");
		spinMax.setValue(0);
		cbStatut.setSelectedIndex(0);
		btnModifier.setEnabled(false);
		lblMessage.setText(" ");
		table.clearSelection();
	}

	private void ajouterLigne(JPanel p, GridBagConstraints g, int row, String lbl, JComponent comp) {
		g.gridwidth = 1;
		g.gridx = 0;
		g.gridy = row;
		g.weightx = 0;
		p.add(new JLabel(lbl), g);
		g.gridx = 1;
		g.weightx = 1;
		p.add(comp, g);
	}

	private void afficherSucces(String m) {
		lblMessage.setForeground(new Color(0, 128, 0));
		lblMessage.setText(m);
	}

	private void afficherErreur(String m) {
		lblMessage.setForeground(Color.RED);
		lblMessage.setText(m);
	}
}
