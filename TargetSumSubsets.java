
import java.util.Scanner;

class TargetSumSubsets
{
    public static void printTargetSumSubsets(int arr[], int idx, String set, int sum, int tar)
    {
        // Base condition
        if (idx == arr.length)
        {
            if (sum == tar)
            {
                System.out.println(set + ".");
            }
            return;
        }

        // Include the current element
        printTargetSumSubsets(arr, idx + 1,
                set + arr[idx] + ", ", sum + arr[idx], tar);

        // Exclude the current element
        printTargetSumSubsets(arr, idx + 1,
                set, sum, tar);
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the target sum: ");
        int tar = sc.nextInt();

        System.out.println("Target Sum Subsets:");

        printTargetSumSubsets(arr, 0, "", 0, tar);
    }
}
