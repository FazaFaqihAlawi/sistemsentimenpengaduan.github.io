/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sistemsentimenpengaduan;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 *
 * @author Harata13, rizky, chandra
 */
public class KMeansClustering {
    private int jumlahCluster;
    private int maxIterasi;
    private List<double[]> centroid;

    // Konstruktor 
    public KMeansClustering(int jumlahCluster, int maxIterasi) {
        this.jumlahCluster = jumlahCluster;
        this.maxIterasi = maxIterasi;
        this.centroid = new ArrayList<>();
    }

    public double hitungJarak(double[] data, double[] pusat) {
        double jumlah = 0;

        for (int i = 0; i < data.length; i++) {
            jumlah += Math.pow(data[i] - pusat[i], 2);
        }

        return Math.sqrt(jumlah);
    }

    public int tentukanCluster(double[] data) {
        int clusterTerdekat = 0;
        double jarakMinimum = Double.MAX_VALUE;

        for (int i = 0; i < centroid.size(); i++) {
            double jarak = hitungJarak(data, centroid.get(i));

            if (jarak < jarakMinimum) {
                jarakMinimum = jarak;
                clusterTerdekat = i;
            }
        }

        return clusterTerdekat;
    }

    private void inisialisasiCentroid(List<double[]> data) {
        centroid.clear();
        Random random = new Random();

        List<Integer> indeksTerpilih = new ArrayList<>();

        while (centroid.size() < jumlahCluster) {
            int indeks = random.nextInt(data.size());

            if (!indeksTerpilih.contains(indeks)) {
                centroid.add(data.get(indeks).clone());
                indeksTerpilih.add(indeks);
            }
        }
    }

    public void hitungCentroid(
            List<double[]> data, int[] anggotaCluster) {

        int jumlahFitur = data.get(0).length;
        double[][] total = new double[jumlahCluster][jumlahFitur];
        int[] jumlahAnggota = new int[jumlahCluster];

        for (int i = 0; i < data.size(); i++) {
            int cluster = anggotaCluster[i];
            jumlahAnggota[cluster]++;

            for (int j = 0; j < jumlahFitur; j++) {
                total[cluster][j] += data.get(i)[j];
            }
        }

        for (int i = 0; i < jumlahCluster; i++) {
            if (jumlahAnggota[i] == 0) {
                continue;
            }

            for (int j = 0; j < jumlahFitur; j++) {
                total[i][j] /= jumlahAnggota[i];
            }

            centroid.set(i, total[i]);
        }
    }

    public void jalankanClustering(List<double[]> data) {
        if (data == null || data.isEmpty()) {
            throw new IllegalArgumentException(
                    "Data clustering belum tersedia."
            );
        }

        if (jumlahCluster <= 0 || jumlahCluster > data.size()) {
            throw new IllegalArgumentException(
                    "Jumlah cluster tidak sesuai dengan data."
            );
        }

        inisialisasiCentroid(data);
        int[] anggotaCluster = new int[data.size()];

        for (int iterasi = 0; iterasi < maxIterasi; iterasi++) {
            boolean berubah = false;

            for (int i = 0; i < data.size(); i++) {
                int clusterBaru = tentukanCluster(data.get(i));

                if (iterasi == 0
                        || anggotaCluster[i] != clusterBaru) {
                    berubah = true;
                }

                anggotaCluster[i] = clusterBaru;
            }

            hitungCentroid(data, anggotaCluster);

            if (!berubah) {
                break;
            }
        }
    }

    public List<double[]> getCentroid() {
        return centroid;
    }
}

