import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        Student[] students = {
                new Student("Иванов", 104, 4.2),
                new Student("Петрова", 101, 4.9),
                new Student("Сидоров", 103, 3.8),
                new Student("Кузнецова", 102, 4.6)
        };

        Student[] byId = students.clone();
        Sorts.insertionSort(byId);
        System.out.println("Сортировка вставками по номеру:");
        print(byId);

        Student[] byGrade = students.clone();
        Sorts.quickSort(byGrade, Comparator.comparingDouble(Student::getGrade).reversed());
        System.out.println("\nБыстрая сортировка по баллу (по убыванию):");
        print(byGrade);

        Student[] firstGroup = {new Student("Алексеев", 105, 4.0), new Student("Борисов", 108, 4.1)};
        Student[] secondGroup = {new Student("Васильева", 106, 4.7), new Student("Громов", 109, 3.9)};
        Sorts.insertionSort(firstGroup);
        Sorts.insertionSort(secondGroup);
        Student[] merged = Sorts.merge(firstGroup, secondGroup);
        System.out.println("\nСлияние двух групп:");
        print(merged);

        System.out.println("\nComparable задаёт порядок по номеру: "
                + students[0].getName() + " сравнивается с " + students[1].getName()
                + " -> " + students[0].compareTo(students[1]));
    }

    private static void print(Student[] students) {
        for (Student student : students) System.out.println(student);
    }
}

class Student implements Comparable<Student> {
    private final String name;
    private final int idNumber;
    private final double grade;

    Student(String name, int idNumber, double grade) {
        this.name = name;
        this.idNumber = idNumber;
        this.grade = grade;
    }

    String getName() { return name; }
    int getIdNumber() { return idNumber; }
    double getGrade() { return grade; }

    public int compareTo(Student other) {
        return Integer.compare(idNumber, other.idNumber);
    }

    public String toString() {
        return name + ", номер " + idNumber + ", балл " + grade;
    }
}

class Sorts {
    static void insertionSort(Student[] values) {
        for (int i = 1; i < values.length; i++) {
            Student current = values[i];
            int j = i - 1;
            while (j >= 0 && values[j].compareTo(current) > 0) {
                values[j + 1] = values[j];
                j--;
            }
            values[j + 1] = current;
        }
    }

    static void quickSort(Student[] values, Comparator<Student> comparator) {
        quickSort(values, 0, values.length - 1, comparator);
    }

    private static void quickSort(Student[] values, int low, int high, Comparator<Student> comparator) {
        if (low >= high) return;
        int left = low;
        int right = high;
        Student pivot = values[(low + high) / 2];
        while (left <= right) {
            while (comparator.compare(values[left], pivot) < 0) left++;
            while (comparator.compare(values[right], pivot) > 0) right--;
            if (left <= right) {
                Student temp = values[left];
                values[left] = values[right];
                values[right] = temp;
                left++;
                right--;
            }
        }
        if (low < right) quickSort(values, low, right, comparator);
        if (left < high) quickSort(values, left, high, comparator);
    }

    static Student[] merge(Student[] first, Student[] second) {
        Student[] result = new Student[first.length + second.length];
        int i = 0;
        int j = 0;
        int k = 0;
        while (i < first.length && j < second.length) {
            if (first[i].compareTo(second[j]) <= 0) result[k++] = first[i++];
            else result[k++] = second[j++];
        }
        while (i < first.length) result[k++] = first[i++];
        while (j < second.length) result[k++] = second[j++];
        return result;
    }
}
