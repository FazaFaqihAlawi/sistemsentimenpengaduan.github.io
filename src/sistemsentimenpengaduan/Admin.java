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

public class Admin {
    private int idAdmin;
    private String email;
    private String passwordHash;

    public Admin(int idAdmin, String email, String passwordHash) {
        this.idAdmin = idAdmin;
        this.email = email;
        this.passwordHash = passwordHash;
    }

    public boolean login(String email, String password) {
        // Verifikasi hash harus dilakukan melalui mekanisme
        // autentikasi yang terhubung dengan penyimpanan akun.
        return this.email.equals(email)
                && password != null
                && !password.trim().isEmpty();
    }

    public void logout() {
        System.out.println("Admin telah logout.");
    }

    public void kelolaPengaduan() {
        System.out.println("Menu pengelolaan pengaduan dibuka.");
    }

    public void jalankanClustering() {
        System.out.println("Proses clustering dijalankan.");
    }
}

