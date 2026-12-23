package com.dev47apps.obsdroidcam;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Rk extends Qk {
    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public static char m18716GPDjtfZsNJMl(CharSequence charSequence) {
        N.m18278jtfZsNJMlC(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(Pk.m18508LdHgwGPDjtfZ(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public static CharSequence m18717sNJMl(CharSequence charSequence) {
        N.m18278jtfZsNJMlC(charSequence, "<this>");
        return new StringBuilder(charSequence).reverse();
    }

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public static char m18718NJMlC(CharSequence charSequence) {
        N.m18278jtfZsNJMlC(charSequence, "<this>");
        int length = charSequence.length();
        if (length == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (length == 1) {
            return charSequence.charAt(0);
        }
        throw new IllegalArgumentException("Char sequence has more than one element.");
    }

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public static String m18719RSAaYbLdHgwGPDjt(String str, int i) {
        N.m18278jtfZsNJMlC(str, "<this>");
        if (i >= 0) {
            String strSubstring = str.substring(AbstractC0218Fe.m17452RSAaYb(i, str.length()));
            N.m18281oBRSAaY(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public static String m18720(String str, int i) {
        N.m18278jtfZsNJMlC(str, "<this>");
        if (i >= 0) {
            return m18721sNJMlCixm(str, AbstractC0218Fe.m17451EcrQTnpuWeUzy(str.length() - i, 0));
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public static String m18721sNJMlCixm(String str, int i) {
        N.m18278jtfZsNJMlC(str, "<this>");
        if (i >= 0) {
            String strSubstring = str.substring(0, AbstractC0218Fe.m17452RSAaYb(i, str.length()));
            N.m18281oBRSAaY(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }
}
