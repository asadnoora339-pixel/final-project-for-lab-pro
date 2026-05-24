package test;

import Config.DBConnection;

public class TestConnection {

    public static void main(String[] args) {

        DBConnection.getInstance().getConnection();

    }

}