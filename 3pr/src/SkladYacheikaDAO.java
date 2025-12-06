import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SkladYacheikaDAO {
    public List<SkladYacheika> getAllYacheiki() {
        List<SkladYacheika> yacheikiList = new ArrayList<>();
        String sql = "SELECT * FROM skladskaya_yacheika";
        
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                SkladYacheika yacheika = new SkladYacheika(
                    rs.getInt("ID_ячейки"),
                    rs.getString("Код_ячейки"),
                    rs.getString("Зона_хранения"),
                    rs.getString("Тип_ячейки")
                );
                yacheikiList.add(yacheika);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return yacheikiList;
    }
}
