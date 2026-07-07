package WhackaMole;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MenuFrame extends JFrame implements ActionListener {

    JButton easyBtn;
    JButton mediumBtn;
    JButton hardBtn;
    JButton exitBtn;

    JLabel background;

    public String getImagePath(String fileName) {
        java.io.File srcPath = new java.io.File("src/Images/" + fileName);
        if(srcPath.exists()) {
            return "src/Images/" + fileName;
        } else {
            return "bin/Images/" + fileName;
        }
    }

    public MenuFrame() {

        // Frame Settings
        setTitle("Whack A Mole");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);


     // ================= BACKGROUND IMAGE =================


        ImageIcon bgImage = new ImageIcon(
        		getImagePath("mole1.jpg"));

        background = new JLabel(bgImage);
        //resizing image
        Image img = bgImage.getImage();

        Image resize = img.getScaledInstance(
                600,
                500,
                Image.SCALE_SMOOTH);

        background = new JLabel(new ImageIcon(resize));

        // Set Layout on Background
        background.setLayout(new BorderLayout());

        // ================= TITLE =================

        JLabel titleLabel = new JLabel("WHACK - A - MOLE");
        
        titleLabel.setHorizontalAlignment(JLabel.CENTER);

        titleLabel.setFont(new Font("Arial", Font.BOLD, 30));

        titleLabel.setForeground(Color.decode("#65041d"));

        background.add(titleLabel, BorderLayout.NORTH);
        

        // ================= BUTTON PANEL =================

        JPanel buttonPanel = new JPanel();

        // Make panel transparent
        buttonPanel.setOpaque(false);

        // 4 Rows and 1 Column
        buttonPanel.setLayout(new GridLayout(4, 1, 15, 15));

        buttonPanel.setBorder(
                BorderFactory.createEmptyBorder(40, 150, 40, 150));

        // Create Buttons
        easyBtn = new JButton("Easy");
        mediumBtn = new JButton("Medium");
        hardBtn = new JButton("Hard");
        exitBtn = new JButton("Exit");

        // Button Font
        Font btnFont = new Font("Arial", Font.BOLD, 27);

        easyBtn.setFont(btnFont);
        mediumBtn.setFont(btnFont);
        hardBtn.setFont(btnFont);
        exitBtn.setFont(btnFont);
        //adding button color
        easyBtn.setBackground(Color.decode("#e3f1d0"));
        mediumBtn.setBackground(Color.decode("#e3f1d0"));
        hardBtn.setBackground(Color.decode("#e3f1d0"));
        exitBtn.setBackground(Color.decode("#e3f1d0"));
        //changing button text color
        easyBtn.setForeground(Color.decode("#65041d"));
        mediumBtn.setForeground(Color.decode("#65041d"));
        hardBtn.setForeground(Color.decode("#65041d"));
        exitBtn.setForeground(Color.decode("#65041d"));
        //adding hand cursor on buttons
        easyBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
       mediumBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
       hardBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        exitBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        //improving buttons
        easyBtn.setFocusPainted(false);
        mediumBtn.setFocusPainted(false);
        hardBtn.setFocusPainted(false);
        exitBtn.setFocusPainted(false);
        // Add Action Listener
        easyBtn.addActionListener(this);
        mediumBtn.addActionListener(this);
        hardBtn.addActionListener(this);
        exitBtn.addActionListener(this);

        // Add Buttons
        buttonPanel.add(easyBtn);
        buttonPanel.add(mediumBtn);
        buttonPanel.add(hardBtn);
        buttonPanel.add(exitBtn);

        // Add Button Panel to Background
        background.add(buttonPanel, BorderLayout.CENTER);

        // Set Background Label as Content Pane
        setContentPane(background);
        setResizable(false);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == easyBtn) {
        	   dispose();
            new gameFrame("Easy");

        }

        else if (e.getSource() == mediumBtn) {
        	   dispose();
        	new gameFrame("Medium");

        }

        else if (e.getSource() == hardBtn) {
        	   dispose();
        	new gameFrame("Hard");

        }

        else if (e.getSource() == exitBtn) {

            System.exit(0);
        }
    }
}