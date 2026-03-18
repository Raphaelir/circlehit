package circlehit;
//Postcondities van subklassen mogen niet zwakker zijn dan die van de superklasse
public class FastCircleHitTest extends CircleHitTest {
//Contractueel
	
	/**
	 * @Override
	 * @pre | circle != null
	 * @pre | punt != null
	 * @post | result == circle.centrum.x-circle.straal <= punt.x && punt.x <= circle.centrum.x+circle.straal
			|	&& circle.centrum.y-circle.straal <= punt.y && punt.y <= circle.centrum.y+circle.straal
	 */
	public boolean containsPoint(Circle circle, Point punt) {
		return circle.centrum.x-circle.straal <= punt.x && punt.x <= circle.centrum.x+circle.straal
				&& circle.centrum.y-circle.straal <= punt.y && punt.y <= circle.centrum.y+circle.straal;
	}
}
