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
      
      String res = "";
      ListIterator<Term> it = terms.listIterator();
      while (it.hasNext()) {
         Term t = it.next();
         int a = t.getCoeff();
         int b = t.getDegree();
         if (a > 0 && res.length() > 0) {
            res += "+";
         }
         if (b == 0) {
            res += a;
         }
         else if (b == 1) {
            res += a + "x";
         }
         else {
            res += a + "x^" + b;
         }
      }
      return res;
   }

//4. Inserts a term in the polynomial in descending order. Note that it is called differently in main
//@param t the new Term
   public void insertTerm(Term t) {
        int c = t.getCoeff();
        int d = t.getDegree();
      if (c == 0) {
        return;
      }
      ListIterator<Term> it = terms.listIterator();
      while (it.hasNext()) {
         Term current = it.next();

         if (current.getDegree() == d) {
            int newCoeff = current.getCoeff() + c;
            if (newCoeff == 0) it.remove();
            else it.set(new Term(newCoeff, d));
            return;
         }

         if (current.getDegree() < d) {
            it.previous();
            it.add(new Term(c, d));
            return;
         }
      }
      it.add(new Term(c, d)); 
   }

   public void insertTerm(int c, int d) {

      if (c == 0) {
        return;
      }
      ListIterator<Term> it = terms.listIterator();
      while (it.hasNext()) {
         Term current = it.next();

         if (current.getDegree() == d) {
            int newCoeff = current.getCoeff() + c;
            if (newCoeff == 0) it.remove();
            else it.set(new Term(newCoeff, d));
            return;
         }

         if (current.getDegree() < d) {
            it.previous();
            it.add(new Term(c, d));
            return;
         }
      }
      it.add(new Term(c, d)); 
   }

//5. returns a new polynomial that is the sum of 2 other polynomials
//@param p, q the polynomials to be added
   public static Polynomial sum(Polynomial p, Polynomial q){
      Polynomial result = new Polynomial();
      ListIterator<Term> itp = p.getTerms().listIterator();
      ListIterator<Term> itq = q.getTerms().listIterator();

      while (itp.hasNext()) {
         Term t = itp.next();
         result.insertTerm(t.getCoeff(), t.getDegree());
      }
      while (itq.hasNext()) {
         Term t = itq.next();
         result.insertTerm(t.getCoeff(), t.getDegree());
      }
      return result;
   }

//6. returns a new polynomial that is the sum of 2 other polynomials
//@param p, q the polynomials to be subtracted (p-q)
   public static Polynomial difference(Polynomial p, Polynomial q){
      Polynomial result = new Polynomial();
      ListIterator<Term> itp = p.getTerms().listIterator();
      ListIterator<Term> itq = q.getTerms().listIterator();

      while (itp.hasNext()) {
         Term t = itp.next();
         result.insertTerm(t.getCoeff(), t.getDegree());
      }
      while (itq.hasNext()) {
         Term t = itq.next();
         result.insertTerm(-t.getCoeff(), t.getDegree());
      }
      return result;
   }

//7. returns a new polynomial that is the product of 2 other polynomials
//@param p, q the polynomials to be multiplied
   public static Polynomial product(Polynomial p, Polynomial q){
      Polynomial result = new Polynomial();
      ListIterator<Term> itp = p.getTerms().listIterator();
      while (itp.hasNext()) {
         Term termP = itp.next();
         ListIterator<Term> itq = q.getTerms().listIterator();
         while (itq.hasNext()) {
            Term termQ = itq.next();
            result.insertTerm(termP.getCoeff() * termQ.getCoeff(), termP.getDegree() + termQ.getDegree());
         }
      }
      return result;
   }

//8. returns a new polynomial that is the derivative of the Polynomial p
//@param Polynomial p
   public static Polynomial derivative(Polynomial p){
      Polynomial result = new Polynomial();
      ListIterator<Term> it = p.getTerms().listIterator();
      while (it.hasNext()) {
         Term t = it.next();
         if (t.getDegree() > 0)
            result.insertTerm(t.getCoeff() * t.getDegree(), t.getDegree() - 1);
      }
      return result;
   }
}
