package LinkedList.POLY;

public class PolynomialTester {
	public static void main(String[] args) {
		Polynomial p = new Polynomial();
		p.insertTerm(3, 4);
		p.insertTerm(-2, 0);
		p.insertTerm(-2, 0);
		p.insertTerm(1, 3);
		p.insertTerm(-7, 4);
		p.insertTerm(-1, 3);
		p.insertTerm(7, 2);
		p.insertTerm(-7, 1);
		p.insertTerm(7, 1);

		Polynomial q = new Polynomial();
		q.insertTerm(3, 3);
		q.insertTerm(-2, 1);
		q.insertTerm(-2, 4);
		q.insertTerm(1, 3);
		
		System.out.println("Polyynomial p");
		System.out.println(p);
		System.out.println("Polyynomial q");
		System.out.println(q);
		System.out.println("p+q");
		System.out.println(Polynomial.sum(p, q));
		System.out.println("p-q");
		System.out.println(Polynomial.difference(p, q));
		System.out.println("p*q");
		System.out.println(Polynomial.product(p, q));
		System.out.println("derivative of p");
		System.out.println(Polynomial.derivative(p));

	}

}
/*OUTPUT:
Polynomial p
-4x^4+7x^2-4
Polynomial q
-2x^4+4x^3-2x
p+q
-6x^4+4x^3+7x^2-2x-4
p-q
-2x^4-4x^3+7x^2+2x-4
p*p
8x^8-16x^7-14x^6+36x^5+8x^4-30x^3+8x
derivative of p
-16x^3+14x
*/
