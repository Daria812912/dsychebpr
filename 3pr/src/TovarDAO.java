import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TovarDAO {
    
    public List<Tovar> getAllTovar() {
        List<Tovar> tovarList = new ArrayList<>();
        String sql = "SELECT * FROM tovar";
        
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Tovar tovar = new Tovar(
                    rs.getInt("ID_товара"),
                    rs.getString("Наименование"),
                    rs.getString("Артикул"),
                    rs.getString("Описание"),
                    rs.getString("Единица_измерения")
                );
                tovarList.add(tovar);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tovarList;
    }
}