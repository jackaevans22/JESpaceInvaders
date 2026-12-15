
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.awt.event.*; 


public class Game extends JPanel implements Runnable, KeyListener, MouseListener, MouseMotionListener{

	
	private BufferedImage back; 
	private int key; 
    private char screen;
	private PlayerShip player;
	private ArrayList<PlayerMissile> sMissiles;
	private ArrayList<AlienShip> aliens;
	private ArrayList<AlienMissile> aMissiles;
	private boolean moveRight;
	private int ahealth;
	private int bombAhealth;
	private int SDAhealth;
	private int SSDAhealth;
    private int Bosshealth;
	private int phealth;
	private int plives;
	private boolean showExplosion = false;
	private int explosionX;
	private int explosionY;
	private int explosionCounter = 0;
    // Hyperdrive power-up variables
    private boolean hyperdriveSpawned = false;
    private boolean hyperdriveActive = false;
    private int hyperdriveX;
    private int hyperdriveY;
    private long nextHyperdriveSpawn;
    private long hyperdriveEndTime;
    private ImageIcon HDbackground;
    private ImageIcon HDpowerupitem;
    private int hyperdriveSpeed = 3;
    private ImageIcon Winscreen;
    private ImageIcon Losescreen;
    private ImageIcon Startscreen;
    private ImageIcon Spacebg;
	private ImageIcon Spacebgboss;
    private Boss boss;
    private Sound sound = new Sound();
    private Sound music = new Sound();
    private char musicScreen = ' ';
    int fireCounter = 0; // Counts frames
    int fireRate = 50;   // Controls difficulty
	private boolean bossFreezeActive = false;
    private long nextBossFreezeTime = 0;
    private long bossFreezeEndTime = 0;
    private int bossFireCounter = 0;
    private int bossFireRate = 75;

	public Game() {
		new Thread(this).start();	
		this.addKeyListener(this);
		addMouseListener(this);
		addMouseMotionListener(this);
		key =-1; 
		screen = 'S';
		player = new PlayerShip(400, 650, 100, 100);
		sMissiles = new ArrayList<PlayerMissile>();
		aliens = setAlien1();
		aMissiles = new ArrayList<AlienMissile>();
		moveRight = true;
		ahealth = 1;
		bombAhealth = 2;
		SDAhealth = 5;
		SSDAhealth = 15;
        Bosshealth = 50;
		phealth = 3;
		plives = 3;
        nextHyperdriveSpawn = System.currentTimeMillis() + 20000;
        HDbackground = new ImageIcon("HDbackground.jpg");
        HDpowerupitem = new ImageIcon("HDpowerupitem.png");
        Winscreen = new ImageIcon("SI winscreen.png");
        Losescreen = new ImageIcon("SI losescreen.png");
        Startscreen = new ImageIcon("SI Startscreen.png");
        Spacebg = new ImageIcon("Spacebg.png");
        Spacebgboss = new ImageIcon("Spacebgboss.png");
        boss = new Boss(375, 200);
        
        
	}

	
	
