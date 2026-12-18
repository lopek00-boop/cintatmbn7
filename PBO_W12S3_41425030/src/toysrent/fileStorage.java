/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package toysrent;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author ASUS
 */
public class fileStorage {

    // Method untuk menyimpan data ke file
    public void saveData(String fileName, String data) throws IOException {

        BufferedWriter writer = new BufferedWriter(
                new FileWriter(fileName)
        );

        writer.write(data);
        writer.close();
    }

    // Method untuk membaca data dari file
    public void readData(String fileName) throws IOException {

        BufferedReader reader = new BufferedReader(
                new FileReader(fileName)
        );

        String line;

        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }

        reader.close();
    }
}

