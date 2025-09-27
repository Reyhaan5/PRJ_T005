import java.awt.*;
class TextFieldDemo extends Frame
{
  TextFieldDemo()
  { 
// Setting it to FlowLayout
  setLayout(new FlowLayout());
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
   TextFieldDemo window = new TextFieldDemo();
 } }
