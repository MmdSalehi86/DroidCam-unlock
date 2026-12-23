package com.dev47apps.obsdroidcam;

import com.applovin.shadow.okhttp3.internal.http.DatesKt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㐶ãᐛæぉYፆÐἡbⷋÓ㻇LᐥdᙈHᐨì㰑g㘐wኬáᚉGὕP㞨D㐯j㢣Çㅲt㿵â㓛ÛᄗfᅿÁሒàᑆZ㫔è㻄Ùᅓs㫝NᾓJᚚÀ㤠ð㷗M, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2073xd68f2968 {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f22452EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f22453RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean f22454lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f22455ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean f22456puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f22457zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean f22458jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean f22459qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String f22460oBRSAaY;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final zyhKqkFVOX f22448fZsNJMl = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final Pattern f22450YbLdHgwGPDjtfZsN = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final Pattern f22447DjtfZs = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final Pattern f22449qkFVOXoB = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static final Pattern f22451zyhKq = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㐶ãᐛæぉYፆÐἡbⷋÓ㻇LᐥdᙈHᐨì㰑g㘐wኬáᚉGὕP㞨D㐯j㢣Çㅲt㿵â㓛ÛᄗfᅿÁሒàᑆZ㫔è㻄Ùᅓs㫝NᾓJᚚÀ㤠ð㷗M$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean m24684EcrQTnpuWeUzy(String str, String str2) {
            if (N.m18265EcrQTnpuWeUzy(str, str2)) {
                return true;
            }
            return Mk.m18210hKqkFVOX(str, str2, false, 2, null) && str.charAt((str.length() - str2.length()) - 1) == '.' && !Jp.m17807lCixm(str);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final C2073xd68f2968 m24685RSAaYb(long j, C2102zyhKqkFVOXoB c2102zyhKqkFVOXoB, String str) {
            long j2;
            N.m18278jtfZsNJMlC(c2102zyhKqkFVOXoB, "url");
            N.m18278jtfZsNJMlC(str, "setCookie");
            int iM17842OXoBRSAaYbL = Jp.m17842OXoBRSAaYbL(str, ';', 0, 0, 6, null);
            int iM17842OXoBRSAaYbL2 = Jp.m17842OXoBRSAaYbL(str, '=', 0, iM17842OXoBRSAaYbL, 2, null);
            C2073xd68f2968 c2073xd68f2968 = null;
            if (iM17842OXoBRSAaYbL2 == iM17842OXoBRSAaYbL) {
                return null;
            }
            String strM17849tfZsNJMlCixm = Jp.m17849tfZsNJMlCixm(str, 0, iM17842OXoBRSAaYbL2, 1, null);
            if (strM17849tfZsNJMlCixm.length() == 0 || Jp.m17850hKqkFVOX(strM17849tfZsNJMlCixm) != -1) {
                return null;
            }
            String strM17811LdHgwGPDjtfZ = Jp.m17811LdHgwGPDjtfZ(str, iM17842OXoBRSAaYbL2 + 1, iM17842OXoBRSAaYbL);
            if (Jp.m17850hKqkFVOX(strM17811LdHgwGPDjtfZ) != -1) {
                return null;
            }
            int i = iM17842OXoBRSAaYbL + 1;
            int length = str.length();
            String strM24689jtfZsNJMlC = null;
            String str2 = null;
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = true;
            long jM24687puWeUzyhK = -1;
            long jM24690qkFVOXoBRSAaY = DatesKt.MAX_DATE;
            while (i < length) {
                int iM17805EcrQTnpuWeU = Jp.m17805EcrQTnpuWeU(str, ';', i, length);
                int iM17805EcrQTnpuWeU2 = Jp.m17805EcrQTnpuWeU(str, '=', i, iM17805EcrQTnpuWeU);
                String strM17811LdHgwGPDjtfZ2 = Jp.m17811LdHgwGPDjtfZ(str, i, iM17805EcrQTnpuWeU2);
                String strM17811LdHgwGPDjtfZ3 = iM17805EcrQTnpuWeU2 < iM17805EcrQTnpuWeU ? Jp.m17811LdHgwGPDjtfZ(str, iM17805EcrQTnpuWeU2 + 1, iM17805EcrQTnpuWeU) : "";
                C2073xd68f2968 c2073xd68f2969 = c2073xd68f2968;
                if (Mk.m18205EcrQTnpuWeUz(strM17811LdHgwGPDjtfZ2, "expires", true)) {
                    try {
                        jM24690qkFVOXoBRSAaY = m24690qkFVOXoBRSAaY(strM17811LdHgwGPDjtfZ3, 0, strM17811LdHgwGPDjtfZ3.length());
                        z2 = true;
                    } catch (NumberFormatException | IllegalArgumentException unused) {
                    }
                } else if (Mk.m18205EcrQTnpuWeUz(strM17811LdHgwGPDjtfZ2, "max-age", true)) {
                    jM24687puWeUzyhK = m24687puWeUzyhK(strM17811LdHgwGPDjtfZ3);
                    z2 = true;
                } else if (Mk.m18205EcrQTnpuWeUz(strM17811LdHgwGPDjtfZ2, "domain", true)) {
                    strM24689jtfZsNJMlC = m24689jtfZsNJMlC(strM17811LdHgwGPDjtfZ3);
                    z4 = false;
                } else if (Mk.m18205EcrQTnpuWeUz(strM17811LdHgwGPDjtfZ2, "path", true)) {
                    str2 = strM17811LdHgwGPDjtfZ3;
                } else if (Mk.m18205EcrQTnpuWeUz(strM17811LdHgwGPDjtfZ2, "secure", true)) {
                    z3 = true;
                } else if (Mk.m18205EcrQTnpuWeUz(strM17811LdHgwGPDjtfZ2, "httponly", true)) {
                    z = true;
                }
                i = iM17805EcrQTnpuWeU + 1;
                c2073xd68f2968 = c2073xd68f2969;
            }
            C2073xd68f2968 c2073xd68f29610 = c2073xd68f2968;
            if (jM24687puWeUzyhK == Long.MIN_VALUE) {
                j2 = Long.MIN_VALUE;
            } else if (jM24687puWeUzyhK != -1) {
                long j3 = j + (jM24687puWeUzyhK <= 9223372036854775L ? jM24687puWeUzyhK * ((long) 1000) : Long.MAX_VALUE);
                j2 = (j3 < j || j3 > DatesKt.MAX_DATE) ? 253402300799999L : j3;
            } else {
                j2 = jM24690qkFVOXoBRSAaY;
            }
            String strM24738puWeUzyhK = c2102zyhKqkFVOXoB.m24738puWeUzyhK();
            if (strM24689jtfZsNJMlC == null) {
                strM24689jtfZsNJMlC = strM24738puWeUzyhK;
            } else if (!m24684EcrQTnpuWeUzy(strM24738puWeUzyhK, strM24689jtfZsNJMlC)) {
                return c2073xd68f29610;
            }
            if (strM24738puWeUzyhK.length() != strM24689jtfZsNJMlC.length() && PublicSuffixDatabase.INSTANCE.m46675ixm().m46670ixm(strM24689jtfZsNJMlC) == null) {
                return c2073xd68f29610;
            }
            String strSubstring = "/";
            if (str2 == null || !Mk.m18203OXoBRSAa(str2, "/", false, 2, c2073xd68f29610)) {
                String strM24730RSAaYb = c2102zyhKqkFVOXoB.m24730RSAaYb();
                int iM18511kFVOXoBRSAaY = Pk.m18511kFVOXoBRSAaY(strM24730RSAaYb, '/', 0, false, 6, null);
                if (iM18511kFVOXoBRSAaY != 0) {
                    strSubstring = strM24730RSAaYb.substring(0, iM18511kFVOXoBRSAaY);
                    N.m18281oBRSAaY(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                str2 = strSubstring;
            }
            return new C2073xd68f2968(strM17849tfZsNJMlCixm, strM17811LdHgwGPDjtfZ, j2, strM24689jtfZsNJMlC, str2, z3, z, z2, z4, null);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final C2073xd68f2968 m24686ixm(C2102zyhKqkFVOXoB c2102zyhKqkFVOXoB, String str) {
            N.m18278jtfZsNJMlC(c2102zyhKqkFVOXoB, "url");
            N.m18278jtfZsNJMlC(str, "setCookie");
            return m24685RSAaYb(System.currentTimeMillis(), c2102zyhKqkFVOXoB, str);
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final long m24687puWeUzyhK(String str) {
            try {
                long j = Long.parseLong(str);
                if (j <= 0) {
                    return Long.MIN_VALUE;
                }
                return j;
            } catch (NumberFormatException e) {
                if (new C0488cf("-?\\d+").m19754EcrQTnpuWeUzy(str)) {
                    return Mk.m18203OXoBRSAa(str, "-", false, 2, null) ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
                throw e;
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int m24688zyhKqkFVOX(String str, int i, int i2, boolean z) {
            while (i < i2) {
                int i3 = i + 1;
                char cCharAt = str.charAt(i);
                if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || (cCharAt <= '9' && '0' <= cCharAt) || ((cCharAt <= 'z' && 'a' <= cCharAt) || ((cCharAt <= 'Z' && 'A' <= cCharAt) || cCharAt == ':'))) == (!z)) {
                    return i;
                }
                i = i3;
            }
            return i2;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final String m24689jtfZsNJMlC(String str) {
            if (Mk.m18210hKqkFVOX(str, ".", false, 2, null)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String strM24619oBRSAaY = AbstractC2046lCixm.m24619oBRSAaY(Pk.m18492yhKqkFVOXoB(str, "."));
            if (strM24619oBRSAaY != null) {
                return strM24619oBRSAaY;
            }
            throw new IllegalArgumentException();
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final long m24690qkFVOXoBRSAaY(String str, int i, int i2) {
            int iM24688zyhKqkFVOX = m24688zyhKqkFVOX(str, i, i2, false);
            Matcher matcher = C2073xd68f2968.f22451zyhKq.matcher(str);
            int i3 = -1;
            int i4 = -1;
            int i5 = -1;
            int iM18533MlCixm = -1;
            int i6 = -1;
            int i7 = -1;
            while (iM24688zyhKqkFVOX < i2) {
                int iM24688zyhKqkFVOX2 = m24688zyhKqkFVOX(str, iM24688zyhKqkFVOX + 1, i2, true);
                matcher.region(iM24688zyhKqkFVOX, iM24688zyhKqkFVOX2);
                if (i4 == -1 && matcher.usePattern(C2073xd68f2968.f22451zyhKq).matches()) {
                    String strGroup = matcher.group(1);
                    N.m18281oBRSAaY(strGroup, "matcher.group(1)");
                    i4 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    N.m18281oBRSAaY(strGroup2, "matcher.group(2)");
                    i6 = Integer.parseInt(strGroup2);
                    String strGroup3 = matcher.group(3);
                    N.m18281oBRSAaY(strGroup3, "matcher.group(3)");
                    i7 = Integer.parseInt(strGroup3);
                } else if (i5 == -1 && matcher.usePattern(C2073xd68f2968.f22449qkFVOXoB).matches()) {
                    String strGroup4 = matcher.group(1);
                    N.m18281oBRSAaY(strGroup4, "matcher.group(1)");
                    i5 = Integer.parseInt(strGroup4);
                } else if (iM18533MlCixm == -1 && matcher.usePattern(C2073xd68f2968.f22447DjtfZs).matches()) {
                    String strGroup5 = matcher.group(1);
                    N.m18281oBRSAaY(strGroup5, "matcher.group(1)");
                    Locale locale = Locale.US;
                    N.m18281oBRSAaY(locale, "US");
                    String lowerCase = strGroup5.toLowerCase(locale);
                    N.m18281oBRSAaY(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    String strPattern = C2073xd68f2968.f22447DjtfZs.pattern();
                    N.m18281oBRSAaY(strPattern, "MONTH_PATTERN.pattern()");
                    iM18533MlCixm = Pk.m18533MlCixm(strPattern, lowerCase, 0, false, 6, null) / 4;
                } else if (i3 == -1 && matcher.usePattern(C2073xd68f2968.f22450YbLdHgwGPDjtfZsN).matches()) {
                    String strGroup6 = matcher.group(1);
                    N.m18281oBRSAaY(strGroup6, "matcher.group(1)");
                    i3 = Integer.parseInt(strGroup6);
                }
                iM24688zyhKqkFVOX = m24688zyhKqkFVOX(str, iM24688zyhKqkFVOX2 + 1, i2, false);
            }
            if (70 <= i3 && i3 < 100) {
                i3 += 1900;
            }
            if (i3 >= 0 && i3 < 70) {
                i3 += 2000;
            }
            if (i3 < 1601) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (iM18533MlCixm == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (1 > i5 || i5 >= 32) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i4 < 0 || i4 >= 24) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i6 < 0 || i6 >= 60) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i7 < 0 || i7 >= 60) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(Jp.f17131jtfZsNJMlC);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i3);
            gregorianCalendar.set(2, iM18533MlCixm - 1);
            gregorianCalendar.set(5, i5);
            gregorianCalendar.set(11, i4);
            gregorianCalendar.set(12, i6);
            gregorianCalendar.set(13, i7);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final List m24691oBRSAaY(C2102zyhKqkFVOXoB c2102zyhKqkFVOXoB, C2303MlCixm c2303MlCixm) {
            N.m18278jtfZsNJMlC(c2102zyhKqkFVOXoB, "url");
            N.m18278jtfZsNJMlC(c2303MlCixm, "headers");
            List listM25480zyhKq = c2303MlCixm.m25480zyhKq("Set-Cookie");
            int size = listM25480zyhKq.size();
            ArrayList arrayList = null;
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                C2073xd68f2968 c2073xd68f2968M24686ixm = m24686ixm(c2102zyhKqkFVOXoB, (String) listM25480zyhKq.get(i));
                if (c2073xd68f2968M24686ixm != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(c2073xd68f2968M24686ixm);
                }
                i = i2;
            }
            if (arrayList == null) {
                return AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
            }
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            N.m18281oBRSAaY(listUnmodifiableList, "{\n        Collections.un…ableList(cookies)\n      }");
            return listUnmodifiableList;
        }

        public zyhKqkFVOX() {
        }
    }

    public /* synthetic */ C2073xd68f2968(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, AbstractC2384x95afd76d abstractC2384x95afd76d) {
        this(str, str2, j, str3, str4, z, z2, z3, z4);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2073xd68f2968)) {
            return false;
        }
        C2073xd68f2968 c2073xd68f2968 = (C2073xd68f2968) obj;
        return N.m18265EcrQTnpuWeUzy(c2073xd68f2968.f22457zyhKqkFVOX, this.f22457zyhKqkFVOX) && N.m18265EcrQTnpuWeUzy(c2073xd68f2968.f22452EcrQTnpuWeUzy, this.f22452EcrQTnpuWeUzy) && c2073xd68f2968.f22455ixm == this.f22455ixm && N.m18265EcrQTnpuWeUzy(c2073xd68f2968.f22453RSAaYb, this.f22453RSAaYb) && N.m18265EcrQTnpuWeUzy(c2073xd68f2968.f22460oBRSAaY, this.f22460oBRSAaY) && c2073xd68f2968.f22458jtfZsNJMlC == this.f22458jtfZsNJMlC && c2073xd68f2968.f22459qkFVOXoBRSAaY == this.f22459qkFVOXoBRSAaY && c2073xd68f2968.f22456puWeUzyhK == this.f22456puWeUzyhK && c2073xd68f2968.f22454lCixm == this.f22454lCixm;
    }

    public int hashCode() {
        return ((((((((((((((((527 + this.f22457zyhKqkFVOX.hashCode()) * 31) + this.f22452EcrQTnpuWeUzy.hashCode()) * 31) + AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.f22455ixm)) * 31) + this.f22453RSAaYb.hashCode()) * 31) + this.f22460oBRSAaY.hashCode()) * 31) + AbstractC1606lCixm.m22674zyhKqkFVOX(this.f22458jtfZsNJMlC)) * 31) + AbstractC1606lCixm.m22674zyhKqkFVOX(this.f22459qkFVOXoBRSAaY)) * 31) + AbstractC1606lCixm.m22674zyhKqkFVOX(this.f22456puWeUzyhK)) * 31) + AbstractC1606lCixm.m22674zyhKqkFVOX(this.f22454lCixm);
    }

    public String toString() {
        return m24677qkFVOXoB(false);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final boolean m24674DjtfZs() {
        return this.f22458jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final String m24675fZsNJMl() {
        return this.f22460oBRSAaY;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final String m24676lCixm() {
        return this.f22457zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final String m24677qkFVOXoB(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(m24676lCixm());
        sb.append('=');
        sb.append(m24680zyhKq());
        if (m24679YbLdHgwGPDjtfZsN()) {
            if (m24681jtfZsNJMlC() == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(AbstractC1763EcrQTnpuWeU.m23367EcrQTnpuWeUzy(new Date(m24681jtfZsNJMlC())));
            }
        }
        if (!m24682qkFVOXoBRSAaY()) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(m24683oBRSAaY());
        }
        sb.append("; path=");
        sb.append(m24675fZsNJMl());
        if (m24674DjtfZs()) {
            sb.append("; secure");
        }
        if (m24678puWeUzyhK()) {
            sb.append("; httponly");
        }
        String string = sb.toString();
        N.m18281oBRSAaY(string, "toString()");
        return string;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean m24678puWeUzyhK() {
        return this.f22459qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m24679YbLdHgwGPDjtfZsN() {
        return this.f22456puWeUzyhK;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final String m24680zyhKq() {
        return this.f22452EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final long m24681jtfZsNJMlC() {
        return this.f22455ixm;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean m24682qkFVOXoBRSAaY() {
        return this.f22454lCixm;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String m24683oBRSAaY() {
        return this.f22453RSAaYb;
    }

    public C2073xd68f2968(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f22457zyhKqkFVOX = str;
        this.f22452EcrQTnpuWeUzy = str2;
        this.f22455ixm = j;
        this.f22453RSAaYb = str3;
        this.f22460oBRSAaY = str4;
        this.f22458jtfZsNJMlC = z;
        this.f22459qkFVOXoBRSAaY = z2;
        this.f22456puWeUzyhK = z3;
        this.f22454lCixm = z4;
    }
}
