package mainGame;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.CardLayout;
import java.awt.Graphics;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import gameEntities.Enemy;
import gameEntities.GameEntity;

public class GamePanel extends JPanel {  
		private JLabel nameDisplay;
		private JLabel hpDisplay;  
	    private JLabel mpDisplay;  
	    private JLabel expDisplay;  
	    private JLabel levelDisplay;  

	    private OverworldData model;
	    private CardLayout cardLayout;
	    private JPanel statsPanel;
	    private JPanel overworldAndBattlePanel;
	    private BattlePanel battlePanel;

	    public GamePanel(OverworldData d) {
	    	model = d;
	    	this.setFocusable(true);
		MovementControls.install(this, model);

		    nameDisplay = new JLabel("***Hero: " + model.getHero().getName() + "***");
	    	hpDisplay = new JLabel("Health Points: " + model.getHero().getHp());
	    	mpDisplay = new JLabel("Magic Points: " + model.getHero().getMp());
	    	expDisplay = new JLabel("Experience Points: " + model.getHero().getExperiencePoints());
	    	levelDisplay = new JLabel("Level: " + model.getHero().getLevel());

	    	this.setLayout(new BorderLayout());
	    	statsPanel = new JPanel();
	    	statsPanel.add(nameDisplay);
	    	statsPanel.add(hpDisplay);
	    	statsPanel.add(mpDisplay);
	    	statsPanel.add(expDisplay);
	    	statsPanel.add(levelDisplay);
	        this.add(statsPanel, BorderLayout.NORTH);
	        model.registerView(this);

	        OverworldPanel overworldPanel = new OverworldPanel();  
	        battlePanel = new BattlePanel(model);
	        overworldAndBattlePanel = new JPanel();

	        cardLayout = new CardLayout();
	        overworldAndBattlePanel.setLayout(cardLayout);
	        overworldAndBattlePanel.add(overworldPanel, "MapScreen");	
	        overworldAndBattlePanel.add(battlePanel, "BattleScreen");
	    	cardLayout.show(overworldAndBattlePanel, "MapScreen");
	        this.add(overworldAndBattlePanel, BorderLayout.CENTER);

	    }

	    private class OverworldPanel extends JPanel {

	        public void paintComponent(Graphics g) {
	            super.paintComponent(g);
	        	int rows = model.getNumRowsInGameWorld();
	        	int cols = model.getNumColsInGameWorld();
	        	int widthOfEachSquare = getWidth() / cols;
	        	int heightOfEachSquare = getHeight() / rows;

	        	GameEntity[][] entities = model.getGameEntities();
	            for (int i = 0; i < rows; i++) {
	                for (int j = 0; j < cols; j++) {
	                	g.setColor(Color.GREEN);
	                    g.fillRect(j*widthOfEachSquare, i*heightOfEachSquare, widthOfEachSquare, heightOfEachSquare);
	                	g.setColor(Color.BLACK);
	                	g.drawRect(j*widthOfEachSquare, i*heightOfEachSquare, widthOfEachSquare, heightOfEachSquare);	                	

	                	g.drawImage(entities[i][j].getImage(),j*widthOfEachSquare, i*heightOfEachSquare, widthOfEachSquare, heightOfEachSquare, null);
	                }
	            }
	        }
	    }

	    public JLabel getNameDisplay() {
			return nameDisplay;
		}

		public void setNameDisplay(JLabel nameDisplay) {
			this.nameDisplay = nameDisplay;
		}

		public void updateStatsPanel() {
			hpDisplay.setText("Health Points: " + model.getHero().getHp());
			mpDisplay.setText("Magic Points: " + model.getHero().getMp());
		    expDisplay.setText("Experience Points: " + model.getHero().getExperiencePoints());
		    levelDisplay.setText("Level: " + model.getHero().getLevel());
		}

		public void showBattle(Enemy enemy) {
			battlePanel.startBattle(enemy);
			cardLayout.show(overworldAndBattlePanel, "BattleScreen");
		}

		public void addBattleMessage(String message) {
			battlePanel.addMessage(message);
		}

		public void updateBattle() {
			battlePanel.updateBattle();
		}

		public void showMap() {
			cardLayout.show(overworldAndBattlePanel, "MapScreen");
			repaint();
		}

		public void showBattleVictory(String message) {
			showMap();
			JOptionPane.showMessageDialog(this, message);
			requestFocusInWindow();
		}

		public void showEnding(String message) {
			showMap();
			JOptionPane.showMessageDialog(this, message);
		}

}