	public void run()
	   {
	   	try
	   	{
	   		while(true)
	   		{
	   		   Thread.currentThread().sleep(5);
	            repaint();
	         }
	      }
	   		catch(Exception e)
	      {
	      }
	  	}
	public void screen(Graphics g2d) {
				switch(screen){
					case 'S' :
						g2d.drawImage(Startscreen.getImage(), 0, 0, getWidth(), getHeight(), this);
					break;
					case '1' :
                         g2d.drawImage(Spacebg.getImage(), 0, 0, getWidth(), getHeight(), this);
                        g2d.setColor(Color.WHITE);
                        g2d.drawString("Level 1", 425, 50);
					g2d.drawString("Health: "+phealth, 5, 50);
					g2d.drawString("Lives: "+plives, 800, 50);
					g2d.drawImage(player.getPic().getImage(), player.getX(), player.getY(), player.getWidth(), player.getHeight(), this);
					
					
					 for(int i = 0; i < aliens.size(); i++) {
						g2d.drawImage(aliens.get(i).getPic().getImage(),
            				aliens.get(i).getX(),aliens.get(i).getY(),aliens.get(i).getWidth(),aliens.get(i).getHeight(), this);
						}


					break;
                    case '2' :
						 g2d.drawImage(Spacebg.getImage(), 0, 0, getWidth(), getHeight(), this);
						g2d.setColor(Color.WHITE);
                         g2d.drawString("Level 2", 425, 50);
					g2d.drawString("Health: "+phealth, 5, 50);
					g2d.drawString("Lives: "+plives, 800, 50);
					g2d.drawImage(player.getPic().getImage(), player.getX(), player.getY(), player.getWidth(), player.getHeight(), this);
                    for(int i = 0; i < aliens.size(); i++) {
						g2d.drawImage(aliens.get(i).getPic().getImage(),
            				aliens.get(i).getX(),aliens.get(i).getY(),aliens.get(i).getWidth(),aliens.get(i).getHeight(), this);
						}

                    break;
                    case '3' :
						g2d.drawImage(Spacebg.getImage(), 0, 0, getWidth(), getHeight(), this);
						g2d.setColor(Color.WHITE);
                        g2d.drawString("Level 3", 425, 50);
					g2d.drawString("Health: "+phealth, 5, 50);
					g2d.drawString("Lives: "+plives, 800, 50);
					g2d.drawImage(player.getPic().getImage(), player.getX(), player.getY(), player.getWidth(), player.getHeight(), this);
                    for(int i = 0; i < aliens.size(); i++) {
						g2d.drawImage(aliens.get(i).getPic().getImage(),
            				aliens.get(i).getX(),aliens.get(i).getY(),aliens.get(i).getWidth(),aliens.get(i).getHeight(), this);
						}

                    break;
					case 'B' :
						g2d.drawImage(Spacebg.getImage(), 0, 0, getWidth(), getHeight(), this);
						g2d.setColor(Color.WHITE);
					g2d.drawString("Health: "+phealth, 5, 50);
					g2d.drawString("Lives: "+plives, 800, 50);
                     g2d.setColor(Color.RED);
                    g2d.drawString("Boss Level", 385, 50);
                        g2d.drawImage(boss.getPic().getImage(),
                            boss.getX(), boss.getY(),
                            boss.getWidth(), boss.getHeight(), this);
                    g2d.drawImage(player.getPic().getImage(), player.getX(), player.getY(), player.getWidth(), player.getHeight(), this);
                    drawBossHealthBar(g2d);
                   
    

                    break;
					case 'W' :
						aMissiles.clear();
	                        g2d.drawImage(Winscreen.getImage(), 0, 0, getWidth(), getHeight(), this);
					break;
					case 'L' :
						aMissiles.clear();
						 g2d.drawImage(Losescreen.getImage(), 0, 0, getWidth(), getHeight(), this);
						
				
				}
			}

	
	
	
	public void paint(Graphics g){
		
		Graphics2D twoDgraph = (Graphics2D) g; 
		if( back ==null)
			back=(BufferedImage)( (createImage(getWidth(), getHeight()))); 
		

		Graphics g2d = back.createGraphics();
	
		g2d.clearRect(0,0,getSize().width, getSize().height); 
		
		g2d.setFont( new Font("Times New Roman", Font.BOLD, 50));
		

        updateMusic();
		screen(g2d);
        updateBossAbilities(g2d);
		
        drawSM(g2d);
		drawAM(g2d);
    
		for (int i = 0; i < sMissiles.size(); i++) {
    	sMissiles.get(i).move();
	}
		removeOffscreenMissiles();
        if(screen != 'B') {
                moveAliens();
            }
			alienHit();
			if(showExplosion) {
                sound.playmusic("explosion.wav");
   			 g2d.drawImage(
        	new ImageIcon("explosion.png").getImage(),
        	explosionX, explosionY,
        	250, 250, this
   			 );

    		explosionCounter--;
		if(explosionCounter <= 0) {
      		showExplosion = false;
    		}
		}
			playerHit();
            levelprog();
			
		


		
		if(checkAliens()) {
    		screen = 'L';
		}

		if(plives <= 0) {
   			 screen = 'L';
		}
    
        if (screen == 'B') {
            boss.moveBoss();
        }
	
		/*Chatgpt generated code that would control how fast the aliens fire
		prompt: "how do I change the aliens firing rate"*/
		
		
		if(!hyperdriveActive)/*so player doesnt lose lives during powerup */ {

    if(screen == '1' || screen == '2' || screen == '3') {

        fireCounter++;

        if(fireCounter >= fireRate) {
            getAlienMissile(g2d);
            fireCounter = 0;
        }
    }

    else if(screen == 'B') {

        bossFireCounter++;

        if(bossFireCounter >= bossFireRate) {
            bossFire();
            bossFireCounter = 0;
        }
    }
}
		
		updateHyperdrive(g2d);
		if (screen == 'B') {
            bossHit();
        }
		
		
		
		twoDgraph.drawImage(back, null, 0, 0);
	}

	



