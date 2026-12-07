import java.util.Scanner;

public class SortowanieBabelkowe {
    private int[] liczby = new int[10];

    public void wczytajDane(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj 10 liczb całkowitych: ");

        for(int i = 0; i < liczby.length; i++){
            while(true){
                System.out.print("Liczba " + (i + 1) + ": ");
                if(scanner.hasNextInt()){
                    liczby[i] = scanner.nextInt();
                    break;
                } else{
                    System.out.println("Wprowadź liczbę");
                    scanner.next();
                }
            }
        }
    }

    public void sortujBabelkowoMalejaco(){
        for(int i = 0; i < liczby.length - 1; i++){
            for(int j = 0; j < liczby.length - 1 - i; j++){
                if(liczby[j] < liczby[j + 1]){
                    int tymczasowa = liczby[j];
                    liczby[j] = liczby[j + 1];
                    liczby[j + 1] = tymczasowa;
                }
            }
        }
    }

    public void wyswietlTablice(){
        for(int liczba : liczby){
            System.out.print(liczba + " ");
        }
        System.out.println();
    }
}
