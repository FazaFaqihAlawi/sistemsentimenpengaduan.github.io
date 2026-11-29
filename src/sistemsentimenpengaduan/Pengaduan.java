/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sistemsentimenpengaduan;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 *
 * @author Harata13
 */
public class Pengaduan {
    
    private int idPengaduan;
    private String kodePengaduan;
    private String namaPelapor;
    private String kontakPelapor;
    private String isiPengaduan;
    private String fotoBukti;
    private LocalDateTime tanggalPengaduan;
    private String statusPengaduan;

    public Pengaduan(int idPengaduan, String namaPelapor,
                     String kontakPelapor, String isiPengaduan,
                     String fotoBukti) {
        this.idPengaduan = idPengaduan;
        this.namaPelapor = namaPelapor;
        this.kontakPelapor = kontakPelapor;
        this.isiPengaduan = isiPengaduan;
        this.fotoBukti = fotoBukti;
        this.tanggalPengaduan = LocalDateTime.now();
        this.statusPengaduan = "Menunggu Diproses";
        this.kodePengaduan = generateKodePengaduan();
    }

    public boolean kirimPengaduan() {
        return isiPengaduan != null
            && !isiPengaduan.trim().isEmpty()
            && namaPelapor != null
            && !namaPelapor.trim().isEmpty();
    }

    public String generateKodePengaduan() {
        return "ADU-" + UUID.randomUUID()
                .toString().substring(0, 8).toUpperCase();
    }

    public void ubahStatus(String status) {
        this.statusPengaduan = status;
    }

    public static Pengaduan cariByKode(
            String kode, java.util.List<Pengaduan> daftar) {
        for (Pengaduan data : daftar) {
            if (data.kodePengaduan.equalsIgnoreCase(kode)) {
                return data;
            }
        }
        return null;
    }

    public int getIdPengaduan() {
        return idPengaduan;
    }

    public String getKodePengaduan() {
        return kodePengaduan;
    }

    public String getNamaPelapor() {
        return namaPelapor;
    }

    public String getIsiPengaduan() {
        return isiPengaduan;
    }

    public String getStatusPengaduan() {
        return statusPengaduan;
    }

    public LocalDateTime getTanggalPengaduan() {
        return tanggalPengaduan;
    }
    
}
