package mainGame;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.KeyStroke;

class MovementControls {
	static void install(JPanel panel, OverworldData model) {
		bind(panel, model, "left", Direction.LEFT, KeyEvent.VK_LEFT, KeyEvent.VK_A);
		bind(panel, model, "right", Direction.RIGHT, KeyEvent.VK_RIGHT, KeyEvent.VK_D);
		bind(panel, model, "up", Direction.UP, KeyEvent.VK_UP, KeyEvent.VK_W);
		bind(panel, model, "down", Direction.DOWN, KeyEvent.VK_DOWN, KeyEvent.VK_S);
	}

	private static void bind(JPanel panel, OverworldData model, String name,
			Direction direction, int arrowKey, int letterKey) {
		panel.getInputMap(JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT)
			.put(KeyStroke.getKeyStroke(arrowKey, 0), name);
		panel.getInputMap(JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT)
			.put(KeyStroke.getKeyStroke(letterKey, 0), name);
		panel.getActionMap().put(name, new AbstractAction() {
			public void actionPerformed(ActionEvent e) {
				model.movePlayer(direction);
			}
		});
	}
}
