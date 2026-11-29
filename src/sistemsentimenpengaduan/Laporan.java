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
public class Laporan {
    private int idLaporan;
    private LocalDateTime tanggalLaporan;
    private String formatLaporan;

    public Laporan(int idLaporan, String formatLaporan) {
        this.idLaporan = idLaporan;
        this.formatLaporan = formatLaporan;
        this.tanggalLaporan = LocalDateTime.now();
    }

    public boolean buatLaporan() {
        return formatLaporan != null
                && !formatLaporan.trim().isEmpty();
    }

    public void cetakLaporan() {
        System.out.println("===== LAPORAN HASIL ANALISIS =====");
        System.out.println("ID Laporan: " + idLaporan);
        System.out.println("Tanggal: " + tanggalLaporan);
        System.out.println("Format: " + formatLaporan);
        System.out.println("==================================");
    }
}

