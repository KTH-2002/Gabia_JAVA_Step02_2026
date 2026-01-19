package chpter20;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    private Connection con;
    private PreparedStatement pstmt;
    private ResultSet rs;

    // 드라이버 로딩 (클래스가 로딩될 때 1번 실행)
    static {
        try {
            Class.forName("oracle.jdbc.OracleDriver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    // 데이터베이스 연결 메서드
    public Connection getConnection() {
        try {
            String url = "jdbc:oracle:thin:@localhost:1521:xe";
            String user = "member";
            String password = "12345";

            con = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return con;
    }

    // 자원 반납 (ResultSet -> PreparedStatement -> Connection 순서)
    public void close(Connection con, PreparedStatement pstmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (pstmt != null) pstmt.close();
            if (con != null) con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // select
    public UserDTO select(String userid) {
        UserDTO userDto = null;

        try {
            con = getConnection();

            String sql = "SELECT userid, name, password, age, email " +
                         "FROM usertbl " +
                         "WHERE userid = ?";

            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, userid);

            rs = pstmt.executeQuery();

            if (rs.next()) {
                userDto = new UserDTO();
                userDto.setUserid(rs.getString("userid"));
                userDto.setName(rs.getString("name"));
                userDto.setPassword(rs.getString("password"));
                userDto.setAge(rs.getInt("age"));
                userDto.setEmail(rs.getString("email"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(con, pstmt, rs);
        }

        return userDto;
    }

    // 아이디와 비번이 일치하는 경우 삭제
    public int delete(String userid, String password) {
        int rows = 0;

        try {
            con = getConnection();

            String sql = "DELETE FROM usertbl WHERE userid = ? AND password = ?";

            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, userid);
            pstmt.setString(2, password);

            rows = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(con, pstmt, rs);
        }

        return rows;
    }

    // 사용자 이메일 수정
    public int update(UserDTO updateDto) {
        int rows = 0;

        try {
            con = getConnection();

            String sql = "UPDATE usertbl SET email = ? WHERE userid = ?";

            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, updateDto.getEmail());
            pstmt.setString(2, updateDto.getUserid());

            rows = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(con, pstmt, rs);
        }

        return rows;
    }

    // 입력
    public int insert(UserDTO dto) {
        int rows = 0;

        try {
            con = getConnection();

            String sql = "INSERT INTO usertbl(userid, name, password, age, email) " +
                         "VALUES (?, ?, ?, ?, ?)";

            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, dto.getUserid());
            pstmt.setString(2, dto.getName());
            pstmt.setString(3, dto.getPassword());
            pstmt.setInt(4, dto.getAge());
            pstmt.setString(5, dto.getEmail());

            rows = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(con, pstmt, rs);
        }

        return rows;
    }
}
