package LinkedList.Project;
import java.util.ListIterator;
import java.util.LinkedList;

public class RemoveNonPrime {
    public LinkedList<Integer> numberList(int n) {

        LinkedList<Integer> one = new LinkedList<Integer>();
        for (int x = 0; x <= n; x++)
            one.add(x);
        return one;

    }

public LinkedList<Integer> removeNonPrimes(LinkedList<Integer> input1){
    ListIterator<Integer> it = input1.listIterator();

    while(it.hasNext()){
        int num = it.next();

        if(!isPrime(num)){
            it.remove();
        }
    }
    return input1;
}

private boolean isPrime(int x){
    if(x <= 1) return false;
    if(x == 2) return true;
    if(x % 2 == 0) return false;

    for(int i = 3; i <= Math.sqrt(x); i += 2){
        if(x % i == 0) return false;
    }
    return true;
}

}
