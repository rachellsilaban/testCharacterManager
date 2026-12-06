
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import java.util.ArrayList;

public class ModelCheck {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        CharacterManager manager = new CharacterManager();

        System.out.println("=== PENGUJIAN MODEL CHARACTER MANAGER ===");

        // 1. Menguji penambahan karakter
        Character arjuna = new Character("Arjuna", CharacterType.WARRIOR, 5);
        check("Menambahkan karakter", manager.addCharacter(arjuna));

        // 2. Menguji jumlah karakter
        check("Menghitung total karakter",
                manager.getTotalCharacters() == 1);

        // 3. Menguji pencarian karakter
        check("Mencari karakter berdasarkan nama",
                manager.findByName("Arjuna") != null);

        // 4. Menguji penolakan nama duplikat
        Character duplicate = new Character(
                "Arjuna", CharacterType.MAGE, 3);
        check("Menolak nama duplikat",
                !manager.addCharacter(duplicate));

        // 5. Menguji perbedaan huruf besar dan kecil
        Character lowercase = new Character(
                "arjuna", CharacterType.MAGE, 3);
        check("Membedakan huruf besar dan kecil",
                manager.addCharacter(lowercase));

        // 6. Menguji defensive copy
        ArrayList<Character> copy = manager.getAllCharacters();
        copy.clear();
        check("Melindungi daftar karakter asli",
                manager.getTotalCharacters() == 2);

        // 7. Menguji rata-rata level
        check("Menghitung rata-rata level",
                Math.abs(manager.getAverageLevel() - 4.0) < 0.001);

        // 8. Menguji pemeriksaan nama
        check("Memeriksa nama karakter",
                manager.isNameTaken("Arjuna")
                && !manager.isNameTaken("ARJUNA"));

        System.out.println("\n=== HASIL PENGUJIAN ===");
        System.out.println("Berhasil : " + passed);
        System.out.println("Gagal    : " + failed);
        System.out.println("Total    : " + (passed + failed));
    }

    private static void check(String description, boolean result) {
        if (result) {
            System.out.println("[BERHASIL] " + description);
            passed++;
        } else {
            System.out.println("[GAGAL] " + description);
            failed++;
        }
    }
}
