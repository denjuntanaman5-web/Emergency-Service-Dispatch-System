
package com.mycompany.emergencyservicedispatch;

public class EmergencyServiceDispatch {

    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> {
            new loginForm().setVisible(true);
        });

    }
}
