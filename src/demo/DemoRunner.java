package demo;

import org.example.comparator.FileComparator;
import org.example.comparator.ComparisonResult;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class DemoRunner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Демонстрация работы библиотеки сравнения файлов ===");
        System.out.println();

        String file1 = "test_files/file1.txt";
        String file2 = "test_files/file2.txt";

        System.out.println("Файл 1: " + file1);
        System.out.println("Файл 2: " + file2);

        System.out.println("\n" + "=".repeat(50));
        System.out.println("РЕЗУЛЬТАТЫ СРАВНЕНИЯ:");
        System.out.println("=".repeat(50));

        try {
            List<ComparisonResult> results = FileComparator.compareFiles(file1, file2);

            int differences = 0;
            for (ComparisonResult result : results) {
                System.out.println(result);
                if (!result.toString().contains("совпадает")) {
                    differences++;
                }
            }

            System.out.println("\n" + "=".repeat(50));
            System.out.println("СТАТИСТИКА:");
            System.out.println("Всего строк: " + results.size());
            System.out.println("Различающихся строк: " + differences);
            System.out.println("Совпадающих строк: " + (results.size() - differences));

        } catch (IOException e) {
            System.out.println("Ошибка чтения файлов: " + e.getMessage());
            System.out.println("Убедитесь, что файлы существуют и пути указаны правильно.");
        } catch (Exception e) {
            System.out.println("Произошла ошибка: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("\nНажмите Enter для выхода...");
        scanner.nextLine();
    }
}