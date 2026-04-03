package ch01;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcHello {

    public static void main(String[] args) {
        // 연결 정보
        String url = "jdbc:mysql://localhost:3306/shop?serverTimezone=Asia/Seoul";
        String user = "xxxxxxxxx";
        String password = "xxxxxxxxx";

        System.out.println(user);
        System.out.println(password);
        // 실무에서 비밀번호 코드를 직접 작성하지 않습니다.
        // 환경 변수나 설정파일 사용할 수 있음. (.env, application.properties, application,ymal)

        try (Connection connection = DriverManager
                .getConnection(url, user, password)) {
            System.out.println("연결 성공 됨.");
            System.out.println("DB 제품명 : " + connection.getMetaData().getDatabaseProductName() );
            System.out.println("DB 버전 : " + connection.getMetaData().getDatabaseProductVersion() );

        } catch (SQLException e) {
            System.err.println("DB랑 연결 오류 발생함");
            e.printStackTrace();
        }
    }
}
