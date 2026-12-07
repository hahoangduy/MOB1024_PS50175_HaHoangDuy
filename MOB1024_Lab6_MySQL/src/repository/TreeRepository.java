package repository;

import entity.Tree;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import connect.DBConnect;

/**
 * Bài 4 – Repository cho bảng tree: làm Y HỆT StudentRepository.
 * Cho SV tự code trước, giảng viên chữa sau. Điểm khác duy nhất: cột parent_id cho phép NULL (node gốc).
 *
 * Bảng: tree(node_id INT AUTO_INCREMENT PK, node_name VARCHAR(100) NOT NULL, parent_id INT NULL, level INT NOT NULL)
 */
public class TreeRepository {

    /**
     * TODO (DEMO Bài 4):
     *   return new Tree(rs.getInt("node_id"), rs.getString("node_name"),
     *                   rs.getObject("parent_id", Integer.class),   // NULL -> null (getInt sẽ trả 0)
     *                   rs.getInt("level"));
     */
    private Tree mapRow(ResultSet rs) throws SQLException {
        return new Tree(
            rs.getInt("node_id"),
            rs.getString("node_name"),
            rs.getObject("parent_id", Integer.class),
            rs.getInt("level"));
    }

    /** TODO (DEMO Bài 4): SELECT node_id, node_name, parent_id, level FROM tree ORDER BY level, parent_id, node_id */
    public List<Tree> getAll() {
        List<Tree> list = new ArrayList<>();
        String sql = "SELECT node_id, node_name, parent_id, level FROM tree ORDER BY level, parent_id, node_id";
       
        try (Connection conn = DBConnect.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            } catch (SQLException e) {
                System.out.println("Lỗi truy vấn danh sách node: " + e.getMessage());
            }
        return list;
    }

    /** TODO (DEMO Bài 4): SELECT ... WHERE node_id = ?  – không thấy trả về null */
    public Tree getById(int id) {
        String sql = "SELECT node_id, node_name, parent_id, level FROM tree WHERE node_id = ?";

        try (Connection conn = DBConnect.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Lỗi truy vấn node theo id: " + e.getMessage());
        }
        return null;
    }

    /**
     * Lấy các node con trực tiếp của 1 node – Main dùng để in cây đệ quy.
     * TODO (DEMO Bài 4): SELECT ... WHERE parent_id = ? ORDER BY node_id
     */
    public List<Tree> getChildren(int parentId) {
        List<Tree> list = new ArrayList<>();
        String sql = "SELECT node_id, node_name, parent_id, level FROM tree WHERE parent_id = ? ORDER BY node_id";

        try (Connection conn = DBConnect.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1,parentId);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        list.add(mapRow(rs));
                    }
                }
            } catch (SQLException e) {
                System.out.println("Lỗi truy vấn danh sách node con: " + e.getMessage());
            }
        return list;
    }

    /**
     * TODO (DEMO Bài 4): INSERT INTO tree (node_name, parent_id, level) VALUES (?, ?, ?)
     *   parent_id có thể null -> ps.setObject(2, t.getParentId(), Types.INTEGER);
     *   lấy id mới bằng RETURN_GENERATED_KEYS như StudentRepository.insert
     */
    public int insert(Tree t) {
        String sql = "INSERT INTO tree (node_name, parent_id, level) VALUES (?, ?, ?)";
        try (Connection conn = DBConnect.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, t.getNodeName());
                ps.setObject(2, t.getParentId(), Types.INTEGER);
                ps.setInt(3, t.getLevel());
                if (ps.executeUpdate() > 0) {
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (keys.next()) {
                            int newId = keys.getInt(1);
                            t.setNodeId(newId);
                            return newId;
                        }
                    }
                }
            } catch (SQLException e) {
                System.out.println("Lỗi thêm node: " + e.getMessage());
            }
        return -1;
    }

    /** TODO (DEMO Bài 4): UPDATE tree SET node_name = ?, parent_id = ?, level = ? WHERE node_id = ? */
    public boolean update(Tree t) {
        String sql = "UPDATE tree SET node_name = ?, parent_id = ?, level = ? WHERE node_id = ?";
        try (Connection conn = DBConnect.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, t.getNodeName());
                ps.setObject(2, t.getParentId(), Types.INTEGER);
                ps.setInt(3, t.getLevel());
                ps.setInt(4, t.getNodeId());
                return ps.executeUpdate() > 0;
            } catch (SQLException e) {
                System.out.println("Lỗi cập nhập node: " + e.getMessage());
                return false;
            }
    }

    /** TODO (DEMO Bài 4): DELETE FROM tree WHERE node_id = ? */
    public boolean delete(int id) {
        String sql = "DELETE FROM tree WHERE node_id = ?";
        try (Connection conn = DBConnect.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Lỗi xóa node: " + e.getMessage());
            return false;
        }
    }

    /**
     * Bài 5 – AI sinh: đếm số node theo từng level.
     * TODO (DEMO Bài 5):
     *   SELECT level, COUNT(*) AS total FROM tree GROUP BY level ORDER BY level
     *   while (rs.next()) result.put(rs.getInt("level"), rs.getInt("total"));
     *   Hỏi SV: vì sao dùng LinkedHashMap? (giữ đúng thứ tự level mà SQL đã sắp)
     */
    public Map<Integer, Integer> countByLevel() {
        Map<Integer, Integer> result = new LinkedHashMap<>();
        String sql = "SELECT level, COUNT(*) AS total FROM tree GROUP BY level ORDER BY level";
        
        try (Connection conn = DBConnect.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.put(rs.getInt("level"), rs.getInt("total"));
                }
            } catch (SQLException e) {
                System.out.println("Lỗi đếm số node theo level: " + e.getMessage());
            }
            return result;
    }
}