	//DO NOT DELETE
	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}




//DO NOT DELETE
	@Override
	public void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub
		
		key= e.getKeyCode();
		System.out.println(key);
		
		 if(e.getKeyCode() == 61) {
         if(screen == '1') {
            screen = '2';
            aliens = setAlien2();
        }

        else if(screen == '2') {
            screen = '3';
            aliens = setAlien3();
        }

        else if(screen == '3') {
            screen = 'B';
            aliens = setBoss();
        }

        else if(screen == 'B') {
            screen = 'W';
        }
    }

   /*  if(e.getKeyCode() == 45) {
        screen--;
    }
	if(screen == '1') {
    		aliens = setAlien1();
			
		}
		if(screen == '2') {
    		aliens = setAlien2();
		}
		if(screen == '3') {
    		aliens = setAlien3();
		}
		if(screen == 'B') {
    		boss = new Boss(375, 50);
		}
		
		*/

        if(e.getKeyCode() == 82 && screen == 'W' || screen == 'L') {
            reset();
        }
	
	}


	//DO NOT DELETE
	@Override
	public void keyReleased(KeyEvent e) {
		
		
		
		
	}



	@Override
	public void mouseDragged(MouseEvent e) {
		// TODO Auto-generated method stub
	
	}



	@Override
	public void mouseMoved(MouseEvent m) {
if(screen == 'B' && bossFreezeActive) {
        return;
    }

    
	   int newX = m.getX() - player.getWidth() / 2;

    newX = Math.max(0, newX);
    newX = Math.min(getWidth() - player.getWidth(), newX);

    player.setX(newX);
	}



	//@Override
	public void mouseClicked(MouseEvent e) {
	 
   
	}
        public void playerMissile(int x) {
            sMissiles.add(new PlayerMissile(player.getX()-15, player.getY(), 125, 50));
        }

public void drawSM(Graphics g2d) {

    for (PlayerMissile sm : sMissiles) {

        g2d.drawImage(sm.getPic().getImage(),
            sm.getX(), sm.getY(),
            sm.getWidth(), sm.getHeight(), this);

    }
}




