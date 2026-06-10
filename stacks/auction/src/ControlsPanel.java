package auction.src;

import java.io.*;
import java.text.*;
import java.util.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.Timer;
import javax.swing.event.*;
import javax.swing.text.*;
import javax.swing.border.*;

import java.net.*;
import javax.swing.JComponent.*;

//****************************************************************************
// Class that controls the user input. Buttons allow users access to help, 
//to enter a bid and display current status, restart the auction.  The exit button 
//writes  the stack of bidders to a file
//****************************************************************************
public class ControlsPanel extends JPanel
{
// declare objects (DO NOT INSTANTIATE HERE) e.g Bidder, buttonlistener,and BidderPanel -  
  //class where the bidders  are drawn
 

private JButton startButton; 
private JButton exitButton;
private JButton helpButton;
private JButton bidButton;
private JButton statusButton;  
private ActionHandler action;  

private int count, ID;
	
	// Also keep a count of the number of bidders
    // When you create a bidder,  give it a unique id number as the bidders name.  The equals method
	// in the Bidder class should compare two bidders based on their id	number. The compareto should compare based on
	//maxbid
 


private Stack<Bidder> bidderStack = new Stack<>();
Bidder bd;
BidderPanel BP;
JTextField BiddersField, CurrentField, MaxField, NewField, NewMaxField;
AuctionGUI ag;
int Bidders=0;


public ControlsPanel(JTextField BiddersField, JTextField CurrentField, JTextField MaxField, JTextField NewField, JTextField NewMaxField, BidderPanel BP, AuctionGUI ag) 
{
		this.BiddersField = BiddersField;
		this.CurrentField = CurrentField;
		this.MaxField = MaxField;
		this.NewField = NewField;
		this.NewMaxField = NewMaxField;
		this.BP = BP;
		this.ag = ag;

		bidButton= new JButton ("BID");
		helpButton= new JButton ("HELP");
		statusButton = new JButton("STATUS");
		bidButton.setToolTipText("Allows you to enter a bid");

		ActionListener handler = new ActionHandler();
		bidButton.addActionListener(handler);
		statusButton.addActionListener(handler);
		helpButton.addActionListener(handler);
		
		add(bidButton);
		add(statusButton);
		add(helpButton);
}

// inner class that acts as listener for the buttons
	class ActionHandler implements ActionListener
	{
		public void actionPerformed(ActionEvent e)
		{
			if (e.getActionCommand().equals("BID")) {
				addToStack();
			}
			if (e.getActionCommand().equals("STATUS")) {
				String msg;
				if (bidderStack.isEmpty()) {
					msg = "No bidders yet.";
				} else {
					msg = "";
					for (Bidder b : bidderStack) {
						msg += b.toString() + "\n";
					}
				}
				JOptionPane.showMessageDialog(null, msg, "Bidder Status", JOptionPane.INFORMATION_MESSAGE);
			}
			if (e.getActionCommand().equals("HELP")) {
				JOptionPane.showMessageDialog(null, "Enter a new bid and max bid, then press BID. The highest bid wins. STATUS shows all bidders.", "Help", JOptionPane.INFORMATION_MESSAGE);
			}
		}

	}//close ButtonHandler
	
	// This method - called when a bid is to be processed (EnterBid is pressed)  gets the new bids, converts them from a String to a Double, use:
	// Double.parseDouble(amount) method from the Double class. It also creates a bidder each of 
	// whom should have a unique number and bid amount. max bidamount etc. This method processes the new bid
	// Values are retrieved via the AuctionGUI class and its setters
	public void addToStack()
	{
		double newBid;
		double newMaxBid;
		try {
			newBid = Double.parseDouble(NewField.getText());
			newMaxBid = Double.parseDouble(NewMaxField.getText());
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(null, "Please enter valid numbers for New Bid and New Max Bid.", "Input Error", JOptionPane.ERROR_MESSAGE);
			return;
		}

		double prevMax;
		if (bidderStack.isEmpty()) {
			prevMax = 0;
		} else {
			prevMax = bidderStack.peek().getMaxBid();
		}

		if (newBid <= prevMax) {
			JOptionPane.showMessageDialog(null, "Bid must be greater than current max bid!", "Invalid Bid", JOptionPane.ERROR_MESSAGE);
			return;
		}
		if (newBid > newMaxBid) {
			JOptionPane.showMessageDialog(null, "New Bid must be less than or equal to New Max Bid!", "Invalid Bid", JOptionPane.ERROR_MESSAGE);
			return;
		}

		Bidder newBidder = new Bidder(newBid, newMaxBid);
		bidderStack.push(newBidder);
		Bidders++;
		ag.setBidders(String.valueOf(Bidders));
		ag.setCurrentBid(String.valueOf(newBid));
		ag.setMax(String.valueOf(newMaxBid));
		BP.addBid();
			
	}


// This method will write the bidders to a file
public  void writeCurrentStateToFile()
	{	 	
			
	}		
		
	
}