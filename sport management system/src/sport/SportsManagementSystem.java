package sport;


	 

	import javax.swing.*;
	import java.awt.*;
	import java.awt.event.*;
	import java.sql.*;

	public class SportsManagementSystem extends JFrame implements ActionListener {
	    CardLayout card;
	    JPanel mainPanel;

	    JTextField userField, playerNameField, teamNameField, matchTeam1Field, matchTeam2Field, venueField, leagueNameField;
	    JPasswordField passField;
	    JTextArea resultArea;

	    public SportsManagementSystem() {
	        setTitle("Sports Management System");
	        setSize(600, 400);
	        setDefaultCloseOperation(EXIT_ON_CLOSE);
	        setLocationRelativeTo(null);

	        card = new CardLayout();
	        mainPanel = new JPanel(card);

	        // Add all forms
	        mainPanel.add(welcomePage(), "Welcome");
	        mainPanel.add(loginPage(), "Login");
	        mainPanel.add(dashboardPage(), "Dashboard");
	        mainPanel.add(playerForm(), "AddPlayer");
	        mainPanel.add(teamForm(), "AddTeam");
	        mainPanel.add(matchForm(), "CreateMatch");
	        mainPanel.add(viewTableForm(), "ViewTables");
	        mainPanel.add(leagueForm(), "CreateLeague");

	        add(mainPanel);
	        card.show(mainPanel, "Welcome");
	        setVisible(true);
	    }

	    // Welcome Page
	    private JPanel welcomePage() {
	        JPanel panel = new JPanel(new BorderLayout());
	        JLabel label = new JLabel("Welcome to Sports Management System", JLabel.CENTER);
	        label.setFont(new Font("Arial", Font.BOLD, 20));
	        JButton next = new JButton("Go to Login");
	        next.addActionListener(e -> card.show(mainPanel, "Login"));
	        panel.add(label, BorderLayout.CENTER);
	        panel.add(next, BorderLayout.SOUTH);
	        return panel;
	    }

	    // Login Page
	    private JPanel loginPage() {
	        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
	        panel.setBorder(BorderFactory.createEmptyBorder(50, 100, 50, 100));
	        userField = new JTextField();
	        passField = new JPasswordField();
	        JButton login = new JButton("Login");
	        login.addActionListener(this);

	        panel.add(new JLabel("Username:"));
	        panel.add(userField);
	        panel.add(new JLabel("Password:"));
	        panel.add(passField);
	        panel.add(new JLabel());
	        panel.add(login);
	        return panel;
	    }

	    // Dashboard
	    private JPanel dashboardPage() {
	        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
	        panel.setBorder(BorderFactory.createEmptyBorder(30, 100, 30, 100));
	        JLabel title = new JLabel("Sports Dashboard", JLabel.CENTER);
	        title.setFont(new Font("Arial", Font.BOLD, 18));

	        JButton addPlayer = new JButton("Add Player");
	        JButton addTeam = new JButton("Add Team");
	        JButton createMatch = new JButton("Create Match");
	        JButton viewTable = new JButton("View Tables");
	        JButton createLeague = new JButton("Create League");

	        addPlayer.addActionListener(e -> card.show(mainPanel, "AddPlayer"));
	        addTeam.addActionListener(e -> card.show(mainPanel, "AddTeam"));
	        createMatch.addActionListener(e -> card.show(mainPanel, "CreateMatch"));
	        viewTable.addActionListener(e -> card.show(mainPanel, "ViewTables"));
	        createLeague.addActionListener(e -> card.show(mainPanel, "CreateLeague"));

	        panel.add(title);
	        panel.add(addPlayer);
	        panel.add(addTeam);
	        panel.add(createMatch);
	        panel.add(viewTable);
	        panel.add(createLeague);
	        return panel;
	    }

	    // Add Player Form
	    private JPanel playerForm() {
	        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
	        playerNameField = new JTextField();
	        JButton addPlayerButton = new JButton("Add Player");
	        addPlayerButton.addActionListener(e -> {
	            // Add player to database (e.g., using SQL INSERT)
	            JOptionPane.showMessageDialog(this, "Player " + playerNameField.getText() + " added!");
	            card.show(mainPanel, "Dashboard");
	        });
	        JButton back = new JButton("Back");
	        back.addActionListener(e -> card.show(mainPanel, "Dashboard"));

	        panel.setBorder(BorderFactory.createEmptyBorder(40, 100, 40, 100));
	        panel.add(new JLabel("Player Name:"));
	        panel.add(playerNameField);
	        panel.add(addPlayerButton);
	        panel.add(back);
	        return panel;
	    }

	    // Add Team Form
	    private JPanel teamForm() {
	        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
	        teamNameField = new JTextField();
	        JButton addTeamButton = new JButton("Add Team");
	        addTeamButton.addActionListener(e -> {
	            // Add team to database (e.g., using SQL INSERT)
	            JOptionPane.showMessageDialog(this, "Team " + teamNameField.getText() + " added!");
	            card.show(mainPanel, "Dashboard");
	        });
	        JButton back = new JButton("Back");
	        back.addActionListener(e -> card.show(mainPanel, "Dashboard"));

	        panel.setBorder(BorderFactory.createEmptyBorder(40, 100, 40, 100));
	        panel.add(new JLabel("Team Name:"));
	        panel.add(teamNameField);
	        panel.add(addTeamButton);
	        panel.add(back);
	        return panel;
	    }

	    // Create Match Form
	    private JPanel matchForm() {
	        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
	        matchTeam1Field = new JTextField();
	        matchTeam2Field = new JTextField();
	        venueField = new JTextField();
	        JButton createMatchButton = new JButton("Create Match");
	        createMatchButton.addActionListener(e -> {
	            // Create match in database (e.g., using SQL INSERT)
	            JOptionPane.showMessageDialog(this, "Match between " + matchTeam1Field.getText() + " and " + matchTeam2Field.getText() + " created!");
	            card.show(mainPanel, "Dashboard");
	        });
	        JButton back = new JButton("Back");
	        back.addActionListener(e -> card.show(mainPanel, "Dashboard"));

	        panel.setBorder(BorderFactory.createEmptyBorder(40, 100, 40, 100));
	        panel.add(new JLabel("Team 1:"));
	        panel.add(matchTeam1Field);
	        panel.add(new JLabel("Team 2:"));
	        panel.add(matchTeam2Field);
	        panel.add(new JLabel("Venue:"));
	        panel.add(venueField);
	        panel.add(createMatchButton);
	        panel.add(back);
	        return panel;
	    }

	    // View Tables Form
	    private JPanel viewTableForm() {
	        JPanel panel = new JPanel(new BorderLayout());
	        resultArea = new JTextArea("Sample Tables:\n\n1. Team A: 30 points\n2. Team B: 28 points");
	        resultArea.setEditable(false);
	        JButton back = new JButton("Back");
	        back.addActionListener(e -> card.show(mainPanel, "Dashboard"));
	        panel.add(new JScrollPane(resultArea), BorderLayout.CENTER);
	        panel.add(back, BorderLayout.SOUTH);
	        return panel;
	    }

	    // Create League Form
	    private JPanel leagueForm() {
	        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
	        leagueNameField = new JTextField();
	        JButton createLeagueButton = new JButton("Create League");
	        createLeagueButton.addActionListener(e -> {
	            // Create league in database (e.g., using SQL INSERT)
	            JOptionPane.showMessageDialog(this, "League " + leagueNameField.getText() + " created!");
	            card.show(mainPanel, "Dashboard");
	        });
	        JButton back = new JButton("Back");
	        back.addActionListener(e -> card.show(mainPanel, "Dashboard"));

	        panel.setBorder(BorderFactory.createEmptyBorder(40, 100, 40, 100));
	        panel.add(new JLabel("League Name:"));
	        panel.add(leagueNameField);
	        panel.add(createLeagueButton);
	        panel.add(back);
	        return panel;
	    }

	    // Login Action
	    public void actionPerformed(ActionEvent e) {
	        String user = userField.getText();
	        String pass = new String(passField.getPassword());
	        if (user.equals("admin") && pass.equals("123")) {
	            card.show(mainPanel, "Dashboard");
	        } else {
	            JOptionPane.showMessageDialog(this, "Invalid login");
	        }
	    }

	    public static void main(String[] args) {
	        new SportsManagementSystem();
	    }
	} 


