package com.quizmaster.pk;

import java.util.ArrayList;
import java.util.List;

/** Saare sawal yahan hain. Naye sawal add karne ke liye bas q(...) ki line copy karo. */
public class QuestionBank {

    public static final String GK = "gk";
    public static final String PAKISTAN = "pakistan";
    public static final String CRICKET = "cricket";
    public static final String ISLAM = "islam";

    public static class Question {
        public final String text;
        public final String[] options; // options[0] hamesha sahi jawab hai
        public final int correct = 0;

        Question(String text, String right, String w1, String w2, String w3) {
            this.text = text;
            this.options = new String[]{right, w1, w2, w3};
        }
    }

    public static String getTitle(String category) {
        switch (category) {
            case GK:
                return "Aam Maloomat";
            case PAKISTAN:
                return "Pakistan";
            case CRICKET:
                return "Cricket";
            default:
                return "Islamiyat";
        }
    }

    private static Question q(String text, String right, String w1, String w2, String w3) {
        return new Question(text, right, w1, w2, w3);
    }

    public static List<Question> get(String category) {
        List<Question> list = new ArrayList<>();
        switch (category) {
            case GK:
                list.add(q("Pakistan ka darul hukumat kaun sa shehar hai?", "Islamabad", "Karachi", "Lahore", "Peshawar"));
                list.add(q("Duniya ka sabse bada samundar kaun sa hai?", "Pacific", "Atlantic", "Indian", "Arctic"));
                list.add(q("Baalig insaan ke jism mein haddiyon ki tadaad kitni hoti hai?", "206", "186", "216", "306"));
                list.add(q("Suraj kis simt se nikalta hai?", "Mashriq", "Maghrib", "Shumal", "Junoob"));
                list.add(q("Pani ka chemical formula kya hai?", "H2O", "CO2", "O2", "NaCl"));
                list.add(q("Pakistan ka sabse bada shehar kaun sa hai?", "Karachi", "Lahore", "Islamabad", "Faisalabad"));
                list.add(q("Duniya ka sabse unchaa pahad kaun sa hai?", "Mount Everest", "K2", "Kanchenjunga", "Makalu"));
                list.add(q("Sabse tez daudne wala janwar kaun sa hai?", "Cheetah", "Sher", "Ghora", "Hiran"));
                list.add(q("Insani dil ke kitne khane (chambers) hote hain?", "4", "2", "3", "5"));
                list.add(q("Paudhe roshni se apni khuraak banane ke amal ko kya kehte hain?", "Photosynthesis", "Respiration", "Digestion", "Evaporation"));
                list.add(q("Raqbay ke lihaaz se duniya ka sabse bada mulk kaun sa hai?", "Russia", "China", "Canada", "Amreeka"));
                list.add(q("Ek aam saal mein kitne din hote hain?", "365", "360", "364", "370"));
                break;

            case PAKISTAN:
                list.add(q("Pakistan kis tareekh ko azad hua?", "14 August 1947", "23 March 1940", "6 September 1965", "25 December 1876"));
                list.add(q("Quaid-e-Azam ki paidaish kis shehar mein hui?", "Karachi", "Lahore", "Hyderabad", "Multan"));
                list.add(q("Allama Iqbal ko kis laqab se pukara jata hai?", "Shair-e-Mashriq", "Baba-e-Qaum", "Quaid-e-Millat", "Fakhr-e-Pakistan"));
                list.add(q("Pakistan ka qaumi phool kaun sa hai?", "Chambeli", "Gulab", "Sooraj Mukhi", "Kanwal"));
                list.add(q("Pakistan ka qaumi janwar kaun sa hai?", "Markhor", "Sher", "Cheetah", "Hiran"));
                list.add(q("Pakistan ka sabse lamba darya kaun sa hai?", "Darya-e-Sindh", "Jhelum", "Chenab", "Ravi"));
                list.add(q("K2 pahad Pakistan ke kis ilaqay mein hai?", "Gilgit-Baltistan", "Balochistan", "Sindh", "Punjab"));
                list.add(q("Pakistan ka qaumi khel kaun sa hai?", "Field Hockey", "Cricket", "Kabaddi", "Squash"));
                list.add(q("Pakistan ke pehle Governor General kaun the?", "Quaid-e-Azam", "Liaquat Ali Khan", "Khawaja Nazimuddin", "Iskander Mirza"));
                list.add(q("Qarardad-e-Lahore kis saal pass hui?", "1940", "1930", "1947", "1935"));
                list.add(q("Pakistan mein kitne soobay hain?", "4", "3", "5", "6"));
                list.add(q("Pakistan ka qaumi tarana kis ne likha?", "Hafeez Jalandhari", "Allama Iqbal", "Faiz Ahmed Faiz", "Ahmed Faraz"));
                break;

            case CRICKET:
                list.add(q("Pakistan ne pehla Cricket World Cup kis saal jeeta?", "1992", "1987", "1996", "1999"));
                list.add(q("1992 World Cup mein Pakistan ke captain kaun the?", "Imran Khan", "Javed Miandad", "Wasim Akram", "Inzamam-ul-Haq"));
                list.add(q("Shoaib Akhtar ko kis naam se jaana jata hai?", "Rawalpindi Express", "Sultan of Swing", "Boom Boom", "Lahore Qalandar"));
                list.add(q("Pakistan ne T20 World Cup kis saal jeeta?", "2009", "2007", "2012", "2016"));
                list.add(q("Pakistan ne Champions Trophy kis saal jeeta?", "2017", "2009", "2013", "2021"));
                list.add(q("1986 Sharjah mein aakhri ball par Javed Miandad ne kya maara?", "Chakka (six)", "Chauka (four)", "Single", "Wicket gira"));
                list.add(q("Wasim Akram ka mashhoor laqab kya hai?", "Sultan of Swing", "Rawalpindi Express", "Boom Boom", "Little Master"));
                list.add(q("Cricket mein maidan par ek team ke kitne khiladi khelte hain?", "11", "9", "10", "12"));
                list.add(q("T20 match mein ek team kitne over khelti hai?", "20", "10", "50", "25"));
                list.add(q("Shahid Afridi ko kis naam se pukara jata hai?", "Boom Boom", "Rawalpindi Express", "Sultan of Swing", "Mr. Cricket"));
                list.add(q("Cricket pitch kitne gaz (yards) lambi hoti hai?", "22", "20", "25", "30"));
                list.add(q("Babar Azam ka taluq kis shehar se hai?", "Lahore", "Karachi", "Peshawar", "Quetta"));
                break;

            default: // ISLAM
                list.add(q("Islam ke arkaan kitne hain?", "5", "4", "6", "7"));
                list.add(q("Quran Majeed mein kitne paare (para) hain?", "30", "28", "40", "114"));
                list.add(q("Pehli wahi kis jagah naazil hui?", "Ghaar-e-Hira", "Ghaar-e-Saur", "Masjid-e-Nabawi", "Kaaba"));
                list.add(q("Rozay kis mahine mein farz hain?", "Ramzan", "Shaban", "Rajab", "Muharram"));
                list.add(q("Quran ki sabse lambi surat kaun si hai?", "Surah Al-Baqarah", "Surah Yaseen", "Surah Al-Imran", "Surah Al-Kausar"));
                list.add(q("Hajj kahan ada kiya jata hai?", "Makkah Mukarramah", "Madina Munawwara", "Jeddah", "Quds"));
                list.add(q("Hamare Nabi Muhammad (SAW) ki paidaish kis shehar mein hui?", "Makkah", "Madina", "Taif", "Quds"));
                list.add(q("Roz kitni namazen farz hain?", "5", "3", "4", "6"));
                list.add(q("Quran ki sabse chhoti surat kaun si hai?", "Surah Al-Kausar", "Surah Al-Ikhlas", "Surah Al-Falaq", "Surah An-Nas"));
                list.add(q("Islam ke pehle khalifa kaun the?", "Hazrat Abu Bakr Siddiq (RA)", "Hazrat Umar (RA)", "Hazrat Usman (RA)", "Hazrat Ali (RA)"));
                list.add(q("Eid-ul-Fitr kis mahine ki pehli tareekh ko hoti hai?", "Shawwal", "Ramzan", "Zil-Hajj", "Muharram"));
                list.add(q("Quran Majeed kis zaban mein naazil hua?", "Arabic", "Urdu", "Farsi", "Ibrani"));
                break;
        }
        return list;
    }
}
