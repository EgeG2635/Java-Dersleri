import java.util.Scanner;

public String Lever(int a){
        String val;
        if (a == 1){
            val = "true";
        } else if (a == 0){
            val = "neutral";
        } else {
            val = "false";
        }
        return val;
    }

public class Main {
    
    public static void selamla(String isim){
        System.out.println("Selamla metodu seni selamliyor " + isim + ".");
    }
    
    public static int topla(int a, int b){
        int toplam = a + b;
        return toplam;
    }
    
    
    
    public static void main(String[] args) {
//        Scanner myScanner = new Scanner(System.in);
//        System.out.println("Adiniz?");
//        String isim = myScanner.nextLine();
//        selamla(isim);
//        
//        int sayi = topla(10, 20);
//        System.out.println(sayi);
//        
        Lever myLever = new Lever(0);
        System.out.println(myLever);
    }
    
}
