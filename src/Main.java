public class Main {
    public static void main(String[] args) {
        int liczba1 = 27732;
        int liczba2 = 72619;
        int iloscPrzejsc = 0;
        int liczba = 0;
        while(liczba2 != 0){
            int cyfraOstatniaZLiczbyPierwszej = liczba1 % 10 + liczba;
            int cyfraOstatniaZLiczbyDrugiej = liczba2 % 10;
            liczba1 = liczba1 / 10;
            liczba2 = liczba2 / 10;
            if(cyfraOstatniaZLiczbyPierwszej + cyfraOstatniaZLiczbyDrugiej >= 10) {
                iloscPrzejsc++;
                liczba = 1;
            }else{
                liczba = 0;
            }
            System.out.println(liczba);
            System.out.println(liczba1);
            System.out.println(liczba2);
        }
        System.out.println(iloscPrzejsc);
    }
}