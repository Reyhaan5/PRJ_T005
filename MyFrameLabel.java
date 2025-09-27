import java.awt.*;
class MyFrameLabel extends Frame {
  MyFrameLabel(String title)
  {  
  //call the superclass constructor 
  super(title);  // This will set the title of frame can be done by setTitle() also
  // The default layout manager for Frame is BorderLayout 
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
  setSize(300,300);   
  setVisible(true);
  }
 public static void main(String args[])
 {
   MyFrameLabel window = new MyFrameLabel("Hello My First Frame");
 } }

