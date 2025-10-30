import java.awt.*;
import java.awt.event.*;

public class MenuInterface extends Frame implements ActionListener {
    CardLayout card;
    Panel mainPanel;
    MenuBar mb;
    Menu pages, edit, help;
    MenuItem loginItem, studentItem;
    Button btnLogin, btnClose;
    TextField txtUser, txtPass;
    Label headerLabel;

    public MenuInterface() {
        // Frame setup
        setTitle("AWT MENU Practice");
        setSize(700, 450);
        setLayout(new BorderLayout());
        setBackground(new Color(230, 240, 245));

        // ===== HEADER BAR =====
        Panel header = new Panel(new BorderLayout());
        header.setBackground(new Color(25, 60, 100));
        header.setPreferredSize(new Dimension(700, 60));

        Label lblTitle = new Label("AWT MENU Practice", Label.LEFT);
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setBackground(new Color(25, 60, 100));
        lblTitle.setAlignment(Label.LEFT);
        lblTitle.setPreferredSize(new Dimension(600, 60));

        // Close button
        btnClose = new Button("X");
        btnClose.setBackground(Color.RED);
        btnClose.setForeground(Color.WHITE);
        btnClose.setFont(new Font("Arial", Font.BOLD, 18));
        btnClose.addActionListener(e -> dispose());

        header.add(lblTitle, BorderLayout.CENTER);
        header.add(btnClose, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // ===== MENU BAR =====
        mb = new MenuBar();
        pages = new Menu("Pages");
        edit = new Menu("Edit");
        help = new Menu("Help");

        loginItem = new MenuItem("login");
        studentItem = new MenuItem("student");

        pages.add(loginItem);
        pages.add(studentItem);

        mb.add(pages);
        mb.add(edit);
        mb.add(help);
        setMenuBar(mb);

        // Menu actions
        loginItem.addActionListener(this);
        studentItem.addActionListener(this);

        // ===== CARD LAYOUT =====
        card = new CardLayout();
        mainPanel = new Panel(card);

        // --- LOGIN PAGE ---
        Panel loginPanel = new Panel(null);
        loginPanel.setBackground(new Color(230, 235, 240));

        headerLabel = new Label("LOGIN PAGE");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 18));
        headerLabel.setBounds(290, 50, 200, 30);
        loginPanel.add(headerLabel);

        Label lblUser = new Label("Username:");
        lblUser.setBounds(180, 120, 100, 25);
        loginPanel.add(lblUser);

        txtUser = new TextField();
        txtUser.setBounds(300, 120, 180, 25);
        loginPanel.add(txtUser);

        Label lblPass = new Label("Password:");
        lblPass.setBounds(180, 160, 100, 25);
        loginPanel.add(lblPass);

        txtPass = new TextField();
        txtPass.setEchoChar('*');
        txtPass.setBounds(300, 160, 180, 25);
        loginPanel.add(txtPass);

        btnLogin = new Button("LOGIN");
        btnLogin.setBackground(new Color(30, 60, 90));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(new Font("Arial", Font.BOLD, 14));
        btnLogin.setBounds(300, 210, 100, 35);
        loginPanel.add(btnLogin);

        // --- STUDENT PAGE ---
        Panel studentPanel = new Panel(null);
        studentPanel.setBackground(new Color(220, 230, 240));

        Label lblStudent = new Label("STUDENT PAGE");
        lblStudent.setFont(new Font("Arial", Font.BOLD, 18));
        lblStudent.setBounds(280, 80, 200, 30);
        studentPanel.add(lblStudent);

        Label info = new Label("Welcome Student!");
        info.setFont(new Font("Arial", Font.PLAIN, 14));
        info.setBounds(300, 130, 200, 25);
        studentPanel.add(info);

        // Add both to card layout
        mainPanel.add(loginPanel, "Login");
        mainPanel.add(studentPanel, "Student");

        add(mainPanel, BorderLayout.CENTER);

        // ===== WINDOW CLOSE HANDLER =====
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    // ===== MENU ACTIONS =====
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginItem) {
            card.show(mainPanel, "Login");
        } else if (e.getSource() == studentItem) {
            card.show(mainPanel, "Student");
        }
    }

    // ===== MAIN ENTRY POINT =====
    public static void main(String[] args) {
        new MenuInterface();
    }
}
