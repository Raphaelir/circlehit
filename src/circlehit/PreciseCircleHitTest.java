package circlehit;
//Postcondities van subklassen mogen niet zwakker zijn dan die van de superklasse
public class PreciseCircleHitTest extends CircleHitTest {
	private double afstand(Point punt1, Point punt2) {
		int dx = punt1.x - punt2.x;
        int dy = punt1.y - punt2.y;
        return Math.sqrt(dx * dx + dy * dy);
	}
	/**
	 * @Override
	 * @throws IllegalArgumentException | circle == null
	 * @throws IllegalArgumentException | punt == null
	 * @post | result == (
	 *       |     Math.pow(punt.x - circle.centrum.x, 2) +
	 *       |     Math.pow(punt.y - circle.centrum.y, 2) <
	 *       |     Math.pow(circle.straal, 2)
	 *       | )
	 */
	public boolean containsPoint(Circle circle, Point punt) {
		if(circle == null)
			throw new IllegalArgumentException("Circle cannot be null");
		if(punt == null)
		throw new IllegalArgumentException("punt cannot be null");
		return afstand(circle.centrum,punt) <= circle.straal;
	}
}
