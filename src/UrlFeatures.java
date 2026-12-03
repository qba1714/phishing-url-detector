
public class UrlFeatures {

    public static void wypiszZEfektem(String tekst) throws InterruptedException {
        for (char znak : tekst.toCharArray()) {
            System.out.print(znak);
            Thread.sleep(1);
        }
    }

    public static void main(String[] args) throws InterruptedException {

        String baner = "\u001B[38;2;245;200;210m" + ".-------. .---.  .---..-./`)    .-'''-. .---.  .---.   .-_'''-.     ___    _    ____    .-------.     ______      \n" +
                "\\  _(`)_ \\|   |  |_ _|\\ .-.')  / _     \\|   |  |_ _|  '_( )_   \\  .'   |  | | .'  __ `. |  _ _   \\   |    _ `''.  \n" +
                "| (_ o._)||   |  ( ' )/ `-' \\ (`' )/`--'|   |  ( ' ) |(_ o _)|  ' |   .'  | |/   '  \\  \\| ( ' )  |   | _ | ) _  \\ \n" +
                "|  (_,_) /|   '-(_{;}_)`-'`\"`(_ o _).   |   '-(_{;}_). (_,_)/___| .'  '_  | ||___|  /  ||(_ o _) /   |( ''_'  ) | \n" +
                "|   '-.-' |      (_,_) .---.  (_,_). '. |      (_,_) |  |  .-----.'   ( \\.-.|   _.-`   || (_,_).' __ | . (_) `. | \n" +
                "|   |     | _ _--.   | |   | .---.  \\  :| _ _--.   | '  \\  '-   .'' (`. _` /|.'   _    ||  |\\ \\  |  ||(_    ._) ' \n" +
                "|   |     |( ' ) |   | |   | \\    `-'  ||( ' ) |   |  \\  `-'`   | | (_ (_) _)|  _( )_  ||  | \\ `'   /|  (_.\\.' /  \n" +
                "/   )     (_{;}_)|   | |   |  \\       / (_{;}_)|   |   \\        /  \\ /  . \\ /\\ (_ o _) /|  |  \\    / |       .'   \n" +
                "`---'     '(_,_) '---' '---'   `-...-'  '(_,_) '---'    `'-...-'    ``-'`-''  '.(_,_).' ''-'   `'-'  '-----'`    " + "\u001B[0m\n";

        wypiszZEfektem(baner);

        String url = "http://login-verify.example.com/@secure";
        System.out.println("Długość:" + url.length());
        System.out.println("Ma @: " + url.contains("@"));
        System.out.println("Ma https:" + url.startsWith("https"));

        int liczbaKropek = 0;
        for (char znak : url.toCharArray()) {
            if (znak == '.') {
                liczbaKropek++;

            }
        }
        System.out.println("Liczba kropek:" + liczbaKropek);


        int liczbaMyslnikow = 0;
        for (char znak : url.toCharArray()) {
            if (znak == '-') {
                liczbaMyslnikow++;
            }
        }


        System.out.println("Liczba myślników:" + liczbaMyslnikow);

        String malyUrl = url.toLowerCase();
        int ryzyko = 0;
        if (!malyUrl.startsWith("https://")) {
            ryzyko += 20;
        }

        if (malyUrl.contains("@")) {
            ryzyko += 25;

        }
       String[] slowaPulapki = {"login", "verify", "secure", "bank"};
        for (String slowo : slowaPulapki) {
            if (malyUrl.contains(slowo)){
                ryzyko += 25;
                break;
            }
        }


        if (liczbaKropek > 3)
            ryzyko += 15;
        if (liczbaMyslnikow > 1)
            ryzyko += 15;

        System.out.println("Ryzyko: " + ryzyko);

        int bezpieczny = 100 - ryzyko;
        String czerwony = "\u001B[31m";
        String zielony = "\u001B[32m";
        String reset = "\u001B[0m";

        if (ryzyko >= 50) {
            System.out.println(czerwony + "PHISHING! Ryzyko: " + ryzyko + "%, bezpieczny: " + bezpieczny + "%" + reset);

        } else {
            System.out.println(zielony + "BEZPIECZNY! Ryzyko: " + ryzyko + "%, bezpieczny: " + bezpieczny + "%" + reset );
        }

    }

}


