import java.awt.*;
import java.awt.event.*;

public class MyShapesAWT extends Frame {

    public MyShapesAWT() {
        // Set window title and size
        setTitle("My shapes");
        setSize(400, 400);
        setLayout(null);
        setBackground(Color.white);

        // --- Header Panel ---
        Panel header = new Panel();
        header.setBackground(Color.white);
        header.setBounds(50, 50, 300, 40);
        header.setLayout(null);
        header.setBackground(Color.white);
        header.setForeground(new Color(153, 76, 0));
        add(header);

        // Header border
        header.setBackground(Color.white);

        // Label "My shapes"
        Label titleLabel = new Label("My shapes");
        titleLabel.setBounds(10, 8, 200, 25);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(Color.black);
        header.add(titleLabel);

        // --- Close Button ---
        Button closeButton = new Button("X");
        closeButton.setBounds(260, 5, 30, 30);
        closeButton.setBackground(Color.red);
        closeButton.setForeground(Color.white);
        closeButton.setFont(new Font("Arial", Font.BOLD, 16));
        header.add(closeButton);

        // Close button functionality
        closeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        // Window close behavior
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
            }
        });

        setVisible(true);
    }

    public void paint(Graphics g) {
        // Draw outer border
        g.setColor(new Color(153, 76, 0)); // brown border
        g.drawRect(50, 90, 300, 250);

        // Draw smiley face
        g.drawOval(150, 150, 100, 100); // face outline

        // Eyes
        g.setColor(new Color(153, 76, 0));
        g.fillOval(175, 180, 20, 20);
        g.fillOval(205, 180, 20, 20);

        // Smile (arc)
        g.drawArc(175, 205, 50, 30, 180, 180);
    }

    public static void main(String[] args) {
        new MyShapesAWT();
    }
}
