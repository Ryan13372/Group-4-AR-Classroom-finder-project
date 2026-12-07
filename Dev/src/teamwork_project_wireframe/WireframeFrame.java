package teamwork_project_wireframe;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.HashMap;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

public class WireframeFrame extends JFrame implements FocusListener, ActionListener, MouseListener {
	
	//================Constants==================
	private static final String[] ALLOWED_ROOMS = {"4000", "4005", "4010", "4015",
			"4020", "4025", "4030", "4040", "4045", "4050", "4055", "4060", "4070", "4075",
			"4085", "4090", "4095", "4100", "4205", "4210", "4215", "4500", "4505", "4510",
			"4515", "4520"};
	private static final HashMap<String, String> DESCRIPTIONS = generateDescriptions();
	private static final ArrayList<Node> NODES = generateNodes();
	
	//==================Fields====================
	//----------------Home Content--------------------
	private JPanel homeContentPanel;
	private JPanel topPanel;
	private JPanel bottomPanel;
	private JPanel searchBarPanel;
	private JTextField searchBar;
	private JButton searchButton;
	private JComboBox<String> buildingSearch;
	private JPanel searchResultsPanel;
	private JScrollPane searchResultsScroll;
	private JLabel resultsLabel;
	
	//----------------Map Content--------------------
	private JPanel mapContentPanel;
	private JLabel map;
	private JButton backButton;
	private MapDrawingPanel mapDrawingPanel;
	private JPanel mapTopPanel;
	private JPanel mapBottomPanel;
	
	//==================Main=======================
	public static void main(String[] args) {
		new WireframeFrame();
	}
	
	//================Constructor====================
	public WireframeFrame() {
		
		//set up the search button
		searchButton = new JButton("Search");
		searchButton.addActionListener(this);
		searchButton.setBounds(410, 10, 75, 80);
		searchButton.setBackground(Color.white);
		
		//set up the search bar
		searchBar = new JTextField();
		searchBar.setBounds(60, 10, 350, 80);
		searchBar.setText("Enter a room number (you may use '-' for unknown numbers)");
		searchBar.addFocusListener(this);
		
		//set up the building search menu
		buildingSearch = new JComboBox<String>();
		buildingSearch.setBackground(Color.white);
		buildingSearch.setBounds(10, 10, 50, 80);
		buildingSearch.addItem("MK");
		
		//set up the search panel
		searchBarPanel = new JPanel();
		searchBarPanel.setBackground(Color.white);
		searchBarPanel.setLayout(null);
		searchBarPanel.setBounds(0, 50, 500, 100);
		
		//add the search related components to the panel
		searchBarPanel.add(searchBar);
		searchBarPanel.add(searchButton);
		searchBarPanel.add(buildingSearch);
		
		//set up the bottom panel
		bottomPanel = new JPanel();
		bottomPanel.setBackground(Color.red);
		bottomPanel.setBounds(0, 730, 500, 50);
		
		//set up the top panel
		topPanel = new JPanel();
		topPanel.setBackground(Color.red);
		topPanel.setBounds(0, 0, 500, 50);
		
		//set up the results label
		resultsLabel = new JLabel("Results:");
		resultsLabel.setBackground(Color.white);
		resultsLabel.setBounds(0, 0, 50, 25);
		
		//set up the search results panel
		searchResultsPanel = new JPanel();
		searchResultsPanel.setLayout(null);
		searchResultsPanel.setBounds(0, 0, 500, 580);
		searchResultsPanel.setBackground(Color.white);
		
		//set up the scrolling
		searchResultsScroll = new JScrollPane(searchResultsPanel);
		searchResultsScroll.setBounds(0, 150, 500, 580);
		searchResultsScroll.setBackground(Color.white);
		searchResultsScroll.getVerticalScrollBar().setUnitIncrement(16);
		
		//set up the content panel
		homeContentPanel = new JPanel();
		homeContentPanel.setBackground(Color.white);
		homeContentPanel.setLayout(null);
		homeContentPanel.setBounds(0, 0, 500, 800);
		
		//add the content to the panel
		homeContentPanel.add(topPanel);
		homeContentPanel.add(bottomPanel);
		homeContentPanel.add(searchBarPanel);
		homeContentPanel.add(searchResultsScroll);
		
		//set up the map bottom panel
		mapBottomPanel = new JPanel();
		mapBottomPanel.setBackground(Color.red);
		mapBottomPanel.setBounds(0, 730, 500, 50);
		
		//set up the map top panel
		mapTopPanel = new JPanel();
		mapTopPanel.setBackground(Color.red);
		mapTopPanel.setBounds(0, 0, 500, 50);
		
		//set up the back button
		backButton = new JButton("Back To Home");
		backButton.addActionListener(this);
		backButton.setActionCommand("backToHome");
		backButton.setBackground(Color.white);
		backButton.setBounds(0, 50, 200, 50);
		
		//set up the map
		Image image = (new ImageIcon("img/yorku4thFloorMap.png")).getImage();
		map = new JLabel(new ImageIcon(image.getScaledInstance(500, 300, Image.SCALE_SMOOTH)));
		map.setBounds(0, 250, 500, 300);
		map.addMouseListener(this);
		
		//set up the map content panel
		mapContentPanel = new JPanel();
		mapContentPanel.setLayout(null);
		mapContentPanel.setBackground(Color.white);
		mapContentPanel.setBounds(0, 0, 500, 800);
		
		//add the content to the content panel
		mapContentPanel.add(mapTopPanel);
		mapContentPanel.add(mapBottomPanel);
		mapContentPanel.add(map);
		mapContentPanel.add(backButton);
		
		//set up the frame
		add(homeContentPanel);
		setSize(500, 800);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setTitle("Classroom Finder");
		setLayout(null);
		setResizable(false);
		setVisible(true);
		searchButton.requestFocus();
	}

