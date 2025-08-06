import javax.swing.*;
import javax.swing.ImageIcon.*;
import java.awt.*;
import java.awt.event.*;
class Button_Image implements ActionListener
{
static JFrame frame;
public static void main(String[] args)
{
frame=new JFrame("image on click");
frame.setSize(1000,1000);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.getContentPane().setBackground(Color.white);
frame.setLayout(new FlowLayout());
JButton button=new JButton("Display");
frame.add(button);
Button_Image obj=new Button_Image();
button.addActionListener(obj);
frame.setVisible(true);
}
public void actionPerformed(ActionEvent e)
{
ImageIcon icon=new ImageIcon("download.jpeg");
ImageIcon icon1=new ImageIcon("download.jpeg");
JLabel label=new JLabel(icon);
JLabel label1=new JLabel(icon1);
frame.add(label);
frame.pack();
frame.setSize(1000,1000);
frame.add(label1);
frame.pack();
frame.setSize(1000,1000);
}
}
