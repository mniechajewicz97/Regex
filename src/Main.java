import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {


        //REGEXY
        System.out.println("@Adix123".matches("[A-Za-z]+\\d+"));
        System.out.println();
        System.out.println("Zadanie 1 z regexów (od czata)");

        String text = "Temperatura: -5 stopni, jutro 12, rekord to -30 w 1999 roku";
        String regex = "-?\\d+";

        Pattern pattern = Pattern.compile(regex);// Pattern to obiekt, który „rozumie” regex
        // compile()  sprawia, że Java przygotowuje, kompiluje ten wzorzec do użycia
        // Na tym etapie regex NIE SZUKA – on tylko jest „gotowy”
        Matcher matcher = pattern.matcher(text);// Matcher łączy regex (Pattern) z KONKRETNYM tekstem
        // To matcher będzie przechodził po znakach w Stringu
        // I sprawdzał: „czy tu pasuje?”

        while (matcher.find()) { // find() szuka KOLEJNEGO dopasowania w tekście
            // Za pierwszym razem: pierwsza liczba
            // Za drugim: następna
            // Gdy nie ma już dopasowań → zwraca false i pętla się kończy
            System.out.println(matcher.group());
            // group() zwraca TEN FRAGMENT tekstu, który aktualnie pasował do regexa
            // Czyli: "-5", potem "12", potem "-30", potem "1999"
            // println wypisuje każde dopasowanie w osobnej linii
        }
        System.out.println();
        System.out.println("Zadanie 1 z regexów od Adixa");
        // Zadanie 1: znajdz wszystkie liczby, takze ujemne (regex: -?\\d+)
        String t1 = "Cena -150 PLN, rabat 20, doplata -5, sztuk 3";
        String regex2 = "-?\\d+";

        System.out.println(t1.matches("^-?\\d+$")); // zwraca false bo ma na mysli całego stringa
        System.out.println("150".matches("^-?\\d+$")); // zwraca true bo podaje mu sie liczbe
        //  matches() → cały String
        //  find() → fragmenty Stringa

        Pattern pattern1 = Pattern.compile(regex2);
        Matcher matcher1 = pattern1.matcher(t1);
        while (matcher1.find()) {
            System.out.println(matcher1.group());
        }
        System.out.println("----------------------------------");
        System.out.println("Zadanie 2 od Adixa");

        // Zadanie 2: wyciagnij imie i wiek z "User: Jan Kowalski (age: 28)"
        String data = "User: Jan Kowalski (age: 28)";
        String regex3 = "User: (\\w+) (\\w+) \\(age: (\\d+)\\)";
        // (\\w+)  → imię
        // (\\d+)  → wiek
        // \\( \\) → dosłowne nawiasy;
        Pattern pattern3 = Pattern.compile(regex3);
        Matcher matcher3 = pattern3.matcher(data);
        if (matcher3.find()) {
            String name = matcher3.group(1);
            String age = matcher3.group(3);
            System.out.println("name: " + name);
            System.out.println("age: " + age);
        }
        System.out.println();
        System.out.println("Zadanie 3 od Adixa");
        // Zadanie 3: wyciagnij ID z "Product: TV (ID: 12345)"

        String id = "Product: TV (ID: 12345)";
        String regex4 = "Product: (\\w+) \\(ID: (\\d+)\\)";
        Pattern pattern4 = Pattern.compile(regex4);
        Matcher matcher4 = pattern4.matcher(id);
        if (matcher4.find()) {
            String tvId = matcher4.group(2);
            System.out.println("ID: " + tvId);
        }
        System.out.println();
        System.out.println("Zadanie 4 od Adixa");
        // Zadanie 4: wyciagnij domeny wszystkich emaili

        String t4 = "Kontakt: a.kowalski@test.pl, bbb@company.com, xx@sub.domain.org";
        String regex5 = "[A-Za-z0-9._%+-]+(@[A-Za-z0-9.-]+\\.[A-Za-z]{2,})";
        Pattern pattern5 = Pattern.compile(regex5);
        Matcher matcher5 = pattern5.matcher(t4);
        while (matcher5.find()) {
            String email = matcher5.group(1);
            System.out.println("email: " + email);
        }
        System.out.println();
        System.out.println("Zadanie 5 od Adixa");
        // Zadanie 5: sprawdz czy string to poprawny URL (http:// lub https://)
        String[] urls = {
                "http://example.com",
                "https://example.com/path?x=1",
                "ftp://example.com",
                "https://",
                "https://exa mple.com",
                "example.com"};
        String regex6 = "^https?://[^\\\\s]+$";
        Pattern pattern6 = Pattern.compile(regex6);
        for (String url : urls) {
            Matcher matcher6 = pattern6.matcher(url);
            if (matcher6.matches()) {                       //matches() — czy CAŁY string pasuje
                System.out.println("Correct: " + url);      //find() — znajdź fragmenty w tekście
            } else {
                System.out.println("Wrong: " + url);

            }

        }
        //matches():
        //Używasz, gdy:
        //-sprawdzasz poprawność (walidacja)
        //-interesuje Cię TAK / NIE
        //-regex ma opisywać całość string
        //Charakterystyka:
        //-próbuje dopasować od początku do końca
        //-nie przesuwa się po tekście
        //-zwykle używasz z ^ i $
        //Przykłady:
        //-czy to poprawny URL
        //-czy to numer telefonu
        //-czy hasło spełnia wymagania

        //find():
        //Używasz, gdy:
        //-tekst jest długi
        //-chcesz znaleźć wystąpienia czegoś w środku
        //-chcesz iterować po wynikach
        //Charakterystyka:
        //-szuka kolejnych dopasowań
        //-za każdym find() matcher przesuwa się dalej
        //-nie wymaga ^ i $
        //-często używasz z while
        //Przykłady:
        //-znajdź wszystkie maile w tekście
        //-wyciągnij liczby
        //-wyciągnij domeny

    }

}






