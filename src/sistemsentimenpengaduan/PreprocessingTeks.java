/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sistemsentimenpengaduan;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 *
 * @author Harata13
 */

public class PreprocessingTeks {
    private String teksAsli;
    private String teksBersih;
    private List<String> tokenKata;

    public PreprocessingTeks(String teksAsli) {
        this.teksAsli = teksAsli;
        this.teksBersih = "";
        this.tokenKata = new ArrayList<>();
    }

    public String caseFolding() {
        return teksAsli.toLowerCase();
    }

    public String cleansing() {
        return caseFolding()
                .replaceAll("[^a-zA-Z\\s]", " ")
                .replaceAll("\\s+", " ")
                .trim();
    }

    public List<String> tokenizing() {
        teksBersih = cleansing();

        if (teksBersih.isEmpty()) {
            tokenKata = new ArrayList<>();
        } else {
            tokenKata = new ArrayList<>(
                    Arrays.asList(teksBersih.split("\\s+"))
            );
        }

        return tokenKata;
    }

    public List<String> stopwordRemoval() {
        List<String> stopword = Arrays.asList(
                "yang", "dan", "di", "ke", "dari",
                "ini", "itu", "untuk", "dengan", "pada"
        );

        if (tokenKata.isEmpty()) {
            tokenizing();
        }

        return tokenKata.stream()
                .filter(kata -> !stopword.contains(kata))
                .collect(Collectors.toList());
    }

    public String stemming() {
        // Tahap stemming memerlukan algoritma atau
        // library stemming bahasa Indonesia.
        // Implementasi stemming belum diterapkan.
        return String.join(" ", stopwordRemoval());
    }
}