public void removeOffscreenMissiles() {
    for (int i = sMissiles.size() - 1; i >= 0; i--) {
        if (sMissiles.get(i).getY() + sMissiles.get(i).getHeight() < 0) {
            sMissiles.remove(i);
        }
    }
}


	@Override
	public void mousePressed(MouseEvent arg0) {
		// TODO Auto-generated method stub
		
		
    if ((screen == '1'|| screen == '2'|| screen == '3'|| screen == 'B')) {
        if (arg0.getButton() == MouseEvent.BUTTON1) {

            playerMissile(player.getX() + player.getWidth() / 2 - 25);
            sound.playmusic("xwingfire.wav");
        }
    }
    /*Chatgpt created a method to choose a difficulty 
prompt:I am going to add a start screen with easy 
(x- 361 y-502  w-261.6 h-50.8)  medium (x-361 y-579 w-261.6 h-50.8)
and hard buttons (x-361 y-656 w-261.6 h-50.8) ,
write code that sets the fire counter to 100 for easy, 50 for normal, 
and 20 for hard when the player clicks on the corresponding box.
*/
    // Difficulty selection
if(screen == 'S') {

    int mouseX = arg0.getX();
    int mouseY = arg0.getY();

    if(mouseX >= 361 && mouseX <= 622.6) {

        // Easy
        if(mouseY >= 502 && mouseY <= 552.8) {
            fireRate = 150;
            bossFireRate = 100;
            screen = '1';
            aliens = setAlien1();
        }

        // Medium
        else if(mouseY >= 579 && mouseY <= 629.8) {
            fireRate = 85;
            bossFireRate = 60;
            screen = '1';
            aliens = setAlien1();
        }

        // Hard
        else if(mouseY >= 656 && mouseY <= 706.8) {
            fireRate = 35;
            bossFireRate = 30;
            screen = '1';
            aliens = setAlien1();
        }
    }
}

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

	

/*I used Chatgpt to get the right point values for each of the levels I designed by 
prompting it with help me design a level with (alien formation) by giving me the values I need to use
to make it.*/
public ArrayList<AlienShip> setAlien1() {
    ArrayList<AlienShip> temp = new ArrayList<AlienShip>();
    int x = 100;
    int y = 100;

    for(int i = 0; i < 2; i++) {
        for(int j = 0; j < 7; j++) {
            temp.add(new AlienShip(x, y,
                new ImageIcon("tiefighter.png"), 60, 60));
            x += 100;
        }
        x = 100;
        y += 100;
    }

    x = 200;
    

    for(int j = 0; j < 5; j++) {
        temp.add(new AlienShip(x, y,
            new ImageIcon("tiefighter.png"), 60, 60));
        x += 100;
    }

    return temp;
}

public ArrayList<AlienShip> setAlien2() {

    ArrayList<AlienShip> temp = new ArrayList<AlienShip>();

    int x = 100;
    int y = 200;

    // Top row: 2 bombers, 1 Star Destroyer, 2 bombers
    for(int j=0; j<2; j++) {
        temp.add(new AlienShip(x, y,
            new ImageIcon("tiebomer.png"), 100, 100));
        x += 60;
		
    }

    for(int j=0; j<2; j++) {
        temp.add(new AlienShip(x, y,
            new ImageIcon("tiebomber.png"), 100, 100));
        x += 300;
    }

	temp.add(new AlienShip(300, 0, new ImageIcon("stardestroyer.png"), 200, 200));



    // Bottom row: 7 Tie Fighters
    x = 100;
    y += 100;

    for(int j=0; j<7; j++) {
        temp.add(new AlienShip(x, y,
            new ImageIcon("tiefighter.png"), 60, 60));
        x += 100;
    }

    return temp;
}
public ArrayList<AlienShip> setAlien3() {
    ArrayList<AlienShip> temp = new ArrayList<AlienShip>();

    // Top row: two Star Destroyers with the Super Star Destroyer between them
    temp.add(new AlienShip(50, 50,
        new ImageIcon("stardestroyer.png"), 200, 200));

    temp.add(new AlienShip(275, 25,
        new ImageIcon("superstardestroyer.png"), 250, 400));

    temp.add(new AlienShip(600, 50,
        new ImageIcon("stardestroyer.png"), 200, 200));

    // Middle row: two TIE Bombers on either side of the Super Star Destroyer
    temp.add(new AlienShip(50, 250,
        new ImageIcon("tiebomber.png"), 100, 100));

    temp.add(new AlienShip(160, 250,
        new ImageIcon("tiebomber.png"), 100, 100));

    temp.add(new AlienShip(590, 250,
        new ImageIcon("tiebomber.png"), 100, 100));

    temp.add(new AlienShip(700, 250,
        new ImageIcon("tiebomber.png"), 100, 100));

    // Bottom row: 7 TIE Fighters
    int x = 37;
    int y = 450;

    for(int j = 0; j < 7; j++) {
        temp.add(new AlienShip(x, y,
            new ImageIcon("tiefighter.png"), 60, 60));
        x += 110;
    }

    return temp;
}
public ArrayList<AlienShip> setBoss() {

    ArrayList<AlienShip> temp =
        new ArrayList<AlienShip>();

    return temp;
}


public void changeDyAlien(int dy)
{
    for(AlienShip a:aliens) {
        a.setDy(dy);     
    }  }

public boolean checkAlienWall() {
    for(AlienShip a:aliens) {
    if(a.getX()+a.getWidth()>= getWidth() || a.getX()<0) {  
        moveRight=!moveRight;
		a.setY(a.getY() + a.getDy());
        return true;   }}
    return false;
}

public boolean checkAliens() {
    for (AlienShip a:aliens) {
        if (a.getY()>=player.getY()) {
            return true; }}
   return false;}

public void moveAliens() {
if (screen == 'S') {
    return;
}
    if(checkAlienWall()) {
            changeDyAlien(10);  }
		for(AlienShip a:aliens) {
            a.setY(a.getY() + a.getDy());
            a.setDy(0);
        }
       for(AlienShip a:aliens) {
            if(moveRight) {
                a.setDx(1);}
            else {
                a.setDx(-1);}
				a.setX(a.getX() + a.getDx());}

    }



/*Chatgpt helped me add a different missile for the tie bombers
and added an explosion when they are destroyed that takes out adjacent enemies
by adding on to getAlienMissile and alienHit()
Prompt: "create code that makes the TIE bombers shoot bombs instead of missiles 
and explode when they are killed"*/

public void getAlienMissile(Graphics g2d) {
    if (aliens.isEmpty()) {
        return;
    }

    int randAlien = (int)(Math.random() * aliens.size());
    AlienShip a = aliens.get(randAlien);

    ImageIcon projectile;
    int missileWidth;
    int missileHeight;

    if (a.getWidth() == 100) {
        projectile = new ImageIcon("bomb.png");
        missileWidth = 40;
        missileHeight = 70;
        //sound.playmusic("missilelaunch.wav");
    }
    else {
        projectile = new ImageIcon("tielaser.png");
        missileWidth = 10;
        missileHeight = 50;
        sound.playmusic("tiefire2.wav");
    }

    aMissiles.add(new AlienMissile(
        a.getX() + a.getWidth()/2,
        a.getY() + a.getHeight(),
        missileWidth, missileHeight, projectile
    ));
}

    //SoundManager.playPreloadedClip("fire");
	
public void drawAM(Graphics g2d) {
    for(AlienMissile am:aMissiles) {
        g2d.drawImage(am.getPic().getImage(),
            am.getX(), am.getY(),
            am.getWidth(), am.getHeight(), this);

        am.setDy(2);
        am.move();
    }
}

//missile collision
public boolean alienHit() {

    for(int i = 0; i < aliens.size(); i++) {

        for(int j = 0; j < sMissiles.size(); j++) {
			/*Chatgpt helped me program my collison code to take away health
				Prompt: "use the health I gave the aliens and implement it into 
				the collision methods that take the alien lives into account" */
            if(aliens.get(i).hit(sMissiles.get(j))) {

                AlienShip a = aliens.get(i);

                a.setHealth(a.getHealth() - 1);
                sMissiles.remove(j);

                if(a.getHealth() <= 0) {

                    // Check if the destroyed alien is a bomber
                    if(a.getWidth() == 100) {

                        explosionX = a.getX();
                        explosionY = a.getY();
                        showExplosion = true;
                        explosionCounter = 20;
                        aliens.remove(i);
                        // Find and remove nearby aliens
                        for(int k = aliens.size() - 1; k >= 0; k--) {

                            AlienShip nearby = aliens.get(k);

                            double distance = Math.hypot(
                                (nearby.getX() + nearby.getWidth()/2) -
                                (a.getX() + a.getWidth()/2),

                                (nearby.getY() + nearby.getHeight()/2) -
                                (a.getY() + a.getHeight()/2)
                            );

                            if(distance <= 150) {
                                nearby.setHealth(nearby.getHealth() - 5);
                            }
                        }
                    }
                    else {
                        aliens.remove(i);
                    }
                }

                return true;
            }
        }
    }

    return false;
}

public void bossHit() {
    for (int i = 0; i < sMissiles.size(); i++) {

        if (boss.hit(sMissiles.get(i))) {
            Bosshealth -= 1;

            sMissiles.remove(i);
            i--;

            if (Bosshealth <= 0) {
                screen = 'W';
                aMissiles.clear();
                sMissiles.clear();
            }
        }
    }
}


public boolean hit(PlayerMissile sm) {

    if ((sm.getY() + sm.getHeight()) > super.getY() &&
        sm.getY() < super.getY() + super.getHeight() &&
        sm.getX() < super.getX() + super.getWidth() &&
        sm.getX() + sm.getWidth() > super.getX()) {

        System.out.println("Got 'em");
	
        return true;
    }

    return false;
}


public boolean playerHit() {

    for(int i=0; i<aMissiles.size(); i++) {

        AlienMissile am = aMissiles.get(i);

        if(am.getX() < player.getX() + player.getWidth() &&
           am.getX() + am.getWidth() > player.getX() &&
           am.getY() < player.getY() + player.getHeight() &&
           am.getY() + am.getHeight() > player.getY()) {

            // Check if the projectile is a bomb
            if(am.getWidth() == 40) {
                explosionX = am.getX();
                explosionY = am.getY();
                showExplosion = true;
                explosionCounter = 20;
                sound.playmusic("explode.wav");
            }

            aMissiles.remove(i);
            phealth -= 2;

            if(phealth <= 0) {
                plives--;
                phealth = 3;
            }

            return true;
        }
    }

    return false;
}

public void levelprog() {
    

    if (aliens.isEmpty()&&
    (screen == '1' || screen == '2' || screen == '3')) {

        aMissiles.clear();
        sMissiles.clear();
        

         if(screen == '1') {
            screen = '2';
            aliens = setAlien2();
        }

        else if(screen == '2') {
            screen = '3';
            aliens = setAlien3();
        }

        else if(screen == '3') {
        screen = 'B';
        aliens = setBoss();
        
}
       
}
return;
        
    }


/*I used chatgpt to generate a powerup that takes you to the next level and spawns 
in levels 1 2 and 3. I also added sound and made it display an image once you get it.
(edited by myself to work correctly / to my specifications)
*/
public void updateHyperdrive(Graphics g2d) {

    long currentTime = System.currentTimeMillis();

    // Only spawn during levels 1, 2, and 3
    if(screen == '1' || screen == '2' || screen == '3') {

        // Check if it is time to try spawning
        if(!hyperdriveSpawned && !hyperdriveActive &&
           currentTime >= nextHyperdriveSpawn) {

            nextHyperdriveSpawn = currentTime + 20000;

            // 25% chance of spawning
            if(Math.random() < 0.25) {

                hyperdriveSpawned = true;

                // Random horizontal position
                hyperdriveX = (int)(Math.random() *
                    (getWidth() - 60));

                // Start at the top
                hyperdriveY = 0;
            }
        }
    }

    // Move and display the falling power-up
    if(hyperdriveSpawned) {

        // Make it fall
        hyperdriveY += hyperdriveSpeed;

        g2d.drawImage(
            HDpowerupitem.getImage(),
            hyperdriveX,
            hyperdriveY,
            60,
            60,
            this
        );

        // Check if player catches the power-up
        if(hyperdriveX < player.getX() + player.getWidth() &&
           hyperdriveX + 60 > player.getX() &&
           hyperdriveY < player.getY() + player.getHeight() &&
           hyperdriveY + 60 > player.getY()) {

            hyperdriveSpawned = false;
            hyperdriveActive = true;
            sound.playmusic("hyperspace.wav");    
            
        }
        // Display for 2 seconds
            hyperdriveEndTime = currentTime + 2000;
        // Remove it if it falls off the screen
        if(hyperdriveY > getHeight()) {

            hyperdriveSpawned = false;
        }
    }

    // Hyperdrive activation animation
    if(hyperdriveActive) {
        
        g2d.drawImage(
            HDbackground.getImage(), 0,0,
            getWidth(),
            getHeight(),
            
            this
        );
        g2d.setColor(Color.YELLOW);
        g2d.drawString(
            "HYPERDRIVE ACTIVATED!",
            getWidth()/2 - 300,
            getHeight()/2 + 180
        );
        g2d.drawString(
            "Flying to Next Level",
            getWidth()/2 - 250,
            getHeight()/2 + 250
        );

        // Advance after 2 seconds
        if(currentTime >= hyperdriveEndTime) {

            hyperdriveActive = false;

            advanceHyperdriveLevel();
        }
        //play sound
    }
}
public void advanceHyperdriveLevel() {

    aMissiles.clear();
    sMissiles.clear();

    hyperdriveSpawned = false;

    if(screen == '1') {

        screen = '2';
        aliens = setAlien2();
    }

    else if(screen == '2') {

        screen = '3';
        aliens = setAlien3();
    }

    else if(screen == '3') {

        screen = 'B';
        aliens = setBoss();
    }

    nextHyperdriveSpawn =
        System.currentTimeMillis() + 20000;

    moveRight = true;
}


/*Chatgpt created a method to play different types
of music depending on the switch case
prompt:How do I play levelmusic.wav during levels 
1-3 and bossmusic.wav during the boss fight */
public void updateMusic() {
    if (musicScreen != screen) {
        
        if (screen == '1' && musicScreen != '2' && musicScreen != '3') {
            music.playBackgroundMusic("levelmusic.wav");
        }
        else if (screen == 'B') {
            music.playBackgroundMusic("bossmusic.wav");
        }
        else if (screen == 'S') {
            
            music.playBackgroundMusic("Startmusic.wav");
        }
        else if (screen == 'W') {
            
            music.playWinMusic("Winmusic.wav");
        }
        else if (screen == 'L') {
            
            music.playStartMusic("losemusic.wav");
        }

        musicScreen = screen;
    
    }
}
/*Chatgpt created a special method for the boss fight where he can freeze the player
and made the boss shoot both missiles and bombs
prompt: make the boss be able to freeze your ship in a force bubble every now and 
then during the boss fight, also make him be able to fire normal alien missiles and bombs*/
public void updateBossAbilities(Graphics g2d) {

    if(screen != 'B') {
        bossFreezeActive = false;
        nextBossFreezeTime = 0;
        bossFireCounter = 0;
        return;
    }

    long currentTime = System.currentTimeMillis();

    // Set the first force bubble time
    if(nextBossFreezeTime == 0) {
        nextBossFreezeTime = currentTime + 8000;
    }

    // Activate the force bubble
    if(!bossFreezeActive &&
       currentTime >= nextBossFreezeTime) {

        bossFreezeActive = true;
        bossFreezeEndTime = currentTime + 2500;
    }

    // Release the player
    if(bossFreezeActive &&
       currentTime >= bossFreezeEndTime) {

        bossFreezeActive = false;

        // Wait 10-17 seconds before the next bubble
        nextBossFreezeTime =
            currentTime + 10000 + (int)(Math.random() * 7000);
    }

    // Draw the force bubble around the player
    if(bossFreezeActive) {

        g2d.setColor(new Color(0, 180, 255, 80));

        g2d.fillOval(
            player.getX() - 15,
            player.getY() - 15,
            player.getWidth() + 30,
            player.getHeight() + 30
        );

        g2d.setColor(Color.CYAN);

        g2d.drawOval(
            player.getX() - 15,
            player.getY() - 15,
            player.getWidth() + 30,
            player.getHeight() + 30
        );
    }
}
public void bossFire() {

    // 30% chance of firing a bomb
    if(Math.random() < 0.30) {

        aMissiles.add(new AlienMissile(
            boss.getX() + boss.getWidth()/2,
            boss.getY() + boss.getHeight(),
            40, 70,
            new ImageIcon("bomb.png")
        ));

    }
    else {

        // Normal alien missile
        aMissiles.add(new AlienMissile(
            boss.getX() + boss.getWidth()/2,
            boss.getY() + boss.getHeight(),
            10, 50,
            new ImageIcon("tielaser.png")
        ));

        sound.playmusic("tiefire2.wav");
    }
    
}
public void reset() {
    
    screen = 'S';
    player = new PlayerShip(400, 650, 100, 100);
    sMissiles.clear();
    aMissiles.clear();
    phealth = 3;
    plives = 3;
    showExplosion = false;
    explosionCounter = 0;
    fireCounter = 0;
    bossFireCounter = 0;
    bossFreezeActive = false;
    nextBossFreezeTime = 0;
    bossFreezeEndTime = 0;
    hyperdriveActive = false;
    Bosshealth = 50;
}
public void drawBossHealthBar(Graphics g2d) {
    int x = 300;
    int y = 110;
    int width = 400;
    int height = 25;

g2d.setFont( new Font("Times New Roman", Font.BOLD, 25));
    //AI helped design the health bar
    // Background
    g2d.setColor(Color.GRAY);
    g2d.fillRect(x, y, width, height);

    // Current boss health
    g2d.setColor(Color.RED);
    g2d.fillRect(x, y, width * Bosshealth / 50, height);

    // Border
    g2d.setColor(Color.WHITE);
    g2d.drawRect(x, y, width, height);

    // Health text
    g2d.setColor(Color.WHITE);
    g2d.drawString("Boss Health: " + Bosshealth + " / 50", x + 100, y + 19);
}
}

