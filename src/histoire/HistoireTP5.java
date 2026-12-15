package histoire;

import personnages.Commercant;
import personnages.Yakuza;
import personnages.Ronin;
import personnages.Samourai;
import personnages.Traitre;

public class HistoireTP5 {

	public static void main(String[] args) {
		Commercant marco = new Commercant("Marco", 20);
		Commercant chonin = new Commercant("Chonin", 40);
		Commercant kumi = new Commercant("Kumi", 10);
		Yakuza yaku = new Yakuza("Yaku le noir", "whisky", 30, "Warsong");
		Ronin roro = new Ronin("Roro", "shochu", 60);
		
		marco.faireConaissanceAvec(roro);
		marco.faireConaissanceAvec(yaku);
		marco.faireConaissanceAvec(chonin);
		marco.faireConaissanceAvec(kumi);
		marco.listerConaissances();
		roro.listerConaissances();
		yaku.listerConaissances();
		
		Samourai akimoto = new Samourai("Akimoto", "saké", 80, "Myiamoto");
		akimoto.faireConaissanceAvec(marco);
		akimoto.listerConaissances();
		akimoto.boire("thé");
		
		Traitre masako = new Traitre("Masako", "whisky", 100, "Myiamoto");
		masako.direBonjour();
	}
	
}
