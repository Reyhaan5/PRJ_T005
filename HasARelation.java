import java.awt.*;
class HasARelation
{
	Frame F;
	HasARelation(String Title){
		F = new Frame(Title);
		F.setSize(300, 300);
		F.setVisible(true);
	}
	public static void main(String[] args) {
		HasARelation window = new HasARelation("Hello");
	}
}