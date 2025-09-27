import java.awt.*;
class ButtonDemoFrame extends Frame
{
  ButtonDemoFrame(String title)
  {  super(title);  
// Setting it to FlowLayout
  setLayout(new FlowLayout());
  Button yes, no, maybe;
  yes = new Button("Yes");
  no = new Button("No");
  maybe = new Button("Undecided");
  add(yes);
  add(no);
  add(maybe);
  setSize(300,300);   
  setVisible(true);
  }
 public static void main(String args[])
 {
   ButtonDemoFrame window = new ButtonDemoFrame("Button Demo Frame");
 } }
