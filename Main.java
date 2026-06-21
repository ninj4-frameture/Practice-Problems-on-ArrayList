import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array");
        // store user input
        int a = input.nextInt();
        ArrayList<Integer> al = new ArrayList<>();
        System.out.println("Enter the numbers in the arraylist");
        for (int i = 0; i < a; i++) {
            al.add(input.nextInt());
        }
        // reverse the array
        ArrayList<Integer> ans = reverse(al);
        // print out the reversed array
        System.out.println("Reversed Array:" + ans);
    }

    // reverse method
    static ArrayList<Integer> reverse(ArrayList<Integer> list) {
        // arraylist-store the reversed list
        ArrayList<Integer> ans = new ArrayList<>();
        // loop through the array and reverse it
        for (int i = list.size() - 1; i >= 0; i--) {
            ans.add(list.get(i));// add the reversed elements into the array
        }
        return ans; // return the reversed array
    }
}