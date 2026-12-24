import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
public class Main{
    void main() { //класс main
        copyotd copyotd = new copyotd();// создаем объекты классов
        copyotd2 copyotd2 = new copyotd2();
        copy1 copy1 = new copy1();
        copy2 copy2 = new copy2();
        long startik = System.nanoTime();//записываем время начала
        copyotd.start();//стартуем первый поток
        try{
            copyotd.join();//ждем окончания
            long itog = System.nanoTime()-startik;//рассчитываем время выполнения
            System.out.println(itog);//выводим результат
        } catch (InterruptedException e) {
            throw new RuntimeException(e);//исключение от среды разработки
        }//дальше повторяется по такой же схеме, не думаю, что нуждается в пояснении
        startik = System.nanoTime();
        copyotd2.start();//вторая отдельная
        try{
            copyotd2.join();
            long itog = System.nanoTime()-startik;
            System.out.println(itog);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        startik = System.nanoTime();
        copy1.start();//запускаем 2 синхронизированные
        copy2.start();
        try{
            copy1.join();
            copy2.join();
            long itog = System.nanoTime()-startik;
            System.out.println(itog);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    class copy1 extends Thread{
        public void run(){//главный метод
            File otsuda = new File("D:/testfold/test1.txt");//путь источника
            File vontuda = new File("D:/testfold/test2.txt");//путь цели
            synchronized (Main.class){//синхронизация
                char[] a = new char[15];
                try (FileReader filre = new FileReader(otsuda)){
                    filre.read(a);
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
                try (FileWriter filwre = new FileWriter(vontuda)){
                    filwre.write(a);

                }
                catch (IOException e){
                    System.out.println(e.getMessage());
                }}

        }}
    class copy2 extends Thread{//идентично copy1
        public void run(){
            File otsuda = new File("D:/testfold/test1.txt");//путь источника
            File vontuda = new File("D:/testfold/test2.txt");//путь цели
            synchronized (Main.class){//синхронизация
                char[] a = new char[15];
                try (FileReader filre = new FileReader(otsuda)){
                    filre.read(a);
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
                try (FileWriter filwre = new FileWriter(vontuda)){
                    filwre.write(a);

                }
                catch (IOException e){
                    System.out.println(e.getMessage());
                }}}
    }
    class copyotd extends Thread{//тоже самое но без синха
        public void run(){
            File otsuda = new File("D:/testfold/test1.txt");//путь источника
            File vontuda = new File("D:/testfold/test2.txt");//путь цели

                char[] a = new char[15];
                try (FileReader filre = new FileReader(otsuda)){
                    filre.read(a);
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
                try (FileWriter filwre = new FileWriter(vontuda)){
                    filwre.write(a);

                }
                catch (IOException e){
                    System.out.println(e.getMessage());
                }}}
    }
    class copyotd2 extends Thread{
        public void run(){
            File otsuda = new File("D:/testfold/test1.txt");//путь источника
            File vontuda = new File("D:/testfold/test2.txt");//путь цели
            synchronized (Main.class){//синхронизация
                char[] a = new char[15];
                try (FileReader filre = new FileReader(otsuda)){
                    filre.read(a);
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
                try (FileWriter filwre = new FileWriter(vontuda)){
                    filwre.write(a);

                }
                catch (IOException e){
                    System.out.println(e.getMessage());
                }}
        }}