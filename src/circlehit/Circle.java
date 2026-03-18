package circlehit;
/**
 * @immutable
 * Stelt een onwijzigbaar cirkel voor met een centrum een een straal in een 2D-assenstelsel.
 */
public final class Circle {
	public Point centrum;
	public int straal;
	public Circle(Point centrum, int straal) {
		this.centrum = centrum;
		this.straal = straal;
	}
}
