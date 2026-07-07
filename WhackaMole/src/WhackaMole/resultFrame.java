package WhackaMole;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class resultFrame implements ActionListener, MouseListener{
	//GUI Components
	JFrame frame;
	JButton Bhome;
	JButton Brestart;
	JButton Bnext;
	//variables
	String level; 
	int score; 
	
	public String getImagePath(String fileName) {
	    java.io.File srcPath = new java.io.File("src/Images/" + fileName);
	    if(srcPath.exists()) {
	        return "src/Images/" + fileName;
	    } else {
	        return "bin/Images/" + fileName;
	    }
	}
	
	//function for styling labels
		public static void styleLabel(JLabel label) {
		    label.setForeground(Color.decode("#93E334"));
		    label.setFont(new Font("Arial", Font.BOLD, 80));
		}
		//Function for removing button background
		public static void RmvButBg(JButton b){
			b.setBorderPainted(false);
			b.setContentAreaFilled(false);
			b.setFocusPainted(false);
			b.setCursor(new Cursor(Cursor.HAND_CURSOR));
			
		}
		//Constructor
    resultFrame(String level,int score){
	this.level=level;
	this.score=score;
	//ImageIcons
	ImageIcon home=new ImageIcon(getImagePath("back.png"));
	ImageIcon restart=new ImageIcon(getImagePath("restart.jpg"));
	ImageIcon next=new ImageIcon(getImagePath("next.jpg"));
	
	//resize image
	Image img1=home.getImage();
	Image img2=restart.getImage();
	Image img3=next.getImage();
	Image res1=img1.getScaledInstance(80, 80, Image.SCALE_SMOOTH);//res= Resize
	Image res2=img2.getScaledInstance(50, 50, Image.SCALE_SMOOTH);
	Image res3=img3.getScaledInstance(60, 60, Image.SCALE_SMOOTH);
	ImageIcon homeRes=new ImageIcon(res1);//resized images
	ImageIcon restartRes=new ImageIcon(res2);
	ImageIcon nextRes=new ImageIcon(res3);
	//frame
	 frame=new JFrame("Result");
	frame.setSize(600,700);
	// top panel
	JPanel top=new JPanel();
	top.setLayout(new BoxLayout(top,BoxLayout.Y_AXIS));
	//labels
	JLabel Level=new JLabel("Level "+level);
	JLabel scoreHead=new JLabel("Score");
	JLabel Score=new JLabel(""+score);
	// formatting labels
	styleLabel(Level);
	styleLabel(scoreHead);
	styleLabel(Score);
	// Alligning Labels
	Level.setAlignmentX(Component.CENTER_ALIGNMENT);
	scoreHead.setAlignmentX(Component.CENTER_ALIGNMENT);
	Score.setAlignmentX(Component.CENTER_ALIGNMENT);
	//adding components to top panel
	top.add(Box.createVerticalStrut(40));//add space btw labels
    top.add(Level);
    top.add(Box.createVerticalStrut(40));
    top.add(scoreHead);
    top.add(Box.createVerticalStrut(70));
    top.add(Score);
    top.setBackground(Color.decode("#1AC786"));
	//bottom panel
	JPanel bottom =new JPanel(new FlowLayout(FlowLayout.CENTER,40,40));
	// initializing buttons
     Bhome=new JButton(homeRes);
     Brestart=new JButton(restartRes);
     Bnext=new JButton(nextRes);
     //Setting buttons size
    Bhome.setPreferredSize(new Dimension(80,80));
    Brestart.setPreferredSize(new Dimension(60,60));
    Bnext.setPreferredSize(new Dimension(60,60));
    //removing button background
    RmvButBg(Bhome);
    RmvButBg(Brestart);
    RmvButBg(Bnext);
    //Adding listeners to buttons
    Bhome.addActionListener(this);
    Bhome.addMouseListener(this);
    Brestart.addActionListener(this);
    Brestart.addMouseListener(this);
    Bnext.addActionListener(this);
    Bnext.addMouseListener(this);
    //adding buttons in panel
    bottom.add(Bhome);
    bottom.add(Brestart);
    bottom.add(Bnext);
    bottom.add(Box.createVerticalStrut(30));//add vertical space
    bottom.setBackground(Color.decode("#1AC786"));
    //frame settings
    frame.setLayout(new BorderLayout());
	frame.add(top,BorderLayout.CENTER);
	frame.add(bottom,BorderLayout.SOUTH);
	frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	frame.setLocationRelativeTo(null);
	frame.setResizable(false);
	frame.setVisible(true);
	}
//Action Event
public void actionPerformed(ActionEvent e) {
	if(e.getSource()==Bhome) {
		System.out.print("button clicked");
		frame.dispose();
		new MenuFrame();
	}
	else if(e.getSource()==Brestart) {
		System.out.print("button clicked");
		 frame.dispose();
		new gameFrame(level);
	}
	else if(e.getSource()==Bnext) {
	System.out.print("button clicked");
	 frame.dispose();
	if(level.equals("Easy"))
	{
	new gameFrame("Medium");
	}
	
	else if(level.equals("Medium")) 
	{
		new gameFrame("Hard");
	}
	else
	{
		new gameFrame("Easy");
	}
}
}
//Mouse Entered  Event
public void mouseEntered(MouseEvent e) {
	if(e.getSource()==Bhome) {
		ImageIcon home = new ImageIcon(getImagePath("back.png"));

		Image img = home.getImage();
		Image resize = img.getScaledInstance(90, 90, Image.SCALE_SMOOTH);

		Bhome.setIcon(new ImageIcon(resize));
		
	}
	else if(e.getSource()==Brestart) {
		ImageIcon restart=new ImageIcon(getImagePath("restart.jpg"));
		Image img=restart.getImage();
		Image resize=img.getScaledInstance(60, 60, Image.SCALE_SMOOTH);
		Brestart.setIcon(new ImageIcon(resize));
	}
	else if(e.getSource()==Bnext) {
		ImageIcon next=new ImageIcon(getImagePath("next.jpg"));
		Image img=next.getImage();
		Image resize=img.getScaledInstance(70, 70, Image.SCALE_SMOOTH);
		Bnext.setIcon(new ImageIcon(resize));
	}
}
//Mouse Exited Event
public void mouseExited(MouseEvent e) {
	if(e.getSource() == Bhome) {
		ImageIcon home = new ImageIcon(getImagePath("back.png"));

		Image img = home.getImage();
		Image resize = img.getScaledInstance(80, 80, Image.SCALE_SMOOTH);

		Bhome.setIcon(new ImageIcon(resize));
		
	}
	else if(e.getSource()==Brestart) {
		ImageIcon restart=new ImageIcon(getImagePath("restart.jpg"));
		Image img=restart.getImage();
		Image resize=img.getScaledInstance(50, 50, Image.SCALE_SMOOTH);
		Brestart.setIcon(new ImageIcon(resize));
	}
	else if(e.getSource()==Bnext) {
		ImageIcon next=new ImageIcon(getImagePath("next.jpg"));
		Image img=next.getImage();
		Image resize=img.getScaledInstance(60, 60, Image.SCALE_SMOOTH);
		Bnext.setIcon(new ImageIcon(resize));
	}
	
}

@Override
public void mouseClicked(MouseEvent e) {
	// TODO Auto-generated method stub
	
}
@Override
public void mousePressed(MouseEvent e) {
	// TODO Auto-generated method stub
	
}
@Override
public void mouseReleased(MouseEvent e) {
	// TODO Auto-generated method stub
	
}


}
