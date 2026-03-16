package LinkedList.POLY;

/**
 * A term contains the coefficient and the power of x.
 */
public class Term implements Comparable<Term> {
	private int coeff;
	private int degree;

	/**
	 * Construct a Term object.
	 * 
	 * @param c
	 *            the coefficient
	 * @param d
	 *            the degree
	 */
	public Term(int c, int d) {
		coeff = c;
		degree = d;
	}

	/**
	 * Adds a term. Assumes that powers are equal
	 * 
	 * @param other
	 *            the other term
	 * @return the new term after addition
	 * 
	 */

	public static Term add(Term a, Term b) {
		int newCoeff = a.getCoeff() + b.getCoeff();
		int newDegree = a.getDegree();
		return new Term(newCoeff, newDegree);
	}

	/**
	 * Multiplies a term.
	 * 
	 * @param other
	 *            the other term
	 * @return the new term after mulitiplicat
	 * 
	 */

	public static Term multiply(Term a, Term b) {
		int newCoeff = a.getCoeff() * b.getCoeff();
		int newDegree = a.getDegree() + b.getDegree();
		return new Term(newCoeff, newDegree);
	}

	public String toString() {
		return coeff + "x^" + degree;
	}

	/**
	 * Adds a coefficient.
	 * 
	 * @param c
	 *            the coefficient to add
	 */
	// public void add(double c)
	{
		// coeff += c;
	}

	/**
	 * Gets the coefficient.
	 * 
	 * @return the coefficient
	 */
	public int getCoeff() {
		return coeff;
	}

	/**
	 * Gets the degree.
	 * 
	 * @return the degree
	 */
	public int getDegree() {
		return degree;
	}

	public int compareTo(Term other) {
		return this.getDegree() - (other).getDegree();
	}
	
	public static void main(String[] args) {
		Term p = new Term(3, 5);
		Term q = new Term(2, 5);
		Term r = new Term(4, 6);
		System.out.println(p);
		System.out.println(Term.add(p, q));
		System.out.println(Term.multiply(q, r));
		System.out.println(p.compareTo(r));

	}

}
