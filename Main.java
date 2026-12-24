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
copyotd2.start();
try{
    copyotd2.join();//запускаем 2 последовательную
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
    Path otsuda = Path.of("D:/testfold/test1.txt");//путь источника
    Path vontuda = Path.of("D:/testfold/test2.txt");//путь цели
        synchronized (Main.class){//синхронизация
    try{
        Files.copy(otsuda,vontuda,StandardCopyOption.REPLACE_EXISTING);//копируем текст с заменой
        System.out.println("проверяй копирку");//для отладочки выводим тест
    } catch (IOException e) {
        throw new RuntimeException(e); // добавление исключения от среды разработки
    }}

    }}
class copy2 extends Thread{//идентично copy1
    public void run(){
        Path otsuda = Path.of("D:/testfold/test1.1.txt");
        Path vontuda = Path.of("D:/testfold/test2.1.txt");
        synchronized (Main.class){
        try{
            Files.copy(otsuda,vontuda,StandardCopyOption.REPLACE_EXISTING);
            System.out.println("проверяй копирку");
        } catch (IOException e) {
            throw new RuntimeException(e); // добавление исключения от среды разработки
        }}}
}
class copyotd extends Thread{//тоже самое но без синха
    public void run(){
        Path otsuda = Path.of("D:/testfold/testos1.txt");
        Path vontuda = Path.of("D:/testfold/testos2.txt");
        try{
            Files.copy(otsuda,vontuda,StandardCopyOption.REPLACE_EXISTING);
            System.out.println("проверяй копирку");
        } catch (IOException e) {
            throw new RuntimeException(e); // добавление исключения от среды разработки
        }}
}
class copyotd2 extends Thread{
    public void run(){
        Path otsuda = Path.of("D:/testfold/testos1.1.txt");
        Path vontuda = Path.of("D:/testfold/testos2.1.txt");
        try{
            Files.copy(otsuda,vontuda,StandardCopyOption.REPLACE_EXISTING);
            System.out.println("проверяй копирку");
        } catch (IOException e) {
            throw new RuntimeException(e); // добавление исключения от среды разработки
        }}
}}