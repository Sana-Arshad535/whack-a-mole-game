package WhackaMole;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class gameFrame implements ActionListener,MouseListener {
  //GUI Components
  JFrame frame;
  JPanel topPanel;
  JPanel centerPanel;
  JButton pause;
  JLabel timer;
  JLabel Score;
  //Variables
  gameController controller;
  Mole[][] moles;
  int timeLeft=0;

  boolean waveRunning = false;
  
  String level;
  
  public String getImagePath(String fileName) {
      java.io.File srcPath = new java.io.File("src/Images/" + fileName);
      if(srcPath.exists()) {
          return "src/Images/" + fileName;
      } else {
          return "bin/Images/" + fileName;
      }
  }
  
  //timers
  Timer gameTimer;
  Timer moleTimer;
  Timer spawnTimer;
  //---------------initialize frame---------------------------------
  public void initializeFrame() {
    //frame
        frame=new JFrame("Level "+ level);
        frame.setLayout(new BorderLayout());
        frame.setSize(1000,800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
  }
  //------------------create top panel-----------------------------------
  public void createTopPanel() {
    //resize pause button image
    ImageIcon pauseImg=new ImageIcon(getImagePath("pause.png"));
    Image img=pauseImg.getImage();
    Image resize=img.getScaledInstance(50, 50, Image.SCALE_SMOOTH);
    
    //topPanel settings
    topPanel=new JPanel(new FlowLayout(FlowLayout.CENTER,250,30));
    topPanel.setBackground(Color.decode("#1AC786"));
    //pause button
    pause=new JButton();
    pause.setPreferredSize(new Dimension(60,60));
    pause.setIcon(new ImageIcon(resize));
    pause.addActionListener(this);
    pause.addMouseListener(this);
    rmvBg(pause);
    // Timer Label
    timer=new JLabel(String.format("00:%02d",timeLeft));
    //Score label
    Score =new JLabel(""+controller.getScore());
    //Styling labels by passing to function
    styleLbl(timer);
    styleLbl(Score);
    //adding components to topPanel
    topPanel.add(pause);
    topPanel.add(timer);
    topPanel.add(Score);
    frame.add(topPanel,BorderLayout.NORTH);
  }
  // -----------------------------create center panel------------------------
  public void createGrid() {
    //Center panel settings
        centerPanel=new JPanel(new GridLayout(3,3));
        centerPanel.setBackground(Color.decode("#1AC786"));
    //Mole grid creation
        
        moles=new Mole[3][3];
        for(int i=0;i<3;i++)
        for(int j=0;j<3;j++) {
          moles[i][j]=new Mole(i,j);
           moles[i][j].addActionListener(this);
           centerPanel.add(moles[i][j]);
        }
        frame.add(centerPanel,BorderLayout.CENTER);
  }
  //----------------------------initialize game logic----------------------------
  public void initializeGameLogic() {
    //Logic
    controller=new gameController();
    controller.setLevel(level);
    timeLeft=controller.getGameTime();
    
  }
  //---------------------------------start timers-----------------------------
  public void startTimers() {
    // game Timer
    gameTimer=new Timer(1000,new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        timeLeft--;
        timer.setText(String.format("00:%02d",timeLeft));
        if(timeLeft<=0) {
          gameTimer.stop();
          moleTimer.stop();
          timer.setText("TIME UP!");
          Timer resultDelay=new Timer(750,new ActionListener() {
            public void actionPerformed(ActionEvent e) {
              frame.dispose();
              new resultFrame(level,controller.getScore());
            }
          });
          resultDelay.setRepeats(false);
          resultDelay.start();
        }
      }
    });
    // Mole timer
    moleTimer=new Timer(controller.getMoleSpeed(),new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        ShowRandomMole();
      }
    });
    //starting timers
    gameTimer.start();
    moleTimer.start();    
    
  }
  //-------show random moles according to levels----------------------
  public void ShowRandomMole() {
    // prevent overlapping waves
    if(waveRunning) return;
    waveRunning = true;
    
    // Disable all mole buttons during transition
    for(int i=0;i<3;i++) {
      for(int j=0;j<3;j++) {
        moles[i][j].setEnabled(false);
      }
    }
    
    //hide all moles and reset background color
    for(int i=0;i<3;i++) {
      for(int j=0;j<3;j++) {
        if(moles[i][j].isMole())
        {
          moles[i][j].hideMole();
        }
        // Reset background to default
        moles[i][j].setBackground(Color.decode("#e3f1d0"));
        moles[i][j].setOpaque(true);
      }
    }
    // get mole count according to level
    int moleCount=controller.getMoleCount();
    
    // collect available positions first to avoid getting stuck
    java.util.List<int[]> availablePositions = new java.util.ArrayList<>();
    for(int i=0;i<3;i++) {
      for(int j=0;j<3;j++) {
        availablePositions.add(new int[]{i, j});
      }
    }
    java.util.Collections.shuffle(availablePositions);
    
    final int[] shown = {0};
    
    // timer to show consecutive moles with a minor delay
    spawnTimer=new Timer(controller.getSpawnDelay(),new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        if(shown[0] < moleCount && shown[0] < availablePositions.size()) {
          int[] pos = availablePositions.get(shown[0]);
          int row = pos[0];
          int col = pos[1];
          moles[row][col].showMole();
          shown[0]++;
        }
        // if required moles are shown at a time, timer should be stopped
        if(shown[0]>=moleCount) 
        {
          ((Timer)e.getSource()).stop();
          // Re-enable all mole buttons
          for(int i=0;i<3;i++) {
            for(int j=0;j<3;j++) {
              moles[i][j].setEnabled(true);
            }
          }
          waveRunning=false;
        }
      }
    });
    spawnTimer.start();
  }
    
  //--------------------------GUI Handling-------------------------------------
  //Function for removing button background
  public void rmvBg(JButton b) {
    b.setBorderPainted(false);
    b.setContentAreaFilled(false);
    b.setFocusPainted(false);
    b.setCursor(new Cursor(Cursor.HAND_CURSOR));
  }
  //Function for styling labels
  public void styleLbl(JLabel l) {
    l.setForeground(Color.decode("#93E334"));
    l.setFont(new Font("Arial",Font.BOLD,40));
  }
  //-----------------------------Constructor----------------------------------
  gameFrame(String level){

      this.level = level;

      initializeFrame();

      initializeGameLogic();
      createTopPanel();

      createGrid();


      startTimers();
      timer.setText(String.format("00:%02d", timeLeft));
      
      Score.setText("0");
      frame.setVisible(true);
  }

  
  // ------------------------------pause Menu--------------------------------
  public void showPauseMenu() {
    //stop game
    gameTimer.stop();
    moleTimer.stop();
    //create Dialog
    JDialog pauseDialog=new JDialog(frame,"paused",true);
    pauseDialog.setSize(350,300);
    pauseDialog.setLayout(new GridLayout(3,1,10,5));
    pauseDialog.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
    pauseDialog.setLocationRelativeTo(frame);
    //create buttons 
    JButton continueBtn=new JButton("Continue");
    JButton restartBtn=new JButton("Restart game");
    JButton homeBtn=new JButton("Back to home");
    //add color to buttons
    continueBtn.setBackground(Color.decode("#1AC786"));
    restartBtn.setBackground(Color.decode("#1AC786"));
    homeBtn.setBackground(Color.decode("#1AC786"));
    //add hand cursor
    continueBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    restartBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    homeBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    //changing button text color
    continueBtn.setForeground(Color.decode("#65041d"));
    restartBtn.setForeground(Color.decode("#65041d"));
    homeBtn.setForeground(Color.decode("#65041d"));
    //buttons font setting 
    continueBtn.setFont(new Font("Arial",Font.BOLD,20));
    restartBtn.setFont(new Font("Arial",Font.BOLD,20));
    homeBtn.setFont(new Font("Arial",Font.BOLD,20));
    //add buttons to Dialog
    pauseDialog.add(continueBtn);
    pauseDialog.add(restartBtn);
    pauseDialog.add(homeBtn);
    //Continue Button 
    continueBtn.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        gameTimer.start();
        moleTimer.start();
        pauseDialog.dispose();
      }
    });
    // restart button
    restartBtn.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        pauseDialog.dispose();
        frame.dispose();
        new gameFrame(level);
      }
    });
    
    // home button
    homeBtn.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        pauseDialog.dispose();
        frame.dispose();
        new MenuFrame();
      }
    });
    pauseDialog.setVisible(true);
  }
  //--------------------EVENT HANDLING--------------------------------------
  //--------------------Action event on pause button--------------------------
  public void actionPerformed(ActionEvent e) {
    if(e.getSource()==pause) {
      showPauseMenu();
    }
    // Mole Buttons handling
    for(int i=0;i<3;i++) {
      for(int j=0;j<3;j++) {
        if(e.getSource()==moles[i][j]) {
          if(moles[i][j].isMole())
          {
            
            controller.increaseScore();
            Score.setText(""+controller.getScore());
            
            //changing color on correct hit
            Mole clicked=moles[i][j];
            Color original=clicked.getBackground();
            clicked.setBackground(Color.decode("#93E334"));
            clicked.setOpaque(true);
            clicked.hideMole();
            
            // restore color
            Timer t=new Timer(120,new ActionListener() {
              public void actionPerformed(ActionEvent e) {
                clicked.setBackground(original);
              }
            });
            
            t.setRepeats(false);
            t.start();
            
          }
          else {
            
            //changing color on wrong hit
            Mole clicked=moles[i][j];
            Color original=clicked.getBackground();
            clicked.setBackground(Color.red);
            clicked.setOpaque(true);
            // restore color
            Timer t=new Timer(120,new ActionListener() {
              public void actionPerformed(ActionEvent e) {
                clicked.setBackground(original);
              }
            });
            t.setRepeats(false);
            t.start();
            
          }
        }
      }
    }
  }
  //----------------------mouseEntered event on pause button---------------------
  public void mouseEntered(MouseEvent e) {
    if(e.getSource()==pause) {
      ImageIcon pauseImg=new ImageIcon(getImagePath("pause.png"));
      Image img=pauseImg.getImage();
      Image resize=img.getScaledInstance(60, 60, Image.SCALE_SMOOTH);
      pause.setIcon(new ImageIcon(resize));
    }
  }
  //------------------mouseExited event on pause button-------------------
  public void mouseExited(MouseEvent e) {
    if(e.getSource()==pause) {
      ImageIcon pauseImg=new ImageIcon(getImagePath("pause.png"));
      Image img=pauseImg.getImage();
      Image resize=img.getScaledInstance(50, 50, Image.SCALE_SMOOTH);
      pause.setIcon(new ImageIcon(resize));
    }
  }
  
  // override Methods
  @Override
  public void mouseClicked(MouseEvent e) {}
  
  @Override
  public void mousePressed(MouseEvent e) {}
  
  @Override
  public void mouseReleased(MouseEvent e) {}
                        
}
