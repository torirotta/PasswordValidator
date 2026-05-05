package org.example;
import java.util.Scanner;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {
    static Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Начало выполнения функции main.");
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Введите пароль: ");
            String input = scanner.nextLine();
            Password psswrd = new Password(input);
            if(psswrd.IsValid())
            {
                System.out.println("Пароль успешно прошёл проверку!");
                break;
            }
            else {
                System.out.println("Пароль не прошёл проверку! Пожалуйста, введите новый пароль.");
            }
        }
        logger.info("Конец выполнения функции main.");
    }
}

