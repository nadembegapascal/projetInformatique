package vue;

import model.TypeAcces;
import service.AccesService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Panel de gestion des Types d'Accès. Sujet 1 — Porte, Barrière, Portillon,
 * Parking, Ascenseur…
 *
 * @author Binôme SGA
 * @version 1.0
 */
public class TypeAccesPanel extends JPanel {

	private final AccesService service = new AccesService();

	private JTable table;
	private DefaultTableModel modeleTable;

	private JTextField txtLibelle;
	private JTextArea txtDescription;
	private JButton btnAjouter, btnModifier, btnSupprimer;
	private JLabel lblMessage;

	private int idSelectionne = -1;

	public TypeAccesPanel() {
		setLayout(new BorderLayout(8, 8));
		setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		JLabel titre = new JLabel("  Types d'accès — Porte, Barrière, Portillon, Parking, Ascenseur…");
		titre.setFont(new Font("Arial", Font.BOLD, 13));
		titre.setForeground(new Color(0, 80, 120));
		add(titre, BorderLayout.NORTH);
		add(creerTableau(), BorderLayout.CENTER);
		add(creerPanelFormulaire(), BorderLayout.EAST);
		chargerDonnees();
	}

	private JScrollPane creerTableau() {
		String[] cols = { "ID", "Libellé", "Description" };
		modeleTable = new DefaultTableModel(cols, 0) {
			@Override
			public boolean isCellEditable(int r, int c) {
				return false;
			}
		};
		table = new JTable(modeleTable);
		table.setRowHeight(24);
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		table.getColumnModel().getColumn(0).setMaxWidth(45);
		table.getColumnModel().getColumn(1).setPreferredWidth(150);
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
		txtDescription = new JTextArea(5, 14);
		txtDescription.setLineWrap(true);
		txtDescription.setWrapStyleWord(true);
		JScrollPane scDesc = new JScrollPane(txtDescription);

		lblMessage = new JLabel(" ");
		lblMessage.setFont(new Font("Arial", Font.ITALIC, 11));

		// Libellé
		g.gridwidth = 1;
		g.gridx = 0;
		g.gridy = 0;
		g.weightx = 0;
		p.add(new JLabel("Libellé *"), g);
		g.gridx = 1;
		g.weightx = 1;
		p.add(txtLibelle, g);

		// Description
		g.gridx = 0;
		g.gridy = 1;
		g.weightx = 0;
		p.add(new JLabel("Description"), g);
		g.gridx = 1;
		g.weightx = 1;
		g.weighty = 1;
		g.fill = GridBagConstraints.BOTH;
		p.add(scDesc, g);
		g.fill = GridBagConstraints.HORIZONTAL;
		g.weighty = 0;

		// Message
		g.gridx = 0;
		g.gridy = 2;
		g.gridwidth = 2;
		g.insets = new Insets(8, 6, 2, 6);
		p.add(lblMessage, g);

		// Boutons
		btnAjouter = new JButton("➕ Ajouter type");
		btnModifier = new JButton("✏ Modifier type");
		btnSupprimer = new JButton("🗑 Supprimer type");
		btnModifier.setEnabled(false);
		btnSupprimer.setEnabled(false);

		JPanel btns = new JPanel(new GridLayout(3, 1, 0, 5));
		btns.add(btnAjouter);
		btns.add(btnModifier);
		btns.add(btnSupprimer);
		g.gridy = 3;
		g.insets = new Insets(12, 6, 5, 6);
		p.add(btns, g);

		JButton btnVider = new JButton("✖ Vider");
		btnVider.setFont(new Font("Arial", Font.PLAIN, 11));
		g.gridy = 4;
		g.insets = new Insets(4, 6, 5, 6);
		p.add(btnVider, g);

		btnAjouter.addActionListener(e -> actionAjouter());
		btnModifier.addActionListener(e -> actionModifier());
		btnSupprimer.addActionListener(e -> actionSupprimer());
		btnVider.addActionListener(e -> viderFormulaire());

		return p;
	}

	private void actionAjouter() {
		if (txtLibelle.getText().trim().isEmpty()) {
			afficherErreur("Le libellé est obligatoire.");
			return;
		}
		try {
			service.creerType(txtLibelle.getText(), txtDescription.getText());
			afficherSucces("Type d'accès créé.");
			viderFormulaire();
			chargerDonnees();
		} catch (Exception ex) {
			afficherErreur(ex.getMessage());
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
			service.modifierType(idSelectionne, txtLibelle.getText(), txtDescription.getText());
			afficherSucces("Type modifié.");
			chargerDonnees();
		} catch (Exception ex) {
			afficherErreur(ex.getMessage());
		}
	}

	private void actionSupprimer() {
		if (idSelectionne < 0)
			return;
		int rep = JOptionPane.showConfirmDialog(this,
				"Supprimer ce type d'accès ?\n(Impossible s'il est utilisé par des accès)", "Confirmation",
				JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
		if (rep != JOptionPane.YES_OPTION)
			return;
		try {
			String msg = service.supprimerType(idSelectionne);
			if (msg.startsWith("Impossible"))
				afficherErreur(msg);
			else {
				afficherSucces(msg);
				viderFormulaire();
				chargerDonnees();
			}
		} catch (Exception ex) {
			afficherErreur(ex.getMessage());
		}
	}

	private void chargerDonnees() {
		try {
			List<TypeAcces> liste = service.listerTypes();
			modeleTable.setRowCount(0);
			for (TypeAcces t : liste)
				modeleTable.addRow(new Object[] { t.getIdType(), t.getLibelle(), t.getDescription() });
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
		Object desc = modeleTable.getValueAt(ligne, 2);
		txtDescription.setText(desc != null ? (String) desc : "");
		btnModifier.setEnabled(true);
		btnSupprimer.setEnabled(true);
	}

	private void viderFormulaire() {
		idSelectionne = -1;
		txtLibelle.setText("");
		txtDescription.setText("");
		btnModifier.setEnabled(false);
		btnSupprimer.setEnabled(false);
		lblMessage.setText(" ");
		table.clearSelection();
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
