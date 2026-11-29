/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sistemsentimenpengaduan;

/**
 *
 * @author Harata13
 */

import java.time.LocalDateTime;

public class Tanggapan {
    private int idTanggapan;
    private int idPengaduan;
    private int idAdmin;
    private String isiTanggapan;
    private LocalDateTime tanggalTanggapan;

    public Tanggapan(int idTanggapan, int idPengaduan,
                     int idAdmin, String isiTanggapan) {
        this.idTanggapan = idTanggapan;
        this.idPengaduan = idPengaduan;
        this.idAdmin = idAdmin;
        this.isiTanggapan = isiTanggapan;
        this.tanggalTanggapan = LocalDateTime.now();
    }

    public boolean simpanTanggapan() {
        return isiTanggapan != null && !isiTanggapan.trim().isEmpty();
    }

    public boolean ubahTanggapan(String isiBaru) {
        if (isiBaru == null || isiBaru.trim().isEmpty()) {
            return false;
        }

        this.isiTanggapan = isiBaru;
        this.tanggalTanggapan = LocalDateTime.now();
        return true;
    }

    public void berikanTanggapan() {
        System.out.println("Tanggapan: " + isiTanggapan);
    }
}

