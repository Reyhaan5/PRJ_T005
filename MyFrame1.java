import java.util.*;
import java.awt.Frame;
public class MyFrame1 extends Frame{
	MyFrame1(String Title)
	{
		super(Title);
		setSize(300, 300);
		this.setVisible(true);
	}
	public static void main(String[] args) {
		MyFrame1 window = new MyFrame1("Hello to My First Frame");
	}
}