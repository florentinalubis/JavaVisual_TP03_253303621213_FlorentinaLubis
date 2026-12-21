package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;

public class Main {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("     CHARACTER MANAGER TP3");
        System.out.println("================================");

        // Membuat tiga karakter
        Character character1 = new Character(
            "Arthas", CharacterType.WARRIOR
        );

        Character character2 = new Character(
            "Merlin", CharacterType.MAGE
        );

        Character character3 = new Character(
            "Legolas", CharacterType.ARCHER
        );

        // Menampilkan tiga karakter
        System.out.println("\n=== DAFTAR KARAKTER ===");

        System.out.println(character1);
        System.out.println(character2);
        System.out.println(character3);

        // Demonstrasi Level Up
        System.out.println("\n=== DEMONSTRASI LEVEL UP ===");

        System.out.println("Sebelum Level Up:");
        System.out.println(character1);

        character1.levelUp();

        System.out.println("\nSesudah Level Up:");
        System.out.println(character1);

        // Mini Challenge
        System.out.println("\n=== MINI CHALLENGE TP3 ===");

        Character hero = new Character(
            "Hero", CharacterType.HEALER
        );

        hero.setMana(100);

        System.out.println("Nama       : " + hero.getName());
        System.out.println("Mana       : " + hero.getMana());
        System.out.println("Is Alive   : " + hero.isAlive());

        // Pengujian validasi mana
        System.out.println("\n=== PENGUJIAN VALIDASI MANA ===");

        try {
            hero.setMana(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Validasi berhasil: "
                    + e.getMessage());
        }

        // Pengujian karakter mati
        hero.setHitPoints(0);

        System.out.println("\n=== PENGUJIAN KARAKTER MATI ===");
        System.out.println("Is Alive: " + hero.isAlive());

        System.out.println("\n================================");
        System.out.println("       PROGRAM SELESAI");
        System.out.println("================================");
    }
}
