import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        String test;
        int num ;
        String txt = "hi all\n";
        try {
            FileOutputStream outputStream = new FileOutputStream("D:\\test.txt", true);  // для записи в файл ,
            // открываем поток выхода
            // для работы с файлом test.txt второй аргумент это то что можно дополнять файл
            byte[] buff = txt.getBytes();        // получаем массив байтов из txt   (hi all)
            outputStream.write(buff);            // метод write() принимает только байты,поэтому ему передается массив байтов

            System.out.println("запись прошла успешно");
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }

        StringBuffer stringBuffer = new StringBuffer();    //

        try {
            FileInputStream inputStream = new FileInputStream("D:\\test.txt"); //для чтения файла, открываем поток входа
            int i = -1;                                 // вспомогательная переменная
            while ((i = inputStream.read()) != -1) {    // пока есть байты для перебора, считываем их, -1 вернется когда закончится перебор
//                System.out.println((char) i);
                stringBuffer.append((char) i);         // append() добавляет (char) (привидение типов)  в конец строки

            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println(stringBuffer);


    }
}