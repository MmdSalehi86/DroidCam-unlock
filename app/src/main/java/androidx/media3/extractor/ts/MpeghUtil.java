package androidx.media3.extractor.ts;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import com.applovin.shadow.okio.Segment;
import com.applovin.shadow.okio.internal.Buffer;
import com.dev47apps.obsdroidcam.AbstractC1316v;
import com.dev47apps.obsdroidcam.T3;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
final class MpeghUtil {

    public static class MhasPacketHeader {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public long f13312EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f13313ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f13314zyhKqkFVOX;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Type {
        }
    }

    public static class Mpegh3daConfig {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f13315EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final byte[] f13316RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f13317ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f13318zyhKqkFVOX;

        public Mpegh3daConfig(int i, int i2, int i3, byte[] bArr) {
            this.f13318zyhKqkFVOX = i;
            this.f13315EcrQTnpuWeUzy = i2;
            this.f13317ixm = i3;
            this.f13316RSAaYb = bArr;
        }
    }

    private MpeghUtil() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static double m13239EcrQTnpuWeUzy(int i) throws ParserException {
        switch (i) {
            case 14700:
            case 16000:
                return 3.0d;
            case 22050:
            case 24000:
                return 2.0d;
            case 29400:
            case 32000:
            case 58800:
            case 64000:
                return 1.5d;
            case 44100:
            case 48000:
            case 88200:
            case 96000:
                return 1.0d;
            default:
                throw ParserException.m7661ixm("Unsupported sampling rate " + i);
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static long m13240DjtfZs(ParsableBitArray parsableBitArray, int i, int i2, int i3) {
        Assertions.m8063zyhKqkFVOX(Math.max(Math.max(i, i2), i3) <= 63);
        long j = (1 << i) - 1;
        long j2 = (1 << i2) - 1;
        T3.m18898zyhKqkFVOX(T3.m18898zyhKqkFVOX(j, j2), 1 << i3);
        if (parsableBitArray.m8207EcrQTnpuWeUzy() < i) {
            return -1L;
        }
        long jM8210fZsNJMl = parsableBitArray.m8210fZsNJMl(i);
        if (jM8210fZsNJMl != j) {
            return jM8210fZsNJMl;
        }
        if (parsableBitArray.m8207EcrQTnpuWeUzy() < i2) {
            return -1L;
        }
        long jM8210fZsNJMl2 = parsableBitArray.m8210fZsNJMl(i2);
        long j3 = jM8210fZsNJMl + jM8210fZsNJMl2;
        if (jM8210fZsNJMl2 != j2) {
            return j3;
        }
        if (parsableBitArray.m8207EcrQTnpuWeUzy() < i3) {
            return -1L;
        }
        return j3 + parsableBitArray.m8210fZsNJMl(i3);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m13241RSAaYb(int i) throws ParserException {
        if (i == 0 || i == 1) {
            return 0;
        }
        int i2 = 2;
        if (i != 2) {
            i2 = 3;
            if (i != 3) {
                if (i == 4) {
                    return 1;
                }
                throw ParserException.m7661ixm("Unsupported coreSbrFrameLengthIndex " + i);
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int m13242fZsNJMl(ParsableBitArray parsableBitArray) {
        int iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(5);
        int iM13250YbLdHgwGPDjtfZsN = 0;
        for (int i = 0; i < iM8217puWeUzyhK + 1; i++) {
            int iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(3);
            iM13250YbLdHgwGPDjtfZsN += m13250YbLdHgwGPDjtfZsN(parsableBitArray, 5, 8, 16) + 1;
            if ((iM8217puWeUzyhK2 == 0 || iM8217puWeUzyhK2 == 2) && parsableBitArray.m8222qkFVOXoBRSAaY()) {
                m13243EcrQTnpuWeU(parsableBitArray);
            }
        }
        return iM13250YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static void m13243EcrQTnpuWeU(ParsableBitArray parsableBitArray) {
        int iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(2);
        if (iM8217puWeUzyhK == 0) {
            parsableBitArray.m8223OXoBRSAaYbL(6);
            return;
        }
        int iM13250YbLdHgwGPDjtfZsN = m13250YbLdHgwGPDjtfZsN(parsableBitArray, 5, 8, 16) + 1;
        if (iM8217puWeUzyhK == 1) {
            parsableBitArray.m8223OXoBRSAaYbL(iM13250YbLdHgwGPDjtfZsN * 7);
        } else if (iM8217puWeUzyhK == 2) {
            m13251zyhKq(parsableBitArray, iM13250YbLdHgwGPDjtfZsN);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static boolean m13244lCixm(ParsableBitArray parsableBitArray) {
        parsableBitArray.m8223OXoBRSAaYbL(3);
        boolean zM8222qkFVOXoBRSAaY = parsableBitArray.m8222qkFVOXoBRSAaY();
        if (zM8222qkFVOXoBRSAaY) {
            parsableBitArray.m8223OXoBRSAaYbL(13);
        }
        return zM8222qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static void m13245RSAaYbLdHgwGP(ParsableBitArray parsableBitArray) {
        parsableBitArray.m8223OXoBRSAaYbL(3);
        parsableBitArray.m8223OXoBRSAaYbL(8);
        boolean zM8222qkFVOXoBRSAaY = parsableBitArray.m8222qkFVOXoBRSAaY();
        boolean zM8222qkFVOXoBRSAaY2 = parsableBitArray.m8222qkFVOXoBRSAaY();
        if (zM8222qkFVOXoBRSAaY) {
            parsableBitArray.m8223OXoBRSAaYbL(5);
        }
        if (zM8222qkFVOXoBRSAaY2) {
            parsableBitArray.m8223OXoBRSAaYbL(6);
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static void m13246qkFVOXoB(ParsableBitArray parsableBitArray, int i, int i2) {
        int iM8217puWeUzyhK;
        int iM13250YbLdHgwGPDjtfZsN = m13250YbLdHgwGPDjtfZsN(parsableBitArray, 4, 8, 16) + 1;
        parsableBitArray.m8224zyhKqkFVOX();
        for (int i3 = 0; i3 < iM13250YbLdHgwGPDjtfZsN; i3++) {
            int iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(2);
            if (iM8217puWeUzyhK2 == 0) {
                m13244lCixm(parsableBitArray);
                if (i2 > 0) {
                    m13245RSAaYbLdHgwGP(parsableBitArray);
                }
            } else if (iM8217puWeUzyhK2 == 1) {
                if (m13244lCixm(parsableBitArray)) {
                    parsableBitArray.m8224zyhKqkFVOX();
                }
                if (i2 > 0) {
                    m13245RSAaYbLdHgwGP(parsableBitArray);
                    iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(2);
                } else {
                    iM8217puWeUzyhK = 0;
                }
                if (iM8217puWeUzyhK > 0) {
                    parsableBitArray.m8223OXoBRSAaYbL(6);
                    int iM8217puWeUzyhK3 = parsableBitArray.m8217puWeUzyhK(2);
                    parsableBitArray.m8223OXoBRSAaYbL(4);
                    if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                        parsableBitArray.m8223OXoBRSAaYbL(5);
                    }
                    if (iM8217puWeUzyhK == 2 || iM8217puWeUzyhK == 3) {
                        parsableBitArray.m8223OXoBRSAaYbL(6);
                    }
                    if (iM8217puWeUzyhK3 == 2) {
                        parsableBitArray.m8224zyhKqkFVOX();
                    }
                }
                int iFloor = ((int) Math.floor(Math.log(i - 1) / Math.log(2.0d))) + 1;
                int iM8217puWeUzyhK4 = parsableBitArray.m8217puWeUzyhK(2);
                if (iM8217puWeUzyhK4 > 0 && parsableBitArray.m8222qkFVOXoBRSAaY()) {
                    parsableBitArray.m8223OXoBRSAaYbL(iFloor);
                }
                if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                    parsableBitArray.m8223OXoBRSAaYbL(iFloor);
                }
                if (i2 == 0 && iM8217puWeUzyhK4 == 0) {
                    parsableBitArray.m8224zyhKqkFVOX();
                }
            } else if (iM8217puWeUzyhK2 == 3) {
                m13250YbLdHgwGPDjtfZsN(parsableBitArray, 4, 8, 16);
                int iM13250YbLdHgwGPDjtfZsN2 = m13250YbLdHgwGPDjtfZsN(parsableBitArray, 4, 8, 16);
                if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                    m13250YbLdHgwGPDjtfZsN(parsableBitArray, 8, 16, 0);
                }
                parsableBitArray.m8224zyhKqkFVOX();
                if (iM13250YbLdHgwGPDjtfZsN2 > 0) {
                    parsableBitArray.m8223OXoBRSAaYbL(iM13250YbLdHgwGPDjtfZsN2 * 8);
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m13247ixm(int i) throws ParserException {
        switch (i) {
            case 0:
                return 96000;
            case 1:
                return 88200;
            case 2:
                return 64000;
            case 3:
                return 48000;
            case 4:
                return 44100;
            case 5:
                return 32000;
            case 6:
                return 24000;
            case 7:
                return 22050;
            case 8:
                return 16000;
            case 9:
                return 12000;
            case 10:
                return 11025;
            case 11:
                return 8000;
            case 12:
                return 7350;
            case 13:
            case 14:
            default:
                throw ParserException.m7661ixm("Unsupported sampling rate index " + i);
            case 15:
                return 57600;
            case 16:
                return 51200;
            case 17:
                return 40000;
            case 18:
                return 38400;
            case 19:
                return 34150;
            case 20:
                return 28800;
            case 21:
                return 25600;
            case 22:
                return 20000;
            case 23:
                return 19200;
            case 24:
                return 17075;
            case 25:
                return 14400;
            case 26:
                return 12800;
            case 27:
                return 9600;
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static Mpegh3daConfig m13248puWeUzyhK(ParsableBitArray parsableBitArray) throws ParserException {
        int iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(8);
        int iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(5);
        int iM8217puWeUzyhK3 = iM8217puWeUzyhK2 == 31 ? parsableBitArray.m8217puWeUzyhK(24) : m13247ixm(iM8217puWeUzyhK2);
        int iM8217puWeUzyhK4 = parsableBitArray.m8217puWeUzyhK(3);
        int iM13249zyhKqkFVOX = m13249zyhKqkFVOX(iM8217puWeUzyhK4);
        int iM13241RSAaYb = m13241RSAaYb(iM8217puWeUzyhK4);
        parsableBitArray.m8223OXoBRSAaYbL(2);
        m13243EcrQTnpuWeU(parsableBitArray);
        m13246qkFVOXoB(parsableBitArray, m13242fZsNJMl(parsableBitArray), iM13241RSAaYb);
        byte[] bArr = null;
        if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
            int iM13250YbLdHgwGPDjtfZsN = m13250YbLdHgwGPDjtfZsN(parsableBitArray, 2, 4, 8) + 1;
            for (int i = 0; i < iM13250YbLdHgwGPDjtfZsN; i++) {
                int iM13250YbLdHgwGPDjtfZsN2 = m13250YbLdHgwGPDjtfZsN(parsableBitArray, 4, 8, 16);
                int iM13250YbLdHgwGPDjtfZsN3 = m13250YbLdHgwGPDjtfZsN(parsableBitArray, 4, 8, 16);
                if (iM13250YbLdHgwGPDjtfZsN2 == 7) {
                    int iM8217puWeUzyhK5 = parsableBitArray.m8217puWeUzyhK(4) + 1;
                    parsableBitArray.m8223OXoBRSAaYbL(4);
                    byte[] bArr2 = new byte[iM8217puWeUzyhK5];
                    for (int i2 = 0; i2 < iM8217puWeUzyhK5; i2++) {
                        bArr2[i2] = (byte) parsableBitArray.m8217puWeUzyhK(8);
                    }
                    bArr = bArr2;
                } else {
                    parsableBitArray.m8223OXoBRSAaYbL(iM13250YbLdHgwGPDjtfZsN3 * 8);
                }
            }
        }
        byte[] bArr3 = bArr;
        double dM13239EcrQTnpuWeUzy = m13239EcrQTnpuWeUzy(iM8217puWeUzyhK3);
        return new Mpegh3daConfig(iM8217puWeUzyhK, (int) (((double) iM8217puWeUzyhK3) * dM13239EcrQTnpuWeUzy), (int) (((double) iM13249zyhKqkFVOX) * dM13239EcrQTnpuWeUzy), bArr3);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m13249zyhKqkFVOX(int i) throws ParserException {
        if (i == 0) {
            return 768;
        }
        if (i == 1) {
            return Segment.SHARE_MINIMUM;
        }
        if (i == 2 || i == 3) {
            return 2048;
        }
        if (i == 4) {
            return Buffer.SEGMENTING_THRESHOLD;
        }
        throw ParserException.m7661ixm("Unsupported coreSbrFrameLengthIndex " + i);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static int m13250YbLdHgwGPDjtfZsN(ParsableBitArray parsableBitArray, int i, int i2, int i3) {
        Assertions.m8063zyhKqkFVOX(Math.max(Math.max(i, i2), i3) <= 31);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        AbstractC1316v.m21624zyhKqkFVOX(AbstractC1316v.m21624zyhKqkFVOX(i4, i5), 1 << i3);
        if (parsableBitArray.m8207EcrQTnpuWeUzy() < i) {
            return -1;
        }
        int iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(i);
        if (iM8217puWeUzyhK != i4) {
            return iM8217puWeUzyhK;
        }
        if (parsableBitArray.m8207EcrQTnpuWeUzy() < i2) {
            return -1;
        }
        int iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(i2);
        int i6 = iM8217puWeUzyhK + iM8217puWeUzyhK2;
        if (iM8217puWeUzyhK2 != i5) {
            return i6;
        }
        if (parsableBitArray.m8207EcrQTnpuWeUzy() < i3) {
            return -1;
        }
        return i6 + parsableBitArray.m8217puWeUzyhK(i3);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static void m13251zyhKq(ParsableBitArray parsableBitArray, int i) {
        int iM8217puWeUzyhK;
        boolean zM8222qkFVOXoBRSAaY = parsableBitArray.m8222qkFVOXoBRSAaY();
        int i2 = zM8222qkFVOXoBRSAaY ? 1 : 5;
        int i3 = zM8222qkFVOXoBRSAaY ? 7 : 5;
        int i4 = zM8222qkFVOXoBRSAaY ? 8 : 6;
        int i5 = 0;
        while (i5 < i) {
            if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                parsableBitArray.m8223OXoBRSAaYbL(7);
                iM8217puWeUzyhK = 0;
            } else {
                if (parsableBitArray.m8217puWeUzyhK(2) == 3 && parsableBitArray.m8217puWeUzyhK(i3) * i2 != 0) {
                    parsableBitArray.m8224zyhKqkFVOX();
                }
                iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(i4) * i2;
                if (iM8217puWeUzyhK != 0 && iM8217puWeUzyhK != 180) {
                    parsableBitArray.m8224zyhKqkFVOX();
                }
                parsableBitArray.m8224zyhKqkFVOX();
            }
            if (iM8217puWeUzyhK != 0 && iM8217puWeUzyhK != 180 && parsableBitArray.m8222qkFVOXoBRSAaY()) {
                i5++;
            }
            i5++;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m13252jtfZsNJMlC(ParsableBitArray parsableBitArray) {
        if (!parsableBitArray.m8222qkFVOXoBRSAaY()) {
            return 0;
        }
        parsableBitArray.m8223OXoBRSAaYbL(2);
        return parsableBitArray.m8217puWeUzyhK(13);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static boolean m13253qkFVOXoBRSAaY(ParsableBitArray parsableBitArray, MhasPacketHeader mhasPacketHeader) throws ParserException {
        parsableBitArray.m8209RSAaYb();
        int iM13250YbLdHgwGPDjtfZsN = m13250YbLdHgwGPDjtfZsN(parsableBitArray, 3, 8, 8);
        mhasPacketHeader.f13314zyhKqkFVOX = iM13250YbLdHgwGPDjtfZsN;
        if (iM13250YbLdHgwGPDjtfZsN == -1) {
            return false;
        }
        long jM13240DjtfZs = m13240DjtfZs(parsableBitArray, 2, 8, 32);
        mhasPacketHeader.f13312EcrQTnpuWeUzy = jM13240DjtfZs;
        if (jM13240DjtfZs == -1) {
            return false;
        }
        if (jM13240DjtfZs > 16) {
            throw ParserException.m7661ixm("Contains sub-stream with an invalid packet label " + mhasPacketHeader.f13312EcrQTnpuWeUzy);
        }
        if (jM13240DjtfZs == 0) {
            int i = mhasPacketHeader.f13314zyhKqkFVOX;
            if (i == 1) {
                throw ParserException.m7662zyhKqkFVOX("Mpegh3daConfig packet with invalid packet label 0", null);
            }
            if (i == 2) {
                throw ParserException.m7662zyhKqkFVOX("Mpegh3daFrame packet with invalid packet label 0", null);
            }
            if (i == 17) {
                throw ParserException.m7662zyhKqkFVOX("AudioTruncation packet with invalid packet label 0", null);
            }
        }
        int iM13250YbLdHgwGPDjtfZsN2 = m13250YbLdHgwGPDjtfZsN(parsableBitArray, 11, 24, 24);
        mhasPacketHeader.f13313ixm = iM13250YbLdHgwGPDjtfZsN2;
        return iM13250YbLdHgwGPDjtfZsN2 != -1;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static boolean m13254oBRSAaY(int i) {
        return (i & 16777215) == 12583333;
    }
}
