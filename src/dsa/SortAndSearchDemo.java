package dsa;

import model.Student;
import java.util.Comparator;
import java.util.List;

public class SortAndSearchDemo {


    public static void mergeSort(Student[] arr, int left, int right, Comparator<Student> cmp) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid, cmp);
        mergeSort(arr, mid + 1, right, cmp);
        merge(arr, left, mid, right, cmp);
    }

    private static void merge(Student[] arr, int left, int mid, int right, Comparator<Student> cmp) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Student[] L = new Student[n1];
        Student[] R = new Student[n2];

        System.arraycopy(arr, left, L, 0, n1);
        System.arraycopy(arr, mid + 1, R, 0, n2);

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (cmp.compare(L[i], R[j]) <= 0) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }
        while (i < n1) {
            arr[k++] = L[i++];
        }
        while (j < n2) {
            arr[k++] = R[j++];
        }
    }

    // Tự cài đặt Insertion Sort (O(n^2) worst/average, O(n) best, O(1) không gian phụ)
    public static void insertionSort(Student[] arr, Comparator<Student> cmp) {
        for (int i = 1; i < arr.length; i++) {
            Student key = arr[i];
            int j = i - 1;
            while (j >= 0 && cmp.compare(arr[j], key) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // Tìm kiếm tuyến tính theo ID - O(n)
    public static int linearSearchById(List<Student> list, String targetId) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equalsIgnoreCase(targetId.trim())) {
                return i;
            }
        }
        return -1;
    }

    // Tìm kiếm nhị phân theo ID trên mảng đã sắp xếp tăng dần theo ID - O(log n)
    public static int binarySearchById(Student[] sortedById, String targetId) {
        int lo = 0;
        int hi = sortedById.length - 1;
        String key = targetId.trim().toLowerCase();

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            String midId = sortedById[mid].getId().toLowerCase();
            int cmp = midId.compareTo(key);
            if (cmp == 0) {
                return mid;
            } else if (cmp < 0) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return -1;
    }

    // Đo thời gian và bộ nhớ ước lượng khi sắp xếp (phục vụ P7)
    public static void benchmarkSort(int n) {
        Student[] base = new Student[n];
        for (int i = 0; i < n; i++) {
            String id = String.format("SV%06d", n - i);
            double marks = (i * 7.3) % 10.1;
            if (marks > 10.0) marks = 10.0;
            base[i] = new Student(id, "Student " + i, marks);
        }

        Comparator<Student> byMarksDesc = Comparator.naturalOrder();

        // Warm-up
        for (int w = 0; w < 3; w++) {
            Student[] warmCopy = base.clone();
            mergeSort(warmCopy, 0, warmCopy.length - 1, byMarksDesc);
        }

        Runtime rt = Runtime.getRuntime();
        System.gc();
        long memBefore = rt.totalMemory() - rt.freeMemory();

        Student[] copyMerge = base.clone();
        long startNs = System.nanoTime();
        mergeSort(copyMerge, 0, copyMerge.length - 1, byMarksDesc);
        long elapsedNs = System.nanoTime() - startNs;

        long memAfter = rt.totalMemory() - rt.freeMemory();
        double elapsedMs = elapsedNs / 1_000_000.0;
        double memDeltaKb = (memAfter - memBefore) / 1024.0;

        System.out.printf("MergeSort (n = %d): Time = %.3f ms | Approx Memory Delta = %.2f KB%n",
                n, elapsedMs, memDeltaKb);
    }
    public static void compareTimeAndMemory(int n) {
        model.Student[] base = new model.Student[n];
        for (int i = 0; i < n; i++) {
            double marks = ((i * 37) % 101) / 10.0;
            if (marks > 10.0) {
                marks = 10.0;
            }
            base[i] = new model.Student(String.format("SV%06d", i), "Student " + i, marks);
        }
        java.util.Comparator<model.Student> cmp = java.util.Comparator.naturalOrder();

        // Warm-up JVM
        for (int w = 0; w < 3; w++) {
            mergeSort(base.clone(), 0, n - 1, cmp);
            insertionSort(base.clone(), cmp);
        }

        Runtime rt = Runtime.getRuntime();
        int runs = 5;
        long totalInsNs = 0;
        long totalMergeNs = 0;

        for (int r = 0; r < runs; r++) {
            model.Student[] a1 = base.clone();
            long t0 = System.nanoTime();
            insertionSort(a1, cmp);
            totalInsNs += (System.nanoTime() - t0);

            model.Student[] a2 = base.clone();
            long t1 = System.nanoTime();
            mergeSort(a2, 0, n - 1, cmp);
            totalMergeNs += (System.nanoTime() - t1);
        }

        System.gc();
        long mBefore = rt.totalMemory() - rt.freeMemory();
        model.Student[] mArr = base.clone();
        mergeSort(mArr, 0, n - 1, cmp);
        long mAfter = rt.totalMemory() - rt.freeMemory();

        System.out.printf("n=%d | Insertion Avg: %.3f ms | Merge Avg: %.3f ms | Merge Heap Delta: %.2f KB%n",
                n,
                (totalInsNs / (double) runs) / 1_000_000.0,
                (totalMergeNs / (double) runs) / 1_000_000.0,
                Math.max(0.0, (mAfter - mBefore) / 1024.0));
    }
}
