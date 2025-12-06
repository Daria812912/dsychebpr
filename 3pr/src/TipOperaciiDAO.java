import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TipOperaciiDAO {
    public List<TipOperacii> getAllOperacii() {
        List<TipOperacii> operaciiList = new ArrayList<>();
        String sql = "SELECT o.*, t.Наименование, y.Код_ячейки " +
                    "FROM tip_operacii o " +
                    "LEFT JOIN tovar t ON o.ID_товара = t.ID_товара " +
                    "LEFT JOIN skladskaya_yacheika y ON o.ID_ячейки = y.ID_ячейки";
        
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                TipOperacii operaciya = new TipOperacii(
                    rs.getInt("ID_операции"),
                    rs.getInt("ID_товара"),
                    rs.getInt("ID_ячейки"),
                    rs.getInt("Количество"),
                    rs.getBoolean("Приход"),
                    rs.getBoolean("Расход")
                );
                operaciya.setNaimenovanieTovar(rs.getString("Наименование"));
                operaciya.setKodYacheiki(rs.getString("Код_ячейки"));
                operaciiList.add(operaciya);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return operaciiList;
    }
}

