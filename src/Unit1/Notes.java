public class Notes{
public static void run (int x) {
  System.out.println(x);
    if (x<5)
    run(x+1);
   
}
    public static void main(String[] args){
  run( 1 );
    }

}



// fun 5 = fun3 + 5 
// fun 3 = fun(1) + 3


//fun 4,3 = 