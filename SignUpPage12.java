// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.mycompany.precfms;

import com.toedter.calendar.JDateChooser;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.GroupLayout.Alignment;
import org.netbeans.lib.awtextra.AbsoluteConstraints;
import org.netbeans.lib.awtextra.AbsoluteLayout;

public class SignUpPage extends JFrame {
   private static final Logger logger = Logger.getLogger(SignUpPage.class.getName());
   int id = 0;
   String fname;
   String lname;
   String uname;
   String password;
   String cpassword;
   String mnumber;
   Date dob;
   private JButton btnclear;
   private JButton btnlogin;
   private JButton btnsignup;
   private JLabel jLabel1;
   private JLabel jLabel2;
   private JLabel jLabel3;
   private JLabel jLabel4;
   private JLabel jLabel5;
   private JLabel jLabel6;
   private JLabel jLabel7;
   private JLabel jLabel8;
   private JPanel jPanel1;
   private JLabel lblcnumbererror;
   private JLabel lblcpassworderror;
   private JLabel lblpassworderror;
   private JTextField txtcnumber;
   private JPasswordField txtcpfield;
   private JDateChooser txtdob;
   private JTextField txtfname;
   private JTextField txtlname;
   private JPasswordField txtpfield;
   private JTextField txtuname;

   public SignUpPage() {
      this.initComponents();
   }

   int getId() {
      ResultSet rs = null;

      try {
         Class.forName("com.mysql.cj.jdbc.Driver");
         String url = "jdbc:mysql://localhost:3306/csfmsndatabase?zeroDateTimeBehavior=CONVERT_TO_NULL";
         Connection con = DriverManager.getConnection(url, "root", "Nikhil@6068");
         String sql = "select max(id) from signup";
         Statement pst = con.createStatement();

         for(rs = pst.executeQuery(sql); rs.next(); ++this.id) {
            this.id = rs.getInt(1);
         }
      } catch (Exception var6) {
         var6.printStackTrace();
      }

      return this.id;
   }

   private void initComponents() {
      this.jPanel1 = new JPanel();
      this.jLabel1 = new JLabel();
      this.jLabel2 = new JLabel();
      this.jLabel3 = new JLabel();
      this.jLabel4 = new JLabel();
      this.jLabel5 = new JLabel();
      this.jLabel6 = new JLabel();
      this.jLabel7 = new JLabel();
      this.jLabel8 = new JLabel();
      this.txtcnumber = new JTextField();
      this.txtfname = new JTextField();
      this.txtlname = new JTextField();
      this.txtuname = new JTextField();
      this.txtcpfield = new JPasswordField();
      this.txtpfield = new JPasswordField();
      this.txtdob = new JDateChooser();
      this.btnlogin = new JButton();
      this.btnsignup = new JButton();
      this.btnclear = new JButton();
      this.lblpassworderror = new JLabel();
      this.lblcpassworderror = new JLabel();
      this.lblcnumbererror = new JLabel();
      this.setDefaultCloseOperation(3);
      this.getContentPane().setLayout(new AbsoluteLayout());
      this.jPanel1.setBackground(new Color(0, 255, 255));
      this.jLabel1.setBackground(new Color(255, 0, 51));
      this.jLabel1.setFont(new Font("Segoe UI", 1, 24));
      this.jLabel1.setForeground(new Color(255, 0, 0));
      this.jLabel1.setText("Sign Up");
      GroupLayout jPanel1Layout = new GroupLayout(this.jPanel1);
      this.jPanel1.setLayout(jPanel1Layout);
      jPanel1Layout.setHorizontalGroup(jPanel1Layout.createParallelGroup(Alignment.LEADING).addGroup(jPanel1Layout.createSequentialGroup().addGap(241, 241, 241).addComponent(this.jLabel1, -2, 88, -2).addContainerGap(271, 32767)));
      jPanel1Layout.setVerticalGroup(jPanel1Layout.createParallelGroup(Alignment.LEADING).addGroup(jPanel1Layout.createSequentialGroup().addGap(22, 22, 22).addComponent(this.jLabel1, -2, 54, -2).addContainerGap(24, 32767)));
      this.getContentPane().add(this.jPanel1, new AbsoluteConstraints(0, 0, 600, -1));
      this.jLabel2.setFont(new Font("Segoe UI", 1, 14));
      this.jLabel2.setForeground(new Color(0, 0, 255));
      this.jLabel2.setText("Contact Number");
      this.getContentPane().add(this.jLabel2, new AbsoluteConstraints(60, 450, 120, 40));
      this.jLabel3.setFont(new Font("Segoe UI", 1, 14));
      this.jLabel3.setForeground(new Color(0, 0, 255));
      this.jLabel3.setText("First Name");
      this.getContentPane().add(this.jLabel3, new AbsoluteConstraints(90, 150, 80, 40));
      this.jLabel4.setFont(new Font("Segoe UI", 1, 14));
      this.jLabel4.setForeground(new Color(0, 0, 255));
      this.jLabel4.setText("Last Name");
      this.getContentPane().add(this.jLabel4, new AbsoluteConstraints(90, 200, 70, 40));
      this.jLabel5.setFont(new Font("Segoe UI", 1, 14));
      this.jLabel5.setForeground(new Color(0, 0, 255));
      this.jLabel5.setText("User Name");
      this.getContentPane().add(this.jLabel5, new AbsoluteConstraints(90, 250, 80, 40));
      this.jLabel6.setFont(new Font("Segoe UI", 1, 14));
      this.jLabel6.setForeground(new Color(0, 0, 255));
      this.jLabel6.setText("Password");
      this.getContentPane().add(this.jLabel6, new AbsoluteConstraints(100, 300, 70, 40));
      this.jLabel7.setFont(new Font("Segoe UI", 1, 14));
      this.jLabel7.setForeground(new Color(0, 0, 255));
      this.jLabel7.setText("Confirm Password");
      this.getContentPane().add(this.jLabel7, new AbsoluteConstraints(50, 350, 130, 40));
      this.jLabel8.setFont(new Font("Segoe UI", 1, 14));
      this.jLabel8.setForeground(new Color(0, 0, 255));
      this.jLabel8.setText("D.O.B.");
      this.getContentPane().add(this.jLabel8, new AbsoluteConstraints(120, 400, 50, 40));
      this.txtcnumber.setFont(new Font("Segoe UI", 1, 14));
      this.txtcnumber.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            SignUpPage.this.txtcnumberKeyPressed(evt);
         }

