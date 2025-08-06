import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.time.LocalTime;
public class TimeGreetingApp{
public static void main(String[] args)
{
JFrame frame=new JFrame("Greeting Based on time");
frame.setSize(300,200);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setLayout(new FlowLayout());
JButton greetButton=new JButton("Greet me");
JLabel greetingLabel=new JLabel("click the button!");

greetButton.addActionListener(new ActionListener()
{
public void actionPerformed(ActionEvent e)
{
LocalTime CurrentTime=LocalTime.now();
int hour=CurrentTime.getHour();
String greeting;
if(hour>=5 && hour<12)
{
greeting ="Good Mornig";
}
else if(hour>=12 && hour<17){
greeting="goodAfternoon";
}
else{
greeting="good Evening";
}
greetingLabel.setText(greeting);

}
});
frame.add(greetButton);
frame.add(greetingLabel);
frame.setVisible(true);
}
}