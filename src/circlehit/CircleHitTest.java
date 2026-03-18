package circlehit;
//Precondities van subklassen mogen niet strenger zijn dan die van de superklasse
public abstract class CircleHitTest {
	/**
	 * @pre | circle != null
	 * @pre | punt != null
	 * wat is de postconditie ? We kunnen hier nog niet weten welke van de contains functies gebruikt gaat worden.
	 * 
	 */
	public abstract boolean containsPoint(Circle circle, Point punt);
}