         public void keyReleased(KeyEvent evt) {
            SignUpPage.this.txtcnumberKeyReleased(evt);
         }

         public void keyTyped(KeyEvent evt) {
            SignUpPage.this.txtcnumberKeyTyped(evt);
         }
      });
      this.getContentPane().add(this.txtcnumber, new AbsoluteConstraints(200, 460, 120, -1));
      this.txtfname.setFont(new Font("Segoe UI", 1, 14));
      this.getContentPane().add(this.txtfname, new AbsoluteConstraints(200, 160, 120, -1));
      this.txtlname.setFont(new Font("Segoe UI", 1, 14));
      this.getContentPane().add(this.txtlname, new AbsoluteConstraints(200, 210, 120, -1));
      this.txtuname.setFont(new Font("Segoe UI", 1, 14));
      this.getContentPane().add(this.txtuname, new AbsoluteConstraints(200, 260, 120, -1));
      this.txtcpfield.setFont(new Font("Segoe UI", 1, 14));
      this.txtcpfield.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            SignUpPage.this.txtcpfieldActionPerformed(evt);
         }
      });
      this.getContentPane().add(this.txtcpfield, new AbsoluteConstraints(200, 360, 120, -1));
      this.txtpfield.setFont(new Font("Segoe UI", 1, 14));
      this.txtpfield.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            SignUpPage.this.txtpfieldKeyPressed(evt);
         }

         public void keyReleased(KeyEvent evt) {
            SignUpPage.this.txtpfieldKeyReleased(evt);
         }

         public void keyTyped(KeyEvent evt) {
            SignUpPage.this.txtpfieldKeyTyped(evt);
         }
      });
      this.getContentPane().add(this.txtpfield, new AbsoluteConstraints(200, 310, 120, -1));
      this.getContentPane().add(this.txtdob, new AbsoluteConstraints(200, 410, 140, 30));
      this.btnlogin.setFont(new Font("Segoe UI", 1, 18));
      this.btnlogin.setText("Login");
      this.btnlogin.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            SignUpPage.this.btnloginActionPerformed(evt);
         }
      });
      this.getContentPane().add(this.btnlogin, new AbsoluteConstraints(430, 540, 110, 40));
      this.btnsignup.setFont(new Font("Segoe UI", 1, 18));
      this.btnsignup.setText("Sign Up");
      this.btnsignup.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            SignUpPage.this.btnsignupActionPerformed(evt);
         }
      });
      this.getContentPane().add(this.btnsignup, new AbsoluteConstraints(60, 540, 110, 40));
      this.btnclear.setFont(new Font("Segoe UI", 1, 18));
      this.btnclear.setText("Clear");
      this.btnclear.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            SignUpPage.this.btnclearActionPerformed(evt);
         }
      });
      this.getContentPane().add(this.btnclear, new AbsoluteConstraints(240, 540, 110, 40));
      this.lblpassworderror.setFont(new Font("Segoe UI", 1, 18));
      this.lblpassworderror.setForeground(new Color(255, 0, 0));
      this.getContentPane().add(this.lblpassworderror, new AbsoluteConstraints(360, 310, 230, 30));
      this.lblcpassworderror.setFont(new Font("Segoe UI", 1, 18));
      this.lblcpassworderror.setForeground(new Color(255, 0, 0));
      this.getContentPane().add(this.lblcpassworderror, new AbsoluteConstraints(360, 360, 230, 30));
      this.lblcnumbererror.setFont(new Font("Segoe UI", 1, 18));
      this.lblcnumbererror.setForeground(new Color(255, 0, 0));
      this.getContentPane().add(this.lblcnumbererror, new AbsoluteConstraints(340, 460, 270, 30));
      this.pack();
   }

   private void txtcpfieldActionPerformed(ActionEvent evt) {
   }

   private void btnsignupActionPerformed(ActionEvent evt) {
      this.validation();
      if (this.validation()) {
         this.insertData();
      } else {
         JOptionPane.showMessageDialog(this, "Validation Issue.");
      }

   }

   private void txtpfieldKeyPressed(KeyEvent evt) {
      this.passwordCheck();
   }

   private void txtpfieldKeyReleased(KeyEvent evt) {
      this.passwordCheck();
   }

   private void txtpfieldKeyTyped(KeyEvent evt) {
      this.passwordCheck();
   }

   private void txtcnumberKeyPressed(KeyEvent evt) {
      this.mobileCheck();
   }

   private void txtcnumberKeyReleased(KeyEvent evt) {
      this.mobileCheck();
   }

   private void txtcnumberKeyTyped(KeyEvent evt) {
      this.mobileCheck();
   }

   private void btnloginActionPerformed(ActionEvent evt) {
      Login l1 = new Login();
      l1.show();
      this.dispose();
   }

   private void btnclearActionPerformed(ActionEvent evt) {
      this.txtfname.setText("");
      this.txtlname.setText("");
      this.txtuname.setText("");
      this.txtpfield.setText("");
      this.txtcpfield.setText("");
      this.txtcnumber.setText("");
   }

   void insertData() {
      SimpleDateFormat s1 = new SimpleDateFormat("yyyy-MM-dd");
      String dob1 = s1.format(this.dob);

      try {
         Class.forName("com.mysql.cj.jdbc.Driver");
         String url = "jdbc:mysql://localhost:3306/csfmsndatabase?zeroDateTimeBehavior=CONVERT_TO_NULL";
         Connection con = DriverManager.getConnection(url, "root", "Nikhil@6068");
         String sql = "insert into signup (id,fname,lname,uname,password,dob,cnumber) values(?,?,?,?,?,?,?)";
         PreparedStatement pst = con.prepareStatement(sql);
         pst.setInt(1, this.getId());
         pst.setString(2, this.fname);
         pst.setString(3, this.lname);
         pst.setString(4, this.uname);
         pst.setString(5, this.password);
         pst.setString(6, dob1);
         pst.setString(7, this.mnumber);
         int i = pst.executeUpdate();
         if (i > 0) {
            JOptionPane.showMessageDialog(this, "Record Inserted Succesfully ");
         } else {
            JOptionPane.showMessageDialog(this, "Record not Inserted Succesfully ");
         }
      } catch (Exception var8) {
         var8.printStackTrace();
      }

   }

   boolean validation() {
      this.fname = this.txtfname.getText();
      this.lname = this.txtlname.getText();
      this.uname = this.txtuname.getText();
      this.password = this.txtpfield.getText();
      this.cpassword = this.txtcpfield.getText();
      this.dob = this.txtdob.getDate();
      this.mnumber = this.txtcnumber.getText();
      if (this.fname.equals(" ")) {
         JOptionPane.showMessageDialog(this, "Please Enter First name...");
         return false;
      } else if (this.lname.equals(" ")) {
         JOptionPane.showMessageDialog(this, "Please Enter Last name...");
         return false;
      } else if (this.uname.equals(" ")) {
         JOptionPane.showMessageDialog(this, "Please Enter User name...");
         return false;
      } else if (this.password.equals(" ")) {
         JOptionPane.showMessageDialog(this, "Please Enter password...");
         return false;
      } else if (this.cpassword.equals(" ")) {
         JOptionPane.showMessageDialog(this, "Please Enter Confirm Password...");
         return false;
      } else if (this.dob.equals((Object)null)) {
         JOptionPane.showMessageDialog(this, "Please Enter Date of Birth...");
         return false;
      } else if (this.mnumber.equals(" ")) {
         JOptionPane.showMessageDialog(this, "Please Enter Mobile number...");
         return false;
      } else {
         return true;
      }
   }

   void passwordCheck() {
      this.password = this.txtpfield.getText();
      if (this.password.length() >= 8) {
         this.lblpassworderror.setText(" ");
      } else {
         this.lblpassworderror.setText("Enter 8 Digit Password.");
      }

   }

   void mobileCheck() {
      this.mnumber = this.txtcnumber.getText();
      if (this.mnumber.length() == 10) {
         this.lblcnumbererror.setText("");
      } else {
         this.lblcnumbererror.setText("Enter 10 digit contact Number.");
      }

   }

   public static void main(String[] args) {
      try {
         UIManager.LookAndFeelInfo[] var1 = UIManager.getInstalledLookAndFeels();
         int var2 = var1.length;

         for(int var3 = 0; var3 < var2; ++var3) {
            UIManager.LookAndFeelInfo info = var1[var3];
            if ("Nimbus".equals(info.getName())) {
               UIManager.setLookAndFeel(info.getClassName());
               break;
            }
         }
      } catch (UnsupportedLookAndFeelException | ReflectiveOperationException var5) {
         logger.log(Level.SEVERE, (String)null, var5);
      }

      EventQueue.invokeLater(() -> {
         (new SignUpPage()).setVisible(true);
      });
   }
}
