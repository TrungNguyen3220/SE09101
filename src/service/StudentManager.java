package service;

import dsa.MaxHeap;
import dsa.SortAndSearchDemo;
import model.Student;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class StudentManager {
    private final List<Student> students = new ArrayList<>();

    public boolean isEmpty() {
        return students.isEmpty();
    }

    public int count() {
        return students.size();
    }

    public boolean addStudent(Student s) {
        if (s == null || findById(s.getId()) != null) {
            return false;
        }
        students.add(s);
        return true;
    }

    public Student findById(String id) {
        int idx = SortAndSearchDemo.linearSearchById(students, id);
        return idx >= 0 ? students.get(idx) : null;
    }

    public boolean editStudent(String id, String newName, double newMarks) {
        Student target = findById(id);
        if (target == null) {
            return false;
        }
        target.setName(newName);
        target.setMarks(newMarks);
        return true;
    }

    public boolean deleteStudent(String id) {
        int idx = SortAndSearchDemo.linearSearchById(students, id);
        if (idx < 0) {
            return false;
        }
        students.remove(idx);
        return true;
    }

    public List<Student> getAllSortedByRank(boolean useMergeSort) {
        Student[] arr = students.toArray(new Student[0]);
        Comparator<Student> cmp = Comparator.naturalOrder();
        if (useMergeSort) {
            SortAndSearchDemo.mergeSort(arr, 0, arr.length - 1, cmp);
        } else {
            SortAndSearchDemo.insertionSort(arr, cmp);
        }
        return Arrays.asList(arr);
    }

    public List<Student> getRankingUsingMaxHeap() {
        MaxHeap heap = new MaxHeap(Math.max(16, students.size()));
        for (Student s : students) {
            heap.insert(s);
        }
        List<Student> ranked = new ArrayList<>();
        while (!heap.isEmpty()) {
            ranked.add(heap.extractMax());
        }
        return ranked;
    }

    public Student binarySearchStudentById(String id) {
        if (students.isEmpty()) {
            return null;
        }
        Student[] arr = students.toArray(new Student[0]);
        Arrays.sort(arr, Comparator.comparing(Student::getId, String.CASE_INSENSITIVE_ORDER));
        int idx = SortAndSearchDemo.binarySearchById(arr, id);
        return idx >= 0 ? arr[idx] : null;
    }
}