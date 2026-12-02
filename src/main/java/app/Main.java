
package app;

import view.MahasiswaView2;
import controller.MahasiswaController2;

public class Main {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            MahasiswaView2 view = new MahasiswaView2();
            new MahasiswaController2(view);
            view.setVisible(true);
        });
    }
}
