import java.awt.*;
class FrameComponents extends Frame
{
  FrameComponents(String title)
  { 
  super(title);
  // Setting it to FlowLayout
  setLayout(new FlowLayout());

    // Creating Labels
  Label one = new Label("One");
  Label two = new Label("Two");
  Label three = new Label("Three");
  // add labels to applet window
  add(one);
  add(two);
  add(three); 
  
  Button yes, no, maybe;
  yes = new Button("Yes");
  no = new Button("No");
  maybe = new Button("Undecided");
  add(yes);
  add(no);
  add(maybe);
  

  // Empty TextField
  TextField tf1,tf2,tf3,tf4,tf5;
  tf1=new TextField();
  add(tf1);
  // specifying num of chars
  tf2=new TextField(10);
  add(tf2); 
  // default text
  tf3=new TextField("default text");
  add(tf3);
  tf4=new TextField(10);
  tf4.setEchoChar('$');
  add(tf4);
  tf5=new TextField(12);
  tf5.setEditable(false);
  add(tf5);

  setSize(300,300);   
  setVisible(true);
  
  }
 public static void main(String args[])
 {
   FrameComponents window = new FrameComponents("ALL");
 } }

