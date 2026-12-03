package com.mycompany.aplikasimahasiswa;

import controller.MahasiswaController;
import view.MahasiswaView;

public class AplikasiMahasiswa {

    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> {
            MahasiswaView view = new MahasiswaView();

            new MahasiswaController(view);

            view.setVisible(true);
        });
    }
}