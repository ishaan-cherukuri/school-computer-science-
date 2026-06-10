package auction.src;

 //Rename your images to p0, p1  p2 etc to make them easier to load.
 // if you don't, you have to load each one separately
 
 //The AddtoStack method in ControlPanel calls addBid() to add another image to the display
 // the call to repaint() calls paintComponent which will draw the images
 
 // You need to keep a counter that will increment each time addBid() is called so you can start from beginning
 // when the number of bids exceeds the number of images.

  
   import java.text.*;
   import java.util.*;
   import java.awt.*;
   import java.awt.event.*;
   import javax.swing.*;

   import javax.swing.Timer;
   import javax.swing.event.*;
   import javax.swing.text.*;
   import javax.swing.border.*;
   import java.util.Stack.*;

// This class is responsible for loading and displaying the images
// It will need a copy of the stack sent to its constructor from AuctionGUI
   
   public class BidderPanel extends JPanel
   {	
  // removed duplicate count field
   // declare a  Stack that holds Bidders -    
   private final int NUMOFIMAGES = 6;
  private ImageIcon[] images;
  private int count = 0;
   protected int next_pos = 0;
   protected int Bidders=0;
		
   //constructor
       public BidderPanel()
       {
        setBackground(Color.green);
        images = new ImageIcon[NUMOFIMAGES];
        loadImages();
      }
         
   	//The paintComponent method will draw the images and background for the panel
     //It  called as soon as the class is instantiated.  To call it again you must call repaint() as in the method
     // addBid() below
        public void paintComponent(Graphics g) 
        { 
         super.paintComponent(g); 
         next_pos = 0;
         int toDraw = Math.min(count, NUMOFIMAGES);
         for (int i = 0; i < toDraw; i++) {
           if (images[i] != null) {
             images[i].paintIcon(this, g, i * 100, 100);
           }
         }
        }
   ///method to load images into image queue from files
   // because a lot of time is lost loading the images , I am giving you most of the method
   // if there are problems try this code below
   // imgs.add(new ImageIcon(getClass().getResource("p" + x + ".jpg")));  // extension either jpg or gig

  private void loadImages()
  {
    for (int x = 0; x < NUMOFIMAGES; x++) {
      try {
        images[x] = new ImageIcon("images/p" + x + ".jpg");
      } catch (Exception e) {
        System.out.println("Error loading image: " + x);
      }
    }
  }
  
   
   //************************************************************************
   // This method Adds a bid to the stack.  It is called from ControlsPanel
   // each time a new bid is accepted
   //*************************************************************************
      public void addBid()
      {
        count++;
        if (count > NUMOFIMAGES) {
          count = NUMOFIMAGES;
        }
        repaint();
      }
   
   // method to get current image	
   
   
   }//close BidderPanel class


