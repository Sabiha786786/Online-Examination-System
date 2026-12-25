
package dao;

import db.DBConnection;
import model.Exam;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ExamDAO {

    public void addExam(String name, int duration, int totalQuestions) {

        String sql = "INSERT INTO exams (exam_name, duration_minutes, total_questions) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, duration);
            ps.setInt(3, totalQuestions);

            ps.executeUpdate();

            System.out.println("Exam added successfully!");

        } catch (SQLException e) {
            System.out.println("Error adding exam: " + e.getMessage());
        }
    }

    public void viewExams() {

        String sql = "SELECT * FROM exams";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Exam exam = new Exam(
                        rs.getInt("exam_id"),
                        rs.getString("exam_name"),
                        rs.getInt("duration_minutes"),
                        rs.getInt("total_questions")
                );

                exam.displayExam();
            }

        } catch (SQLException e) {
            System.out.println("Error viewing exams: " + e.getMessage());
        }
    }

    public void deleteExam(int examId) {

        String sql = "DELETE FROM exams WHERE exam_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, examId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Exam deleted successfully!");
            } else {
                System.out.println("Exam not found!");
            }

        } catch (SQLException e) {
            System.out.println("Cannot delete exam. It may have questions or results linked to it.");
        }
    }
}