	//===================Focus Listener====================
	@Override
	public void focusGained(FocusEvent e) {
		if (e.getSource() == searchBar && 
				searchBar.getText().equals("Enter a room number (you may use '-' for unknown numbers)"))
			searchBar.setText("");
	}

	@Override
	public void focusLost(FocusEvent e) {
		if (e.getSource() == searchBar && searchBar.getText().equals(""))
			searchBar.setText("Enter a room number (you may use '-' for unknown numbers)");
	}

	//===================Action Listener======================
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == searchButton)
			search();
		else if (e.getActionCommand().equals("goToMap")) {
			JButton origin = (JButton) e.getSource();
			remove(homeContentPanel);
			String roomNum = origin.getText().charAt(0) + "" + origin.getText().charAt(1) +
							origin.getText().charAt(2) + origin.getText().charAt(3);
			ArrayList<Node> path = NODES.get(0).pathTo(
								NODES.get(indexOfId(NODES, Integer.parseInt(roomNum))),
								new ArrayList<Node>());
			if (mapDrawingPanel != null)
				mapContentPanel.remove(mapDrawingPanel);
			mapDrawingPanel = new MapDrawingPanel(path);
			mapDrawingPanel.setBounds(0, 250, 500, 300);
			
			mapContentPanel.add(mapDrawingPanel);
			mapContentPanel.setComponentZOrder(mapDrawingPanel, 0);
			
			
			add(mapContentPanel);
			
			repaint();
			revalidate();
		} else if (e.getActionCommand().equals("backToHome")) {
			remove(mapContentPanel);
			add(homeContentPanel);
			repaint();
			revalidate();
		}
		
	}
	

	private void search() {
		
		//validate the input
		if (isIntegerInRange(searchBar.getText())) {
			searchResultsPanel.removeAll();
			ArrayList<String> matches = new ArrayList<String>();
			for (String s : ALLOWED_ROOMS) {
				matches.add(s);
			}
			
			//check the input for matches
			for (int i = 0; i < searchBar.getText().length(); i++) {
				char c = searchBar.getText().charAt(i);
				matches = checkIndices(c, i, matches);
				
			}
			
			//if the room could not be found
			if (matches.isEmpty())
				JOptionPane.showMessageDialog(this, "Room could not be found. Please use '-' for unknown numbers",
						"Could Not Find Room", JOptionPane.ERROR_MESSAGE);
			
			//add the results 
			searchResultsPanel.add(resultsLabel);
			for (int i = 0; i < matches.size(); i++) {
				String s = matches.get(i) + ": " + DESCRIPTIONS.get(matches.get(i));
				JButton button = new JButton(s);
				button.setBackground(Color.white);
				button.setBounds(0, 25 + i * 50, 500, 50);
				button.setActionCommand("goToMap");
				button.addActionListener(this);
				searchResultsPanel.add(button);
				
			}
			
			//update the screen
			searchResultsPanel.setPreferredSize(new Dimension(480, 25 + 50 * matches.size()));
			revalidate();
			repaint();
		} else
			JOptionPane.showMessageDialog(this, "Room could not be found. Please use '-' for unknown numbers",
					"Could Not Find Room", JOptionPane.ERROR_MESSAGE);
	}

	private ArrayList<String> checkIndices(char c, int i, ArrayList<String> matches) {
		
		//check if the room matches
		for (int j = 0; j < ALLOWED_ROOMS.length; j++) {
			if (c == '-') {
				continue;
			} else if (ALLOWED_ROOMS[j].charAt(i) != c) {
				matches.remove(ALLOWED_ROOMS[j]);
			}
		}
		return matches;
	}

	private boolean isIntegerInRange(String text) {
		
		//validate input
		for (char c : text.toCharArray()) {
			if (!Character.isDigit(c) && c != '-') {
				return false;
			}
		}
		return true;
	}
	
	public static HashMap<String, String> generateDescriptions() {
		HashMap<String, String> m = new HashMap<String, String>();
		for (String s : ALLOWED_ROOMS) {
			int repr = Integer.parseInt(s);
			if (repr >= 4500 && repr < 4600) {
				m.put(s, "Washroom");
			} else if (repr == 4070 || repr == 4075) {
				m.put(s, "Lecture Hall");
			} else if (repr >= 4000 && repr <= 4030) {
				m.put(s, "Computer Lab");
			} else if ((repr >= 4040 && repr <= 4060) || (repr >= 4085 && repr <= 4100)) {
				m.put(s, "Classroom");
			} else if (repr == 4210) {
				m.put(s, "Electrical Room");
			} else if (repr == 4215 || repr == 4205) {
				m.put(s, "Custodial Room");
			} else {
				m.put(s, "");
			}
		}
		return m;
	}
	
	public static ArrayList<Node> generateNodes() {
		int[][] coordsAndId = {{189, 124, 0},
								{192, 81, 4044},
								{196, 59, 4045},
								{165, 83, 4039},
								{166, 57, 4040},
								{100, 82, 4029},
								{102, 116, 4030},
								{86, 84, 4024},
								{84, 57, 4025},
								{86, 97, 4019},
								{62, 103, 4020},
								{87, 128, 4014},
								{52, 139, 4015},
								{87, 145, 4009},
								{88, 177, 4010},
								{102, 144, 4028},
								{121, 147, 4509},
								{121, 125, 4510},
								{135, 144, 4004},
								{136, 168, 4005},
								{148, 145, 4504},
								{144, 126, 4505},
								{156, 145, 4499},
								{161, 124, 4500},
								{170, 145, 4204},
								{169, 117, 4205},
								{189, 148, 3999},
								{185, 170, 4000},
								{225, 148, 4099},
								{223, 169, 4100},
								{258, 148, 4094},
								{256, 169, 4095},
								{276, 145, 4084},
								{277, 125, 4085},
								{288, 149, 4089},
								{290, 173, 4090},
								{306, 145, 4519},
								{301, 126, 4520},
								{322, 236, 4076},
								{364, 231, 4074},
								{393, 243, 4075},
								{392, 169, 4069},
								{426, 171, 4070},
								{368, 86, 4066},
								{318, 81, 4059},
								{307, 61, 4060},
								{300, 83, 4514},
								{303, 104, 4515},
								{271, 83, 4054},
								{268, 58, 4055},
								{238, 80, 4049},
								{233, 61, 4050},
								{235, 99, 4215},
								{211, 84, 4209},
								{216, 103, 4210},
								{338, 84, 4061},
								{336, 147, 4062},
								{254, 84, 4051},
								{257, 143, 4052}};
		int[][] neighbourId = {{4044, 3999},
								{4045, 0, 4039, 4209},
								{4044},
								{4044, 4029, 4040},
								{4039},
								{4039, 4024, 4030},
								{4029, 4028},
								{4025, 4019, 4029},
								{4024},
								{4020, 4024, 4014},
								{4019},
								{4015, 4019, 4009},
								{4014},
								{4010, 4014, 4028},
								{4009},
								{4009, 4030, 4509},
								{4510, 4028, 4004},
								{4509},
								{4005, 4509, 4504},
								{4004},
								{4505, 4004, 4499},
								{4504},
								{4500, 4504, 4204},
								{4499},
								{4205, 4499, 3999},
								{4204},
								{4000, 0, 4204, 4099},
								{3999}, 
								{4100, 3999, 4094},
								{4099},
								{4095, 4099, 4052, 4084},
								{4094},
								{4085, 4094, 4089},
								{4084},
								{4090, 4084, 4519},
								{4089},
								{4520, 4089, 4062, 4076},
								{4519},
								{4519, 4074},
								{4076, 4075, 4069},
								{4074},
								{4070, 4074, 4066},
								{4069},
								{4069, 4061},
								{4060, 4061, 4514},
								{4059},
								{4515, 4059, 4054},
								{4514},
								{4055, 4514, 4051},
								{4054},
								{4050, 4051, 4215, 4209},
								{4049},
								{4049},
								{4210, 4049, 4044},
								{4209},
								{4066, 4062, 4059},
								{4061, 4519},
								{4054, 4049, 4052},
								{4051, 4094}};
		ArrayList<Node> nodes = new ArrayList<Node>();
		
		for (int[] coord : coordsAndId) {
			nodes.add(new Node(coord[0], coord[1], coord[2]));
		}
		
		for (int i = 0; i < nodes.size(); i++) {
			for (int id : neighbourId[i]) {
				nodes.get(i).neighbours.add(nodes.get(indexOfId(nodes, id)));
			}
		}
		
		return nodes;
	}
	
	private static int indexOfId(ArrayList<Node> nodes, int id) {
		for (int i = 0; i < nodes.size(); i++) {
			if (nodes.get(i).id == id )
				return i;
		}
		return -1;
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		
		System.out.println(e.getPoint());
		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	

}
