package br.com.carloseduardo.connection;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConnectionFactory {

    private static final String CONFIG_FILE = "db.properties";

    public static Connection getConnection() {
        try {
            Properties props = new Properties();
            props.load(new FileInputStream(CONFIG_FILE));

            String url = props.getProperty("db.url");
            String user = props.getProperty("db.user");
            String password = props.getProperty("db.password");

            return DriverManager.getConnection(url, user, password);

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar com o banco: " + e.getMessage(), e);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao carregar arquivo de configuração do banco: " + e.getMessage(), e);
        }
    }
}