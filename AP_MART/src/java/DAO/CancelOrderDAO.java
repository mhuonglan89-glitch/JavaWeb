package DAO;

import POJO.CancelOrder;
import java.io.FileNotFoundException;
import java.sql.Connection; // Dùng java.sql.Connection
import java.sql.DriverManager;
import java.sql.SQLException;

public class CancelOrderDAO {

    // Sửa kiểu trả về thành java.sql.Connection
    public static Connection getConnection() throws SQLException{
        Connection con = null;
        try{
            Class.forName("com.mysql.jdbc.Driver");
            String mysqlURL = "jdbc:mysql://localhost:3306/ap_mart?user=root";
            con = DriverManager.getConnection(mysqlURL);
        } catch(ClassNotFoundException | SQLException e){
            System.out.println(e);
        }
        return con;
    }

    public static void insert(CancelOrder obj) throws FileNotFoundException, SQLException{
        // Bây giờ kiểu dữ liệu ở đây đã khớp
        Connection con = getConnection();

        try {
            String sql = "INSERT INTO cancel_order (order_list_id, shop_product_id, reason, comment) " + "VALUES (?, ?, ?, ?)";
            java.sql.PreparedStatement st = con.prepareStatement(sql);

            st.setInt(1, obj.getOrder_list_id());
            st.setInt(2, obj.getShop_product_id());
            st.setString(3, obj.getReason());
            st.setString(4, obj.getComment());

            st.executeUpdate();
        } catch (SQLException sqle) {
            System.err.println("Error with connection:" + sqle);
        } finally {
            if (con != null) {
                con.close();
            }
        }
    }
}