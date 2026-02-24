package main;
import gui.frmLogin;
import logica.LogicaElectoral;

public class main {
    public static void main(String[] args) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
        }

        LogicaElectoral motor = new LogicaElectoral();

        java.awt.EventQueue.invokeLater(() -> {
            new frmLogin(motor).setVisible(true);
        });
    }
    
    
}
