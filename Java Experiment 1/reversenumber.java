import java.util.Scanner;

class reversenumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int no;
        System.out.println("enter no: ");
        no = input.nextInt();

        int lastno = no % 10;
        int num = no / 10;
        int mid = num % 10;
        int top = num / 10;

        System.out.println("after reversing " + lastno + mid + top);
        System.out.println("APOORAV 24CSU327");
    }
}
