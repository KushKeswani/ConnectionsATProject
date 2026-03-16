	//Name:Kush Keswani
//Project Name: Polynomial
//Date:11/14/25





package LinkedList.POLY;

import java.util.LinkedList;
import java.util.ListIterator;

/**
   A polynomial made up of an ordered LinkList of terms.
*/
public class Polynomial
{
   private LinkedList<Term> terms;
   /**
      Construct a Polynomial object.
   */
   public Polynomial()
   { 
      terms = new LinkedList<Term>();
   }
   
   /**
   Returns the LinkList terms.
*/      
   public LinkedList<Term> getTerms()
   {
      return terms;
   }
   
//3. Returns the linked list of terms as a String
public String toString() {
	   if (terms.isEmpty()) return "0";

    String str = "";
    int index = 0;

    for (Term t : terms) {
        int coeff = t.getCoeff();
        int degree = t.getDegree();

        if (index == 0) {
            if (coeff < 0) {
                str += "-";
            }
        } else {
            if (coeff < 0) {
                str += " - ";
            } else {
                str += " + ";
            }
        }

        int absCoeff = Math.abs(coeff);

        if (!(absCoeff == 1 && degree != 0)) {
            str += absCoeff;
        }

        if (degree > 0) {
            str += "x";
            if (degree > 1) {
                str += "^" + degree;
            }
        }

        index++;
    }

    return str;
}

//4. Inserts a term in the polynomial in descending order. Note that it is called differently in main
//@param t the new Term
public void insertTerm(Term t) {
	if(t == null || t.getCoeff() == 0)
	{
		return;
	}

	ListIterator<Term> iterator = terms.listIterator();
	while(iterator.hasNext())
	{
		Term current = iterator.next();
		if(current.getDegree() == t.getDegree())
		{
			int updatedCoeff = current.getCoeff() + t.getCoeff();
			if(updatedCoeff == 0)
			{
				iterator.remove();
			}
			else
			{
				iterator.set(new Term(updatedCoeff, current.getDegree()));
			}
			return;
		}
		else if(current.getDegree() < t.getDegree())
		{
			iterator.previous();
			iterator.add(new Term(t.getCoeff(), t.getDegree()));
			return;
		}
	}

	terms.add(new Term(t.getCoeff(), t.getDegree()));
}

public void insertTerm(int coeff, int degree)
{
	insertTerm(new Term(coeff, degree));
}

//5. returns a new polynomial that is the sum of 2 other polynomials
//@param p, q the polynomials to be added
public static Polynomial sum(Polynomial p, Polynomial q){
	Polynomial result = new Polynomial();

	if(p != null)
	{
		for(Term term : p.getTerms())
		{
			result.insertTerm(term.getCoeff(), term.getDegree());
		}
	}

	if(q != null)
	{
		for(Term term : q.getTerms())
		{
			result.insertTerm(term.getCoeff(), term.getDegree());
		}
	}

	return result;
}

//6. returns a new polynomial that is the sum of 2 other polynomials
//@param p, q the polynomials to be subtracted (p-q)
public static Polynomial difference(Polynomial p, Polynomial q){
	Polynomial result = new Polynomial();

	if(p != null)
	{
		for(Term term : p.getTerms())
		{
			result.insertTerm(term.getCoeff(), term.getDegree());
		}
	}

	if(q != null)
	{
		for(Term term : q.getTerms())
		{
			result.insertTerm(-term.getCoeff(), term.getDegree());
		}
	}

	return result;
}

//7. returns a new polynomial that is the product of 2 other polynomials
//@param p, q the polynomials to be multiplied
public static Polynomial product(Polynomial p, Polynomial q){
	Polynomial result = new Polynomial();
	
	if(p == null || q == null || p.getTerms().isEmpty() || q.getTerms().isEmpty()) {
		return result;
	}
	
	for(Term termP : p.getTerms()) {
		for(Term termQ : q.getTerms()) {
			Term product = Term.multiply(termP, termQ);
			result.insertTerm(product);
		}
	}
	
	return result;
}

//8. returns a new polynomial that is the derivative of the Polynomial p
//@param Polynomial p
public static Polynomial derivative(Polynomial p){
	Polynomial result = new Polynomial();
	
	if(p == null || p.getTerms().isEmpty()) {
		return result;
	}
	

	for(Term term : p.getTerms()) {
		int coeff = term.getCoeff();
		int degree = term.getDegree();
		
		if(degree > 0) {
			int newCoeff = coeff * degree;
			int newDegree = degree - 1;
			result.insertTerm(newCoeff, newDegree);
		}
	}
	
	return result;
}
}
      
