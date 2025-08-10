package util;

import org.sql2o.Sql2o;

public class Sql2oDAO {

    public static Sql2o sql2o;

    static {
        String url = "jdbc:mysql://localhost:3306/pedidosya";
        String user = "root";
        String pass = "goku2010.";

        sql2o = new Sql2o(url, user, pass);
    }
}
