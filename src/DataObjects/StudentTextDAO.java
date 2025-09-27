/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataObjects;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import model.Student;

/**
 *
 * @author phuquoc
 */

public class StudentTextDAO {

    private static final String REG_PATH = "test/registrations.txt";
    private final FileManager fm;

    public StudentTextDAO(String path) {
        this.fm = new FileManager(path);
    }

    public StudentTextDAO() {
        this.fm = new FileManager(REG_PATH);
    }

    public void writeAll(List<Student> students) throws Exception {
        StringBuilder sb = new StringBuilder();
        for (Student s : students) {
            sb.append(toCsv(s)).append(System.lineSeparator());
        }
        fm.saveDataToFile(sb.toString());
    }

    // Đọc toàn bộ từ CSV (mỗi dòng 6 cột)
    public List<Student> readAll() throws Exception {
        List<String> lines = fm.readDataFromFile();
        List<Student> out = new ArrayList<>();
        for (String line : lines) {
            if (line == null || (line = line.trim()).isEmpty()) {
                continue;
            }
            Student s = fromCsv(line);
            if (s != null) {
                out.add(s);
            }
        }
        return out;
    }

    // ---- helpers ----
    private static String toCsv(Student s) {
        String fee = String.format(Locale.US, "%.0f", s.getTuitionFee()); // số thô: 3900000
        return String.join(",",
                safe(s.getStudentID()),
                safe(s.getName()),
                safe(s.getPhoneNumber()),
                safe(s.getEmail()),
                safe(s.getMountainCode()),
                fee
        );
    }

    private static Student fromCsv(String line) {
        String[] p = line.split(",", -1);
        if (p.length < 6) {
            return null;
        }
        double fee;
        try {
            fee = Double.parseDouble(p[5].trim().replace(",", ""));
        } catch (NumberFormatException e) {
            return null;
        }
        return new Student(
                p[0].trim(), p[1].trim(), p[2].trim(), p[3].trim(), p[4].trim(), fee
        );
    }

    private static String safe(String s) {
        return s == null ? "" : s.replace(",", " "); // tránh phá CSV nếu người dùng gõ dấu phẩy
    }
}
