import java.util.*;
class HasARelationFrame
{
	Frame F;
	HasARelation(String Title){
		F = new Frame();
		F.setSize(300, 300);
		F.setVisible(true);
	}
	public static void main(String[] args) {
		HasARelationFrame = new HasARelationFrame("Hello");
	}
}