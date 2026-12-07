package teamwork_project_wireframe;

import java.awt.BasicStroke;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;

import javax.swing.JPanel;

public class MapDrawingPanel extends JPanel {
	
	//===Fields===
	ArrayList<Node> path; 
	
	//=====Constructor=======
	public MapDrawingPanel(ArrayList<Node> path) {
		this.path = path;
		setOpaque(false);
		repaint();
	}
	
	//============Drawing Part=============
	@Override
	protected void paintComponent(Graphics g) {
		
		//draw the original method
		super.paintComponent(g);
		
		//set the thickness to 5
		Graphics2D g2 = (Graphics2D) g;
		g2.setStroke(new BasicStroke(5));
		
		//draw the path
		for (int i = 0; i < path.size() - 1; i++) {
			int x1 = path.get(i).x;
			int y1 = path.get(i).y;
			int x2 = path.get(i + 1).x;
			int y2 = path.get(i + 1).y;
			g2.drawLine(x1, y1, x2, y2);
		}
	}

}
