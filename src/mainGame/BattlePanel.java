package mainGame;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import gameEntities.Enemy;

public class BattlePanel extends JPanel {
	private OverworldData model;
	private Enemy enemy;
	private JLabel enemyDisplay;
	private JTextArea battleLog;
	private JButton magicButton;

	public BattlePanel(OverworldData model) {
		this.model = model;
		this.setLayout(new BorderLayout());
		enemyDisplay = new JLabel("", JLabel.CENTER);
		this.add(enemyDisplay, BorderLayout.NORTH);

		battleLog = new JTextArea();
		battleLog.setEditable(false);
		battleLog.setLineWrap(true);
		battleLog.setWrapStyleWord(true);
		this.add(new JScrollPane(battleLog), BorderLayout.CENTER);

		JPanel buttons = new JPanel(new FlowLayout());
		JButton attackButton = new JButton("Attack");
		attackButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				model.attackEnemy(false);
			}
		});
		magicButton = new JButton("Magic Attack (3 MP)");
		magicButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				model.attackEnemy(true);
			}
		});
		buttons.add(attackButton);
		buttons.add(magicButton);
		this.add(buttons, BorderLayout.SOUTH);
	}

	public void startBattle(Enemy enemy) {
		this.enemy = enemy;
		battleLog.setText("A " + enemy.getName() + " blocks your path!\n");
		updateBattle();
	}

	public void addMessage(String message) {
		battleLog.append(message + "\n");
		battleLog.setCaretPosition(battleLog.getDocument().getLength());
	}

	public void updateBattle() {
		enemyDisplay.setText(enemy.getName() + " HP: " + enemy.getHp()
				+ "     " + model.getHero().getName() + " HP: " + model.getHero().getHp()
				+ "     MP: " + model.getHero().getMp());
		magicButton.setEnabled(model.getHero().getMp() >= 3);
	}
}
