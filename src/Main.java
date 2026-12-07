public class Main {
    public static void main(String[] args) {
        SortowanieBabelkowe program = new SortowanieBabelkowe() ;

        program.wczytajDane();
        program.sortujBabelkowoMalejaco();

        System.out.println("Tablica posortowana malejąco:");
        program.wyswietlTablice();
    }
}