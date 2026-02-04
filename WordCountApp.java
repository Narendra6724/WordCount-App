import javax.swing.*;
 import java.awt.event.ActionEvent;
 import java.awt.event.ActionListener; 
public class WordCountApp {
 public static void main(String[] args) {
 JFrame frame = new JFrame("Word Count Application"); 
JTextArea textArea = new JTextArea(50, 50); 
JButton countButton = new JButton("Count Words"); 
JLabel resultLabel = new JLabel("Word Count: 0"); countButton.addActionListener(new ActionListener() { 
@Override 
public void actionPerformed(ActionEvent e) {
 String text = textArea.getText();
 int wordCount = text.split("\\s+").length; resultLabel.setText("Word Count: " + wordCount);
 } 
});
 JPanel panel = new JPanel();
 panel.add(new JScrollPane(textArea));
 panel.add(countButton);
 panel.add(resultLabel); 

frame.add(panel); 
frame.pack(); frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); frame.setVisible(true);
 }
}