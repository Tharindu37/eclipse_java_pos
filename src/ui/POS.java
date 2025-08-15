package ui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.BevelBorder;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.text.MessageFormat;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;

public class POS {

	private JFrame frame;
	private JTable table;
	private JTextField jtxtBarcode;
	private JTextField jtxtTax;
	private JTextField jtxtSubTotal;
	private JTextField jtxtTotal;
	private JTextField jtxtChange;
	private JTextField jtxtDisplay;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					POS window = new POS();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public POS() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	
//	================================= Functions ======================================
		public void itemCost() {
			double sum = 0;
			double tax = 3.9;
			for(int i = 0; i < table.getRowCount(); i++) {
				sum = sum + Double.parseDouble(table.getValueAt(i, 2).toString());
			}
			
			jtxtSubTotal.setText(Double.toString(sum));
			double cTotal = Double.parseDouble(jtxtSubTotal.getText());
			double cTax = (cTotal*tax)/100;
			String iTaxTotal = String.format("LKR %.2f", cTax);
			jtxtTax.setText(iTaxTotal);
			
			String iSubTotal = String.format("LKR %.2f", cTotal);
			jtxtSubTotal.setText(iSubTotal);
			
			
			String iTotal = String.format("LKR %.2f", cTotal+ cTax);
			jtxtTotal.setText(iTotal);
			
			String barcode = String.format("Total is %.2f", cTotal+ cTax);
			jtxtBarcode.setText(barcode);
		}
		
		public void Change() {
			double sum  =0 ;
			double tax = 3.9;
			double cash = Double.parseDouble(jtxtDisplay.getText());
			
			for(int i = 0; i < table.getRowCount(); i++) {
				sum = sum + Double.parseDouble(table.getValueAt(i, 2).toString());
			}
			
			double cTax = (tax * sum) / 100;
			double cChange = (cash - (sum + cTax));
			String changeGiven = String.format("LKR %.2f", cChange);
			jtxtChange.setText(changeGiven);
			
		}
//	==================================================================================
	
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(0, 0, 1450, 800);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBorder(new BevelBorder(BevelBorder.LOWERED, null, null, null, null));
		panel.setBounds(10, 11, 319, 423);
		frame.getContentPane().add(panel);
		panel.setLayout(null);
		
