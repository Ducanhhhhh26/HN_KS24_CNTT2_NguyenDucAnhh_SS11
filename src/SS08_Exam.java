// java
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SS08_Exam {
    private static final Scanner sc = new Scanner(System.in);
    private static final List<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            showMenu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    inputStudents();
                    break;
                case "2":
                    displayStudents();
                    break;
                case "3":
                    searchByRank();
                    break;
                case "4":
                    sortByRankDesc();
                    break;
                case "5":
                    System.out.println("Thoát chương trình.");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Thử lại.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("===== QUẢN LÝ ĐIỂM SINH VIÊN =====");
        System.out.println("1. Nhập danh sách sinh viên");
        System.out.println("2. Hiển thị danh sách sinh viên");
        System.out.println("3. Tìm kiếm sinh viên theo Học lực");
        System.out.println("4. Sắp xếp theo học lực giảm dần");
        System.out.println("5. Thoát");
        System.out.println("==================================");
        System.out.print("Chọn chức năng: ");
    }

    private static void inputStudents() {
        System.out.print("Nhập số lượng sinh viên cần thêm: ");
        int n = readPositiveInt();
        for (int i = 0; i < n; i++) {
            System.out.println("Sinh viên thứ " + (i + 1) + ":");
            String id;
            while (true) {
                System.out.print("Nhập mã (SV###): ");
                id = sc.nextLine().trim();
                if (!id.matches("SV\\d{3}")) {
                    System.out.println("Mã không hợp lệ, phải theo mẫu SV###. Nhập lại.");
                    continue;
                }
                boolean exists = false;
                for (Student s : students)
                    if (s.getId().equals(id)) {
                        exists = true;
                        break;
                    }
                if (exists) {
                    System.out.println("Mã đã tồn tại, nhập mã khác.");
                    continue;
                }
                break;
            }

            System.out.print("Nhập tên: ");
            String name = sc.nextLine().trim();

            double score;
            while (true) {
                System.out.print("Nhập điểm (0 - 10): ");
                String line = sc.nextLine().trim();
                try {
                    score = Double.parseDouble(line);
                    if (score < 0.0 || score > 10.0) {
                        System.out.println("Điểm phải trong khoảng 0 đến 10. Nhập lại.");
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Điểm không hợp lệ. Nhập lại.");
                }
            }

            try {
                students.add(new Student(id, name, score));
            } catch (IllegalArgumentException ex) {
                System.out.println("Lỗi tạo sinh viên: " + ex.getMessage());
                i--; // repeat this iteration
            }
        }
    }

    private static int readPositiveInt() {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                int v = Integer.parseInt(line);
                if (v > 0) return v;
                System.out.print("Nhập số nguyên dương: ");
            } catch (NumberFormatException e) {
                System.out.print("Sai định dạng. Nhập lại: ");
            }
        }
    }

    private static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("Danh sách rỗng.");
            return;
        }
        System.out.println("Danh sách sinh viên:");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private static void searchByRank() {
        System.out.print("Nhập loại học lực cần tìm (Gioi/Kha/Trung Binh): ");
        String target = sc.nextLine().trim().replaceAll("\\s+", "").toLowerCase();
        List<Student> found = new ArrayList<>();
        for (Student s : students) {
            String rankNorm = s.getRank().replaceAll("\\s+", "").toLowerCase();
            if (rankNorm.equals(target)) found.add(s);
        }
        if (found.isEmpty()) {
            System.out.println("Không tìm thấy sinh viên phù hợp.");
        } else {
            System.out.println("Kết quả tìm kiếm:");
            found.forEach(System.out::println);
        }
    }

    private static int getRankValue(Student s) {
        String rank = s.getRank();

        if (rank.equalsIgnoreCase("Gioi")) return 3;
        else if (rank.equalsIgnoreCase("Kha")) return 2;
        else if (rank.equalsIgnoreCase("Trung Binh")) return 1;
        else return 0; // Yeu
    }

    private static void sortByRankDesc() {
        for (int i = 0; i < students.size() - 1; i++) {
            for (int j = i + 1; j < students.size(); j++) {
                if (getRankValue(students.get(i)) < getRankValue(students.get(j))) {
                    Student temp = students.get(i);
                    students.set(i, students.get(j));
                    students.set(j, temp);
                }
            }
        }
        System.out.println("Đã sắp xếp theo học lực giảm dần.");
        displayStudents();
    }
}
