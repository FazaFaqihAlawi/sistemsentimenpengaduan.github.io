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

public class Cluster {
    private int idCluster;
    private String namaCluster;
    private double centroid;
    private int jumlahAnggota;

    public Cluster(int idCluster, String namaCluster,
                   double centroid) {
        this.idCluster = idCluster;
        this.namaCluster = namaCluster;
        this.centroid = centroid;
        this.jumlahAnggota = 0;
    }

    public int hitungAnggota() {
        return jumlahAnggota;
    }

    public void tambahAnggota() {
        jumlahAnggota++;
    }

    public int getIdCluster() {
        return idCluster;
    }

    public String getNamaCluster() {
        return namaCluster;
    }

    public double getCentroid() {
        return centroid;
    }

    public void setCentroid(double centroid) {
        this.centroid = centroid;
    }

    public void setJumlahAnggota(int jumlahAnggota) {
        this.jumlahAnggota = jumlahAnggota;
    }
}

