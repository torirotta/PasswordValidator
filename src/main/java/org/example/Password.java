package org.example;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Password {
    String password;
    static Logger logger = LogManager.getLogger(Password.class);
    public Password(String password)
    {
        this.password = password;
    }
    public boolean IsValid()
    {
        logger.info("Начало проверки пароля.");
        if (password == null) {
            logger.error("Пароль не инициализирован!");
            return false;
        }
        // 1. Проверка длины
        if (password.length() < 8) {
            logger.warn("Проверка не пройдена: пароль короче 8 символов");
            return false;
        }
        // 2. Проверка на наличие цифр и спецсимволов
        boolean hasDigit = false;
        boolean hasSpecial = false;
        for(char ch : password.toCharArray())
        {
            // 3. Проверка на пробел
            if(ch == ' ') {
                logger.warn("Проверка не пройдена: в пароле присутствует пробел!");
                return false;
            }
            else if(Character.isDigit(ch)) hasDigit = true;
            else if(!Character.isLetter(ch)) hasSpecial = true;

            if(hasDigit && hasSpecial) break;
        }
        if (!hasDigit) {
            logger.warn("Проверка не пройдена: отсутствуют цифры!");
            return false;
        }
        if (!hasSpecial) {
            logger.warn("Проверка не пройдена: отсутствуют спецсимволы!");
            return false;
        }
        logger.info("Пароль успешно прошел валидацию! :)");
        return true;
    }
}
