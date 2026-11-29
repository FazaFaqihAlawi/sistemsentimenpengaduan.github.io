/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sistemsentimenpengaduan;

import java.time.LocalDateTime;

/**
 *
 * @author Harata13
 */
public class HasilAnalisis {
    private int idHasil;
    private int idPengaduan;
    private int idCluster;
    private LocalDateTime tanggalAnalisis;
    private String detailHasil;

    public HasilAnalisis(int idHasil, int idPengaduan,
                         int idCluster, String detailHasil) {
        this.idHasil = idHasil;
        this.idPengaduan = idPengaduan;
        this.idCluster = idCluster;
        this.detailHasil = detailHasil;
        this.tanggalAnalisis = LocalDateTime.now();
    }

    public boolean simpanHasil() {
        return detailHasil != null && !detailHasil.trim().isEmpty();
    }

    public void tampilkanHasil() {
        System.out.println("ID Hasil: " + idHasil);
        System.out.println("ID Pengaduan: " + idPengaduan);
        System.out.println("ID Cluster: " + idCluster);
        System.out.println("Tanggal Analisis: " + tanggalAnalisis);
        System.out.println("Detail Hasil: " + detailHasil);
    }
}

