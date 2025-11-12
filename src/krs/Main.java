package krs;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan NIM: ");
        String nim = sc.nextLine().trim();

        System.out.print("Masukkan Nama: ");
        String name = sc.nextLine().trim();

        Student student = new Student(nim, name);

        System.out.println("\n--- Input Mata Kuliah ---");
        while (true) {
            System.out.println("Total SKS sekarang: " + student.totalSks() + " / 24");
            if (student.totalSks() >= 24) {
                System.out.println("Anda telah mencapai batas maksimal 24 SKS.");
                break;
            }

            System.out.print("Tambah mata kuliah? (y/n): ");
            String more = sc.nextLine().trim().toLowerCase();
            if (!more.equals("y")) break;

            System.out.print("Kode MK: ");
            String kode = sc.nextLine().trim();
            System.out.print("Nama MK: ");
            String namaMK = sc.nextLine().trim();

            int sks = 0;
            while (true) {
                System.out.print("SKS: ");
                String s = sc.nextLine().trim();
                try {
                    sks = Integer.parseInt(s);
                    if (sks <= 0) {
                        System.out.println("SKS harus lebih dari 0.");
                        continue;
                    }
                    break;
                } catch (NumberFormatException ex) {
                    System.out.println("Masukkan angka valid untuk SKS.");
                }
            }

            Course c = new Course(kode, namaMK, sks);
            if (student.addCourse(c)) {
                System.out.println("Mata kuliah ditambahkan.\n");
            } else {
                System.out.println("Gagal menambahkan: melebihi batas 24 SKS.\n");
            }
        }

        printKRS(student);

        sc.close();
    }

    private static void printKRS(Student s) {
        List<Course> courses = s.getCourses();

        System.out.println("\n==============================================================");
        System.out.printf("Nama : %s\n", s.getName());
        System.out.printf("NIM  : %s\n", s.getNim());
        System.out.println("--------------------------------------------------------------");

        System.out.printf("%-10s | %-40s | %4s\n", "Kode", "Nama Mata Kuliah", "SKS");
        System.out.println("----------+------------------------------------------+------");

        for (Course c : courses) {
            String nama = c.getName();
            if (nama.length() > 40) nama = nama.substring(0, 37) + "...";
            System.out.printf("%-10s | %-40s | %4d\n", c.getCode(), nama, c.getSks());
        }

        System.out.println("----------+------------------------------------------+------");

        System.out.printf("%-10s | %-40s | %4d\n", "", "Total SKS", s.totalSks());
        System.out.println("\n");

        System.out.println("Tanda tangan KPS");
        System.out.println();
        System.out.println("--------------------------------------------------------------");
        System.out.printf("Nama : %s\n", s.getName());
        System.out.printf("NIM  : %s\n", s.getNim());
        System.out.println("--------------------------------------------------------------");
        System.out.println("Mengetahui,\nKPS\n\n\n(_________________________)");

        System.out.println("==============================================================");
    }
}