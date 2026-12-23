package com.dev47apps.obsdroidcam;

import android.util.Log;
import com.applovin.shadow.okio.Utf8;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class UB {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final byte[][] f17869zyhKqkFVOX = {new byte[]{45, -73, 46, -52, 99, 2, 86, 11, 35, 105, 90, -55, 45, 116, 7, 102}, new byte[]{88, -76, 73, -80, -6, -42, -121, 72, 18, 69, -7, -122, -106, 109, -21, 122}, new byte[]{39, 28, 124, -4, 18, -36, 103, 52, -81, 102, 121, 51, 92, -118, -14, -104}, new byte[]{-90, -73, -17, 36, -31, 76, -107, 62, 85, -76, 47, -106, -69, 49, -34, -47}, new byte[]{76, -59, -123, -104, -35, 10, 87, -87, 91, -84, -1, -109, 50, -39, 44, 118}, new byte[]{-82, -53, -43, 20, 48, 89, -35, 100, -26, 12, -54, 26, -59, 24, -65, -63}, new byte[]{7, 2, -108, -119, -104, -83, 26, 98, -122, 90, 12, -15, -34, 126, -76, -114}};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final byte[] f17858EcrQTnpuWeUzy = {4, 0, 0, 3, 1, 2, 4, 2, 5};

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final byte[][] f17867ixm = {new byte[]{124, 71, -124, -70, -19, 7, 81, -96, 113, 42, -73, 21, -59, -44, 45, 119, 77, -64, -123, -101, 95, 11, 88, -87, 107, 46, -2, -103, 48, 91, 45, 119, 76}, new byte[]{-5, 61, 86, -77, 70, -116, 17, 54, -80, 116, 56, -55, 125, -53, -29, -75, -17, 17, -116, 19, -124, -99, -112, 9, -96, 61, -2, 121, 91, -45, 121, 119, 68}, new byte[]{-88, -4, -7, 103, -105, -6, -58, 60, -30, -96, -10, 22, -88, -12, 118, -8, 101, -55, 86, 41, -6, -112, 83, 110, -119, -82, -55, 8, -21, 43, 125, 79, -103}, new byte[]{-108, -112, -5, 97, 45, 74, 99, -48, 96, -41, 106, 71, 40, -122, 92, -122, -54, -38, 99, 55, -101, 122, -6, 13, 115, 44, 114, 53, -54, -6, -100, -57, -18}, new byte[]{-28, 27, 34, -58, 64, -108, -20, 9, 103, -82, 50, -71, -93, -15, 16, -33, -6, 71, 64, -126, -116, -14, -117, 96, -1, -67, 25, 124, -47, -25, -85, -65, -116}, new byte[]{-65, -104, -108, -70, 16, -49, -69, 106, 39, 50, 98, -53, -96, 119, -24, -66, 56, 118, 54, -21, 122, 0, -53, -128, 84, -64, 37, 97, 42, -30, -62, 100, -104}, new byte[]{42, 89, 43, -44, 15, -50, 5, -58, 36, 79, 20, 1, -64, 97, 79, 0, -14, -106, 88, 97, -107, -48, 24, 112, -38, 109, -10, 87, -63, -31, 22, 120, 74}, new byte[]{98, -76, -3, 60, 87, -50, 114, -6, -10, 29, 60, -83, -99, 43, -40, 49, -42, -9, 79, 30, 110, -11, 110, -109, -65, 97, -23, 109, -128, -2, 127, -46, 32}, new byte[]{-117, -57, 27, -30, -28, 17, -113, -96, -100, -89, 99, -101, -60, 91, -37, -87, -100, 77, 112, -77, -99, 53, 53, -120, 119, 14, -55, 27, -59, 25}};

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final byte[][] f17860RSAaYb = {new byte[]{33, 18, 30, 115, 112, -65}, new byte[]{-8, 106, 115, -65, 52, 57}, new byte[]{-8, 74, 89, Utf8.REPLACEMENT_BYTE, 46, 53}, new byte[]{-41, 90, 22, 91, 70, 56}, new byte[]{41, 105, 52, -39, 4, 73}, new byte[]{-42, -53, -57, -127, -28, 1}, new byte[]{59, 83, 112, 79, 26, 126}, new byte[]{-2, -61, 74, 25, -68, -86}};

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final byte[][] f17876oBRSAaY = {new byte[]{122, -12, -32, -4, -18}, new byte[]{26, -128, 75, -12, 86}, new byte[]{73, -124, 22, -6, 2}, new byte[]{-98, -45, -119, 65, -124}, new byte[]{110, -42, 113, -122, -50}, new byte[]{69, 120, 68, -55, 112}, new byte[]{124, -89, -29, -7, -68}, new byte[]{18, 125, 26, -60, 35}, new byte[]{-92}};

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final byte[][] f17872jtfZsNJMlC = {new byte[]{15, 115, 87}, new byte[]{-6, -116, 54}, new byte[]{49, 68, -67}, new byte[]{-54, 33, -99}, new byte[]{23, -41, 5}, new byte[]{-89, 119, 43}, new byte[]{-52, 51}};

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final char[] f17873qkFVOXoBRSAaY = {'G', 'e', 't', ' ', 'p', 'r', 'o', ' ', 'u', 'p', 'g', 'r', 'a', 'd', 'e', ' ', 'f', 'o', 'r', ' ', 'H', 'D', ' ', 'v', 'i', 'd', 'e', 'o'};

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final char[] f17868puWeUzyhK = {'u', 's', 'i', 'n', 'g', ' ', 'd', 'r', 'o', 'i', 'd', 'c', 'a', 'm', '.', 'a', 'p', 'p'};

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final char[] f17863lCixm = {'h', 't', 't', 'p', 's', ':', '/', '/', 'd', 'e', 'v', '4', '7', 'a', 'p', 'p', 's', '.', 'c', 'o', 'm', '/', 'c', 'r', 'a', 's', 'h', '-', 'r', 'e', 'p', 'o', 'r', 't', '/'};

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final char[] f17861fZsNJMl = {'h', 't', 't', 'p', 's', ':', '/', '/', 'p', 'l', 'a', 'y', '.', 'g', 'o', 'o', 'g', 'l', 'e', '.', 'c', 'o', 'm', '/', 's', 't', 'o', 'r', 'e', '/', 'a', 'p', 'p', 's', '/', 'd', 'e', 't', 'a', 'i', 'l', 's', '?', 'i', 'd', '='};

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final char[] f17870YbLdHgwGPDjtfZsN = {'t', 'x', '.', 'd', 'e', 'v', '4', '7', 'a', 'p', 'p', 's', '.', 'n', 'e', 't'};

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final char[] f17859DjtfZs = {'h', 't', 't', 'p', 's', ':', '/', '/', 'u', 'p', 'd', 'a', 't', 'e', '.', 'd', 'e', 'v', '4', '7', 'a', 'p', 'p', 's', '.', 'n', 'e', 't', '/'};

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final char[] f17866qkFVOXoB = {'b', 'i', 'l', 'l', 'i', 'n', 'g', '/', 'a', 'n', 'd', 'r', 'o', 'i', 'd', '/', 'b', 'i', 'l', 'l', 'i', 'n', 'g', '.', 'p', 'h', 'p', '?', 'v', '2'};

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static final char[] f17871zyhKq = {'p', '='};

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static final char[] f17865RSAaYbLdHgwGP = {'u', 'u', 'i', 'd', '='};

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static final char[] f17862EcrQTnpuWeU = {'t', 'y', 'p', 'e', '='};

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static final char[] f17875zyhKqkFVOX = {'o', 'r', 'd', 'e', 'r', 'I', 'D', '='};

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static final char[] f17874OXoBRSAaYbL = {'p', 'a', 'c', 'k', 'a', 'g', 'e', '='};

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static final char[] f17864DjtfZsNJMl = {'p', 'r', 'o', 'd', 'u', 'c', 't', '='};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m18941EcrQTnpuWeUzy(int i, int i2) {
        return i > i2 ? i - i2 : i2 - i;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static String m18942RSAaYb(Object... objArr) {
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            if (obj != null) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(obj);
            }
        }
        return sb.toString().trim();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static void m18943fZsNJMl(Object... objArr) {
        Log.i("DOBS", m18942RSAaYb(objArr));
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static String m18944lCixm() {
        return m18951oBRSAaY(f17872jtfZsNJMlC, false);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m18945ixm(byte[] bArr) throws Exception {
        if (!m18948YbLdHgwGPDjtfZsN(bArr, true).equals(m18951oBRSAaY(f17872jtfZsNJMlC, true))) {
            throw new Exception("");
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static String m18946puWeUzyhK() {
        return m18951oBRSAaY(f17860RSAaYb, true);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m18947zyhKqkFVOX(byte[] bArr, int i, int i2, byte[] bArr2) {
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i] = (byte) (bArr[i] ^ bArr2[i3 % bArr2.length]);
            i++;
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static String m18948YbLdHgwGPDjtfZsN(byte[] bArr, boolean z) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            return z ? AbstractC2219fZsNJMl.m25346zyhKqkFVOX(bArrDigest) : String.format("%040x", new BigInteger(1, bArrDigest));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static void m18949jtfZsNJMlC(Object... objArr) {
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static void m18950qkFVOXoBRSAaY(Object... objArr) {
        Log.e("DOBS", m18942RSAaYb(objArr));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static String m18951oBRSAaY(byte[][] bArr, boolean z) {
        StringBuilder sb = new StringBuilder();
        byte[] bArrCopyOf = null;
        for (int i = 0; i < bArr.length; i++) {
            if (bArrCopyOf != null) {
                int length = bArrCopyOf.length;
                byte[] bArr2 = bArr[i];
                if (length == bArr2.length) {
                    System.arraycopy(bArr2, 0, bArrCopyOf, 0, bArrCopyOf.length);
                } else {
                    byte[] bArr3 = bArr[i];
                    bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length);
                }
            } else {
                byte[] bArr4 = bArr[i];
                bArrCopyOf = Arrays.copyOf(bArr4, bArr4.length);
            }
            m18947zyhKqkFVOX(bArrCopyOf, 0, bArrCopyOf.length, f17869zyhKqkFVOX[f17858EcrQTnpuWeUzy[i]]);
            sb.append(z ? AbstractC2219fZsNJMl.m25346zyhKqkFVOX(bArrCopyOf) : new String(bArrCopyOf));
        }
        return sb.toString();
    }
}
