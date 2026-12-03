import org.w3c.dom.ls.LSOutput;

import javax.swing.plaf.PanelUI;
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
    }

}


