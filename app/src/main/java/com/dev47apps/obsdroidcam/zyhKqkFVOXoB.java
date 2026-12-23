package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ႧÉጫÚℶzᱢû㞭yᜉÅᢾÃ㠙Ä㺠ïᬤÝឋhἸô㩾KራÏⶱÂ㭘q㽍Íᴪk㜩F㷅V㬫çⲞOⴌÕⱘØ㯎X㮟Þ㠊ö㠢Òㅻä㟡oᎾB, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zyhKqkFVOXoB {
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final long m22086DjtfZs(long j) {
        return C2357xcbe65902.m25615qkFVOXoB(j << 1);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final long m22088fZsNJMl(long j) {
        return C2357xcbe65902.m25615qkFVOXoB((j << 1) + 1);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static final long m22089EcrQTnpuWeU(String str, boolean z) {
        int i;
        char cCharAt;
        char cCharAt2;
        int i2;
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        C2357xcbe65902.zyhKqkFVOX zyhkqkfvox = C2357xcbe65902.f23212EcrQTnpuWeUz;
        long jM25630EcrQTnpuWeUzy = zyhkqkfvox.m25630EcrQTnpuWeUzy();
        char cCharAt3 = str.charAt(0);
        int length2 = (cCharAt3 == '+' || cCharAt3 == '-') ? 1 : 0;
        boolean z2 = length2 > 0;
        boolean z3 = z2 && Pk.m18516zyhKq(str, '-', false, 2, null);
        if (length <= length2) {
            throw new IllegalArgumentException("No components");
        }
        char c = ':';
        char c2 = '0';
        if (str.charAt(length2) == 'P') {
            int i3 = length2 + 1;
            if (i3 == length) {
                throw new IllegalArgumentException();
            }
            boolean z4 = false;
            zyhKq zyhkq = null;
            while (i3 < length) {
                if (str.charAt(i3) != 'T') {
                    int i4 = i3;
                    while (true) {
                        if (i4 >= str.length()) {
                            i2 = length;
                            break;
                        }
                        char cCharAt4 = str.charAt(i4);
                        if (c2 > cCharAt4 || cCharAt4 >= c) {
                            i2 = length;
                            if (!Pk.m18521sNJMlCixm("+-.", cCharAt4, false, 2, null)) {
                                break;
                            }
                        } else {
                            i2 = length;
                        }
                        i4++;
                        length = i2;
                        c2 = '0';
                        c = ':';
                    }
                    N.m18267RSAaYb(str, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring = str.substring(i3, i4);
                    N.m18281oBRSAaY(strSubstring, "substring(...)");
                    if (strSubstring.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    int length3 = i3 + strSubstring.length();
                    if (length3 < 0 || length3 >= str.length()) {
                        throw new IllegalArgumentException("Missing unit for value " + strSubstring);
                    }
                    char cCharAt5 = str.charAt(length3);
                    i3 = length3 + 1;
                    zyhKq zyhkqM23282RSAaYb = AbstractC1742ixm.m23282RSAaYb(cCharAt5, z4);
                    if (zyhkq != null && zyhkq.compareTo(zyhkqM23282RSAaYb) <= 0) {
                        throw new IllegalArgumentException("Unexpected order of duration components");
                    }
                    int iM18519Cixm = Pk.m18519Cixm(strSubstring, '.', 0, false, 6, null);
                    if (zyhkqM23282RSAaYb != zyhKq.SECONDS || iM18519Cixm <= 0) {
                        jM25630EcrQTnpuWeUzy = C2357xcbe65902.m25604EcrQTnpuWeU(jM25630EcrQTnpuWeUzy, m22091DjtfZsNJMl(m22102zyhKqkFVOX(strSubstring), zyhkqM23282RSAaYb));
                    } else {
                        N.m18267RSAaYb(strSubstring, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring2 = strSubstring.substring(0, iM18519Cixm);
                        N.m18281oBRSAaY(strSubstring2, "substring(...)");
                        long jM25604EcrQTnpuWeU = C2357xcbe65902.m25604EcrQTnpuWeU(jM25630EcrQTnpuWeUzy, m22091DjtfZsNJMl(m22102zyhKqkFVOX(strSubstring2), zyhkqM23282RSAaYb));
                        N.m18267RSAaYb(strSubstring, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring3 = strSubstring.substring(iM18519Cixm);
                        N.m18281oBRSAaY(strSubstring3, "substring(...)");
                        jM25630EcrQTnpuWeUzy = C2357xcbe65902.m25604EcrQTnpuWeU(jM25604EcrQTnpuWeU, m22101OXoBRSAaYbL(Double.parseDouble(strSubstring3), zyhkqM23282RSAaYb));
                    }
                    z4 = z4;
                    zyhkq = zyhkqM23282RSAaYb;
                    length = i2;
                    c2 = '0';
                    c = ':';
                } else {
                    if (z4 || (i3 = i3 + 1) == length) {
                        throw new IllegalArgumentException();
                    }
                    z4 = true;
                }
            }
        } else {
            if (z) {
                throw new IllegalArgumentException();
            }
            char c3 = '0';
            if (Mk.m18196RSAaY(str, length2, "Infinity", 0, Math.max(length - length2, 8), true)) {
                jM25630EcrQTnpuWeUzy = zyhkqkfvox.m25632zyhKqkFVOX();
            } else {
                boolean z5 = !z2;
                if (z2 && str.charAt(length2) == '(' && Rk.m18716GPDjtfZsNJMl(str) == ')') {
                    length2++;
                    int i5 = length - 1;
                    if (length2 == i5) {
                        throw new IllegalArgumentException("No components");
                    }
                    i = i5;
                    z5 = true;
                } else {
                    i = length;
                }
                boolean z6 = false;
                zyhKq zyhkq2 = null;
                while (length2 < i) {
                    if (z6 && z5) {
                        while (length2 < str.length() && str.charAt(length2) == ' ') {
                            length2++;
                        }
                    }
                    int i6 = length2;
                    while (i6 < str.length() && ((c3 <= (cCharAt2 = str.charAt(i6)) && cCharAt2 < ':') || cCharAt2 == '.')) {
                        i6++;
                    }
                    N.m18267RSAaYb(str, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring4 = str.substring(length2, i6);
                    N.m18281oBRSAaY(strSubstring4, "substring(...)");
                    if (strSubstring4.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    int length4 = length2 + strSubstring4.length();
                    int i7 = length4;
                    while (i7 < str.length() && 'a' <= (cCharAt = str.charAt(i7)) && cCharAt < '{') {
                        i7++;
                    }
                    N.m18267RSAaYb(str, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring5 = str.substring(length4, i7);
                    N.m18281oBRSAaY(strSubstring5, "substring(...)");
                    length2 = length4 + strSubstring5.length();
                    zyhKq zyhkqM23283oBRSAaY = AbstractC1742ixm.m23283oBRSAaY(strSubstring5);
                    if (zyhkq2 != null && zyhkq2.compareTo(zyhkqM23283oBRSAaY) <= 0) {
                        throw new IllegalArgumentException("Unexpected order of duration components");
                    }
                    int iM18519Cixm2 = Pk.m18519Cixm(strSubstring4, '.', 0, false, 6, null);
                    if (iM18519Cixm2 > 0) {
                        N.m18267RSAaYb(strSubstring4, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring6 = strSubstring4.substring(0, iM18519Cixm2);
                        N.m18281oBRSAaY(strSubstring6, "substring(...)");
                        long jM25604EcrQTnpuWeU2 = C2357xcbe65902.m25604EcrQTnpuWeU(jM25630EcrQTnpuWeUzy, m22091DjtfZsNJMl(Long.parseLong(strSubstring6), zyhkqM23283oBRSAaY));
                        N.m18267RSAaYb(strSubstring4, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring7 = strSubstring4.substring(iM18519Cixm2);
                        N.m18281oBRSAaY(strSubstring7, "substring(...)");
                        jM25630EcrQTnpuWeUzy = C2357xcbe65902.m25604EcrQTnpuWeU(jM25604EcrQTnpuWeU2, m22101OXoBRSAaYbL(Double.parseDouble(strSubstring7), zyhkqM23283oBRSAaY));
                        if (length2 < i) {
                            throw new IllegalArgumentException("Fractional component must be last");
                        }
                    } else {
                        jM25630EcrQTnpuWeUzy = C2357xcbe65902.m25604EcrQTnpuWeU(jM25630EcrQTnpuWeUzy, m22091DjtfZsNJMl(Long.parseLong(strSubstring4), zyhkqM23283oBRSAaY));
                    }
                    zyhkq2 = zyhkqM23283oBRSAaY;
                    z6 = true;
                    c3 = '0';
                }
            }
        }
        return z3 ? C2357xcbe65902.m25614OXoBRSAa(jM25630EcrQTnpuWeUzy) : jM25630EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final long m22090lCixm(long j, int i) {
        return C2357xcbe65902.m25615qkFVOXoB((j << 1) + ((long) i));
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static final long m22091DjtfZsNJMl(long j, zyhKq zyhkq) {
        N.m18278jtfZsNJMlC(zyhkq, "unit");
        zyhKq zyhkq2 = zyhKq.NANOSECONDS;
        long jM24479ixm = AbstractC2032crQTnpuWeUzyh.m24479ixm(4611686018426999999L, zyhkq2, zyhkq);
        return ((-jM24479ixm) > j || j > jM24479ixm) ? m22088fZsNJMl(AbstractC0218Fe.m17456puWeUzyhK(AbstractC2032crQTnpuWeUzyh.m24478EcrQTnpuWeUzy(j, zyhkq, zyhKq.MILLISECONDS), -4611686018427387903L, 4611686018427387903L)) : m22086DjtfZs(AbstractC2032crQTnpuWeUzyh.m24479ixm(j, zyhkq, zyhkq2));
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static final long m22092RSAaYbLdHgwGP(long j) {
        return j / ((long) 1000000);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final long m22093qkFVOXoB(long j) {
        return (-4611686018426999999L > j || j >= 4611686018427000000L) ? m22088fZsNJMl(m22092RSAaYbLdHgwGP(j)) : m22086DjtfZs(j);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final long m22097YbLdHgwGPDjtfZsN(long j) {
        return (-4611686018426L > j || j >= 4611686018427L) ? m22088fZsNJMl(AbstractC0218Fe.m17456puWeUzyhK(j, -4611686018427387903L, 4611686018427387903L)) : m22086DjtfZs(m22098zyhKq(j));
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static final long m22098zyhKq(long j) {
        return j * ((long) 1000000);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static final long m22101OXoBRSAaYbL(double d, zyhKq zyhkq) {
        N.m18278jtfZsNJMlC(zyhkq, "unit");
        double dM24480zyhKqkFVOX = AbstractC2032crQTnpuWeUzyh.m24480zyhKqkFVOX(d, zyhkq, zyhKq.NANOSECONDS);
        if (Double.isNaN(dM24480zyhKqkFVOX)) {
            throw new IllegalArgumentException("Duration value cannot be NaN.");
        }
        long jM21638ixm = AbstractC1322v5.m21638ixm(dM24480zyhKqkFVOX);
        return (-4611686018426999999L > jM21638ixm || jM21638ixm >= 4611686018427000000L) ? m22097YbLdHgwGPDjtfZsN(AbstractC1322v5.m21638ixm(AbstractC2032crQTnpuWeUzyh.m24480zyhKqkFVOX(d, zyhkq, zyhKq.MILLISECONDS))) : m22086DjtfZs(jM21638ixm);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static final long m22102zyhKqkFVOX(String str) {
        char cCharAt;
        int length = str.length();
        int i = (length <= 0 || !Pk.m18521sNJMlCixm("+-", str.charAt(0), false, 2, null)) ? 0 : 1;
        if (length - i > 16) {
            int i2 = i;
            while (true) {
                if (i >= length) {
                    if (length - i2 <= 16) {
                        break;
                    }
                    return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 == '0') {
                    if (i2 == i) {
                        i2++;
                    }
                } else if ('1' > cCharAt2 || cCharAt2 >= ':') {
                    break;
                }
                i++;
            }
        }
        return (!Mk.m18203OXoBRSAa(str, "+", false, 2, null) || length <= 1 || '0' > (cCharAt = str.charAt(1)) || cCharAt >= ':') ? Long.parseLong(str) : Long.parseLong(Rk.m18719RSAaYbLdHgwGPDjt(str, 1));
    }
}
