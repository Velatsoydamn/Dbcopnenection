/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dbconnection;

public class Main {
    public static void main(String[] args) {
        DBConnection db = new DBConnection();
        db.connectOnlineDB();
        Tables t = new Tables();
        //t.resetCoursesTable();        
        //t.resetStudentTable();
        t.CreateTables();
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new menu().setVisible(true);
            }
        });
    }
    
}