		JButton jbtn7 = new JButton("7");
		jbtn7.setFont(new Font("Tahoma", Font.PLAIN, 72));
		jbtn7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String enterNumber = jtxtDisplay.getText();
				if(enterNumber== "") {
					jtxtDisplay.setText(jbtn7.getText());
				}else {
					enterNumber = jtxtDisplay.getText() + jbtn7.getText();
					jtxtDisplay.setText(enterNumber);
				}
			}
		});
		jbtn7.setBounds(10, 11, 93, 89);
		panel.add(jbtn7);
		
		JButton jbtn8 = new JButton("8");
		jbtn8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String enterNumber = jtxtDisplay.getText();
				if(enterNumber== "") {
					jtxtDisplay.setText(jbtn8.getText());
				}else {
					enterNumber = jtxtDisplay.getText() + jbtn8.getText();
					jtxtDisplay.setText(enterNumber);
				}
			}
		});
		jbtn8.setFont(new Font("Tahoma", Font.PLAIN, 72));
		jbtn8.setBounds(113, 11, 93, 89);
		panel.add(jbtn8);
		
		JButton jbtn9 = new JButton("9");
		jbtn9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String enterNumber = jtxtDisplay.getText();
				if(enterNumber== "") {
					jtxtDisplay.setText(jbtn9.getText());
				}else {
					enterNumber = jtxtDisplay.getText() + jbtn9.getText();
					jtxtDisplay.setText(enterNumber);
				}
			}
		});
		jbtn9.setFont(new Font("Tahoma", Font.PLAIN, 72));
		jbtn9.setBounds(216, 11, 93, 89);
		panel.add(jbtn9);
		
		JButton jbtn4 = new JButton("4");
		jbtn4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String enterNumber = jtxtDisplay.getText();
				if(enterNumber== "") {
					jtxtDisplay.setText(jbtn4.getText());
				}else {
					enterNumber = jtxtDisplay.getText() + jbtn4.getText();
					jtxtDisplay.setText(enterNumber);
				}
			}
		});
		jbtn4.setFont(new Font("Tahoma", Font.PLAIN, 72));
		jbtn4.setBounds(10, 111, 93, 89);
		panel.add(jbtn4);
		
		JButton jbtn5 = new JButton("5");
		jbtn5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String enterNumber = jtxtDisplay.getText();
				if(enterNumber== "") {
					jtxtDisplay.setText(jbtn5.getText());
				}else {
					enterNumber = jtxtDisplay.getText() + jbtn5.getText();
					jtxtDisplay.setText(enterNumber);
				}
			}
		});
		jbtn5.setFont(new Font("Tahoma", Font.PLAIN, 72));
		jbtn5.setBounds(113, 111, 93, 89);
		panel.add(jbtn5);
		
		JButton jbtn6 = new JButton("6");
		jbtn6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String enterNumber = jtxtDisplay.getText();
				if(enterNumber== "") {
					jtxtDisplay.setText(jbtn6.getText());
				}else {
					enterNumber = jtxtDisplay.getText() + jbtn6.getText();
					jtxtDisplay.setText(enterNumber);
				}
			}
		});
		jbtn6.setFont(new Font("Tahoma", Font.PLAIN, 72));
		jbtn6.setBounds(216, 111, 93, 89);
		panel.add(jbtn6);
		
		JButton jbtn1 = new JButton("1");
		jbtn1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String enterNumber = jtxtDisplay.getText();
				if(enterNumber== "") {
					jtxtDisplay.setText(jbtn1.getText());
				}else {
					enterNumber = jtxtDisplay.getText() + jbtn1.getText();
					jtxtDisplay.setText(enterNumber);
				}
			}
		});
		jbtn1.setFont(new Font("Tahoma", Font.PLAIN, 72));
		jbtn1.setBounds(10, 211, 93, 89);
		panel.add(jbtn1);
		
		JButton jbtn2 = new JButton("2");
		jbtn2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String enterNumber = jtxtDisplay.getText();
				if(enterNumber== "") {
					jtxtDisplay.setText(jbtn2.getText());
				}else {
					enterNumber = jtxtDisplay.getText() + jbtn2.getText();
					jtxtDisplay.setText(enterNumber);
				}
			}
		});
		jbtn2.setFont(new Font("Tahoma", Font.PLAIN, 72));
		jbtn2.setBounds(113, 211, 93, 89);
		panel.add(jbtn2);
		
		JButton jbtn3 = new JButton("3");
		jbtn3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String enterNumber = jtxtDisplay.getText();
				if(enterNumber== "") {
					jtxtDisplay.setText(jbtn3.getText());
				}else {
					enterNumber = jtxtDisplay.getText() + jbtn3.getText();
					jtxtDisplay.setText(enterNumber);
				}
			}
		});
		jbtn3.setFont(new Font("Tahoma", Font.PLAIN, 72));
		jbtn3.setBounds(216, 211, 93, 89);
		panel.add(jbtn3);
		
		JButton jbtn0 = new JButton("0");
		jbtn0.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String enterNumber = jtxtDisplay.getText();
				if(enterNumber== "") {
					jtxtDisplay.setText(jbtn0.getText());
				}else {
					enterNumber = jtxtDisplay.getText() + jbtn0.getText();
					jtxtDisplay.setText(enterNumber);
				}
			}
		});
		jbtn0.setFont(new Font("Tahoma", Font.PLAIN, 72));
		jbtn0.setBounds(10, 311, 93, 89);
		panel.add(jbtn0);
		
		JButton jbtn = new JButton(".");
		jbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(! jtxtDisplay.getText().contains(".")) {
					jtxtDisplay.setText(jtxtDisplay.getText()+jbtn.getText());
				}
				
			}
		});
		jbtn.setFont(new Font("Tahoma", Font.PLAIN, 72));
		jbtn.setBounds(113, 311, 93, 89);
		panel.add(jbtn);
		
		JButton jbtnC = new JButton("C");
		jbtnC.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				jtxtDisplay.setText(null);
				jtxtChange.setText(null);
			}
		});
		jbtnC.setFont(new Font("Tahoma", Font.PLAIN, 72));
		jbtnC.setBounds(216, 311, 93, 89);
		panel.add(jbtnC);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new BevelBorder(BevelBorder.LOWERED, null, null, null, null));
		panel_1.setBounds(827, 11, 597, 423);
		frame.getContentPane().add(panel_1);
		panel_1.setLayout(null);
		
		JButton btnNewButton_3 = new JButton("7");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNewButton_3.setFont(new Font("Tahoma", Font.PLAIN, 72));
		btnNewButton_3.setBounds(451, 11, 136, 124);
		panel_1.add(btnNewButton_3);
		
		JButton btnNewButton_3_1 = new JButton("7");
		btnNewButton_3_1.setFont(new Font("Tahoma", Font.PLAIN, 72));
		btnNewButton_3_1.setBounds(451, 147, 136, 124);
		panel_1.add(btnNewButton_3_1);
		
		JButton btnNewButton_3_1_1 = new JButton("7");
		btnNewButton_3_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNewButton_3_1_1.setFont(new Font("Tahoma", Font.PLAIN, 72));
		btnNewButton_3_1_1.setBounds(451, 282, 136, 124);
		panel_1.add(btnNewButton_3_1_1);
		
		JButton jbtnCoffee3 = new JButton("7");
		jbtnCoffee3.setIcon(new ImageIcon("C:\\Users\\ASUS\\Downloads\\6.png"));
		jbtnCoffee3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double priceOfItem = 1000;
				DefaultTableModel model = (DefaultTableModel) table.getModel();
				model.addRow(new Object[] {"Coffee 3", "1", priceOfItem});
				itemCost();
			}
		});
		jbtnCoffee3.setFont(new Font("Tahoma", Font.PLAIN, 72));
		jbtnCoffee3.setBounds(305, 11, 136, 124);
		panel_1.add(jbtnCoffee3);
		
		JButton btnNewButton_3_1_2 = new JButton("7");
		btnNewButton_3_1_2.setFont(new Font("Tahoma", Font.PLAIN, 72));
		btnNewButton_3_1_2.setBounds(305, 147, 136, 124);
		panel_1.add(btnNewButton_3_1_2);
		
		JButton btnNewButton_3_1_1_1 = new JButton("7");
		btnNewButton_3_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 72));
		btnNewButton_3_1_1_1.setBounds(305, 282, 136, 124);
		panel_1.add(btnNewButton_3_1_1_1);
		
		JButton jbtnCoffee2 = new JButton("7");
		jbtnCoffee2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double priceOfItem = 2000;
				DefaultTableModel model = (DefaultTableModel) table.getModel();
				model.addRow(new Object[] {"Coffee 2", "1", priceOfItem});
				itemCost();
			}
		});
		jbtnCoffee2.setIcon(new ImageIcon("C:\\Users\\ASUS\\Downloads\\2.png"));
		jbtnCoffee2.setFont(new Font("Tahoma", Font.PLAIN, 72));
		jbtnCoffee2.setBounds(157, 11, 136, 124);
		panel_1.add(jbtnCoffee2);
		
		JButton btnNewButton_3_1_2_1 = new JButton("7");
		btnNewButton_3_1_2_1.setFont(new Font("Tahoma", Font.PLAIN, 72));
		btnNewButton_3_1_2_1.setBounds(157, 147, 136, 124);
		panel_1.add(btnNewButton_3_1_2_1);
		
		JButton btnNewButton_3_1_1_1_1 = new JButton("7");
		btnNewButton_3_1_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 72));
		btnNewButton_3_1_1_1_1.setBounds(157, 282, 136, 124);
		panel_1.add(btnNewButton_3_1_1_1_1);
		
		JButton jbtnCoffee1 = new JButton("");
		jbtnCoffee1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double priceOfItem = 1500;
				DefaultTableModel model = (DefaultTableModel) table.getModel();
				model.addRow(new Object[] {"Coffee 1", "1", priceOfItem});
				itemCost();
				
			}
		});
		jbtnCoffee1.setIcon(new ImageIcon("C:\\Users\\ASUS\\Downloads\\3.png"));
		jbtnCoffee1.setFont(new Font("Tahoma", Font.PLAIN, 72));
		jbtnCoffee1.setBounds(11, 11, 136, 124);
		panel_1.add(jbtnCoffee1);
		
		JButton btnNewButton_3_1_2_1_1 = new JButton("7");
		btnNewButton_3_1_2_1_1.setFont(new Font("Tahoma", Font.PLAIN, 72));
		btnNewButton_3_1_2_1_1.setBounds(11, 147, 136, 124);
		panel_1.add(btnNewButton_3_1_2_1_1);
		
		JButton btnNewButton_3_1_1_1_1_1 = new JButton("7");
		btnNewButton_3_1_1_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 72));
		btnNewButton_3_1_1_1_1_1.setBounds(11, 282, 136, 124);
		panel_1.add(btnNewButton_3_1_1_1_1_1);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBorder(new BevelBorder(BevelBorder.LOWERED, null, null, null, null));
		panel_2.setBounds(10, 505, 1414, 245);
		frame.getContentPane().add(panel_2);
		panel_2.setLayout(null);
		
		JPanel panel_3 = new JPanel();
		panel_3.setBorder(new BevelBorder(BevelBorder.LOWERED, null, null, null, null));
		panel_3.setBounds(10, 11, 454, 219);
		panel_2.add(panel_3);
		panel_3.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Tax");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 32));
		lblNewLabel.setBounds(10, 14, 86, 39);
		panel_3.add(lblNewLabel);
		
		jtxtTax = new JTextField();
		jtxtTax.setFont(new Font("Tahoma", Font.BOLD, 32));
		jtxtTax.setBounds(205, 11, 239, 42);
		panel_3.add(jtxtTax);
		jtxtTax.setColumns(10);
		
		JLabel lblSubTotal = new JLabel("Sub Total");
		lblSubTotal.setFont(new Font("Tahoma", Font.BOLD, 32));
		lblSubTotal.setBounds(10, 85, 169, 39);
		panel_3.add(lblSubTotal);
		
		jtxtSubTotal = new JTextField();
		jtxtSubTotal.setFont(new Font("Tahoma", Font.BOLD, 32));
		jtxtSubTotal.setColumns(10);
		jtxtSubTotal.setBounds(205, 82, 239, 42);
		panel_3.add(jtxtSubTotal);
		
		JLabel lblNewLabel_1_1 = new JLabel("Total");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.BOLD, 32));
		lblNewLabel_1_1.setBounds(10, 158, 86, 39);
		panel_3.add(lblNewLabel_1_1);
		
		jtxtTotal = new JTextField();
		jtxtTotal.setFont(new Font("Tahoma", Font.BOLD, 32));
		jtxtTotal.setColumns(10);
		jtxtTotal.setBounds(205, 155, 239, 42);
		panel_3.add(jtxtTotal);
		
		JPanel panel_3_1 = new JPanel();
		panel_3_1.setLayout(null);
		panel_3_1.setBorder(new BevelBorder(BevelBorder.LOWERED, null, null, null, null));
		panel_3_1.setBounds(480, 11, 454, 219);
		panel_2.add(panel_3_1);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("Change");
		lblNewLabel_1_1_1.setFont(new Font("Tahoma", Font.BOLD, 32));
		lblNewLabel_1_1_1.setBounds(10, 158, 139, 39);
		panel_3_1.add(lblNewLabel_1_1_1);
		
		jtxtChange = new JTextField();
		jtxtChange.setFont(new Font("Tahoma", Font.BOLD, 32));
		jtxtChange.setColumns(10);
		jtxtChange.setBounds(205, 155, 239, 42);
		panel_3_1.add(jtxtChange);
		
		jtxtDisplay = new JTextField();
		jtxtDisplay.setFont(new Font("Tahoma", Font.BOLD, 32));
		jtxtDisplay.setColumns(10);
		jtxtDisplay.setBounds(205, 79, 239, 42);
		panel_3_1.add(jtxtDisplay);
		
		JLabel lblDisplayCash = new JLabel("Cash");
		lblDisplayCash.setFont(new Font("Tahoma", Font.BOLD, 32));
		lblDisplayCash.setBounds(10, 82, 187, 39);
		panel_3_1.add(lblDisplayCash);
		
		JLabel lblPayMethod = new JLabel("Pay Method");
		lblPayMethod.setFont(new Font("Tahoma", Font.BOLD, 32));
		lblPayMethod.setBounds(10, 11, 196, 39);
		panel_3_1.add(lblPayMethod);
		
		JComboBox jcboPayment = new JComboBox();
		jcboPayment.setModel(new DefaultComboBoxModel(new String[] {"", "Cash", "Visa Card", "Master Card"}));
		jcboPayment.setBounds(205, 11, 239, 39);
		panel_3_1.add(jcboPayment);
		
		JPanel panel_3_1_1 = new JPanel();
		panel_3_1_1.setLayout(null);
		panel_3_1_1.setBorder(new BevelBorder(BevelBorder.LOWERED, null, null, null, null));
		panel_3_1_1.setBounds(950, 11, 454, 219);
		panel_2.add(panel_3_1_1);
		
		JButton jbtnPay = new JButton("Pay");
		jbtnPay.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(jcboPayment.getSelectedItem().equals("Cash")) {
					Change();
				}else {
					jtxtChange.setText(null);
					jtxtBarcode.setText(null);
				}
			}
		});
		jbtnPay.setFont(new Font("Tahoma", Font.BOLD, 24));
		jbtnPay.setBounds(10, 11, 138, 84);
		panel_3_1_1.add(jbtnPay);
		
		JButton jbtnPrint = new JButton("Print");
		jbtnPrint.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				MessageFormat header = new MessageFormat("Printing in progress");
				MessageFormat footer = new MessageFormat("Page {0, number, integer}");
				try {
					table.print(JTable.PrintMode.NORMAL, header, footer);
				}catch(java.awt.print.PrinterException ex) {
					System.err.format("No Printer Found", ex.getMessage());
				}
			}
		});
		jbtnPrint.setFont(new Font("Tahoma", Font.BOLD, 24));
		jbtnPrint.setBounds(158, 11, 138, 84);
		panel_3_1_1.add(jbtnPrint);
		
		JButton jbtnReset = new JButton("Reset");
		jbtnReset.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				jtxtBarcode.setText(null);
				jtxtChange.setText(null);
				jtxtTax.setText(null);
				jtxtSubTotal.setText(null);
				jtxtTotal.setText(null);
				jtxtBarcode.setText(null);
				
				DefaultTableModel RecordTable = (DefaultTableModel) table.getModel();
				RecordTable.setRowCount(0);
			}
		});
		jbtnReset.setFont(new Font("Tahoma", Font.BOLD, 24));
		jbtnReset.setBounds(302, 11, 138, 84);
		panel_3_1_1.add(jbtnReset);
		
		JButton jbtnRemove = new JButton("Remove Item");
		jbtnRemove.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DefaultTableModel model = (DefaultTableModel) table.getModel();
				int removeItem = table.getSelectedRow();
				if(removeItem >=0) {
					model.removeRow(removeItem);
				}
				itemCost();
				if(jcboPayment.getSelectedItem().equals("Cash")) {
					Change();
				}else {
					jtxtChange.setText(null);
					jtxtBarcode.setText(null);
				}
				
			}
		});
		jbtnRemove.setFont(new Font("Tahoma", Font.BOLD, 24));
		jbtnRemove.setBounds(10, 116, 211, 84);
		panel_3_1_1.add(jbtnRemove);
		
		JButton jbtnExit = new JButton("Exit");
		jbtnExit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frame = new JFrame("Exit");
				if(JOptionPane.showConfirmDialog(frame, "Confirm if you want to exit","POS", JOptionPane.YES_NO_OPTION)== JOptionPane.YES_NO_OPTION) {
					System.exit(0);
				}
			}
		});
		jbtnExit.setFont(new Font("Tahoma", Font.BOLD, 24));
		jbtnExit.setBounds(233, 116, 211, 84);
		panel_3_1_1.add(jbtnExit);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(339, 11, 478, 423);
		frame.getContentPane().add(scrollPane);
		
		table = new JTable();
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Items", "Qty", "Amount"
			}
		));
		table.getColumnModel().getColumn(0).setPreferredWidth(125);
		table.getColumnModel().getColumn(0).setMinWidth(125);
		table.getColumnModel().getColumn(1).setPreferredWidth(60);
		scrollPane.setViewportView(table);
		
		jtxtBarcode = new JTextField();
		jtxtBarcode.setHorizontalAlignment(SwingConstants.CENTER);
		jtxtBarcode.setFont(new Font("C39HrP24DhTt", Font.BOLD, 40));
		jtxtBarcode.setBounds(20, 436, 1404, 58);
		frame.getContentPane().add(jtxtBarcode);
		jtxtBarcode.setColumns(10);
	}
}
