package run;
import java.sql.Connection;
import util.Conexion;

public class Main {
    public static void main(String[] args){
        Connection conn = null;
        conn = Conexion.getConnection();
        if (conn != null){
            System.out.println("Conectalo");
        } else{
            System.out.println("No Conectado");
        }
    }
}