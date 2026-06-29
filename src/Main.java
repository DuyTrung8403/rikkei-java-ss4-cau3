import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng phần tử của mảng: ");
        int n = Integer.parseInt(sc.nextLine());
        int[] arr = new int[n];
        System.out.println("Nhập các phần tử của mảng");
        for (int i = 1; i <= n; i++) {
            System.out.printf("Phần tử thứ %d: ", i);
            arr[i - 1] = Integer.parseInt(sc.nextLine());
        }
        selectionSort(arr);
        System.out.println("Mảng sắp xếp sau khi giảm dần");
        System.out.println(Arrays.toString(arr));
        System.out.print("Nhập số cần tìm: ");
        int searchNumber = sc.nextInt();
        System.out.print("Tìm kiếm tuyến tính: ");
        linearSearch(arr, searchNumber);
        System.out.print("\nTìm kiếm nhị phân: ");
        binarySearch(arr, searchNumber);
        sc.close();
    }

    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int maxIndex = i;
            int maxValue = arr[i];
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] > maxValue) {
                    maxIndex = j;
                    maxValue = arr[j];
                }
            }
            if (maxIndex != i) {
                arr[maxIndex] = arr[i];
                arr[i] = maxValue;
            }
        }
    }

    public static void linearSearch(int[] arr, int numberSearch) {
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == numberSearch) {
                System.out.printf("Số %d có tại vị trí %d", numberSearch, i);
                return;
            }
        }
        System.out.printf("Không tìn thấy số %d trong mảng", numberSearch);
    }

    public static void binarySearch(int[] arr, int numberSearch) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == numberSearch) {
                System.out.printf("Số %d có tại vị trí %d", numberSearch, mid);
                return;
            }else if (arr[mid] < numberSearch) {
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }
        System.out.printf("Không tìn thấy số %d trong mảng", numberSearch);
    }
}