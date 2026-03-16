package DONOW;

public class tower {
    public static int hanoi(int disks) {
return (int) Math.pow(2,disks)-1;

    }

    public static void main(String[] args) {
        System.out.println(hanoi(10));
    }
}
