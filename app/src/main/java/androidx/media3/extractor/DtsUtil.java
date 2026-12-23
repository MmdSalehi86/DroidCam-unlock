package androidx.media3.extractor;

import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.Util;
import com.applovin.shadow.okhttp3.internal.http2.Settings;
import com.applovin.shadow.okio.Segment;
import com.applovin.shadow.okio.internal.Buffer;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class DtsUtil {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final int[] f11804zyhKqkFVOX = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final int[] f11799EcrQTnpuWeUzy = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final int[] f11802ixm = {64, 112, 128, 192, Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE, 256, 384, 448, 512, 640, 768, 896, Segment.SHARE_MINIMUM, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, Buffer.SEGMENTING_THRESHOLD, 6144, 7680};

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final int[] f11800RSAaYb = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final int[] f11807oBRSAaY = {5, 8, 10, 12};

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final int[] f11805jtfZsNJMlC = {6, 9, 12, 15};

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final int[] f11806qkFVOXoBRSAaY = {2, 4, 6, 8};

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final int[] f11803puWeUzyhK = {9, 11, 13, 16};

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final int[] f11801lCixm = {5, 8, 10, 12};

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface DtsAudioMimeType {
    }

    public static final class DtsHeader {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f11808EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int f11809RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f11810ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String f11811zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final int f11812jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final long f11813oBRSAaY;

        public DtsHeader(String str, int i, int i2, int i3, long j, int i4) {
            this.f11811zyhKqkFVOX = str;
            this.f11810ixm = i;
            this.f11808EcrQTnpuWeUzy = i2;
            this.f11809RSAaYb = i3;
            this.f11813oBRSAaY = j;
            this.f11812jtfZsNJMlC = i4;
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface FrameType {
    }

    private DtsUtil() {
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m12114EcrQTnpuWeUzy(byte[] bArr) {
        int i;
        byte b;
        int i2;
        int i3;
        byte b2;
        boolean z = false;
        byte b3 = bArr[0];
        if (b3 != -2) {
            if (b3 == -1) {
                i3 = ((bArr[7] & 3) << 12) | ((bArr[6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4);
                b2 = bArr[9];
            } else if (b3 != 31) {
                i = ((bArr[5] & 3) << 12) | ((bArr[6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4);
                b = bArr[7];
            } else {
                i3 = ((bArr[6] & 3) << 12) | ((bArr[7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4);
                b2 = bArr[8];
            }
            i2 = (((b2 & 60) >> 2) | i3) + 1;
            z = true;
            if (z) {
                return (i2 * 16) / 14;
            }
            return i2;
        }
        i = ((bArr[4] & 3) << 12) | ((bArr[7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4);
        b = bArr[6];
        i2 = (((b & 240) >> 4) | i) + 1;
        if (z) {
            return (i2 * 16) / 14;
        }
        return i2;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static int m12115DjtfZs(byte[] bArr) {
        ParsableBitArray parsableBitArrayM12116RSAaYb = m12116RSAaYb(bArr);
        parsableBitArrayM12116RSAaYb.m8223OXoBRSAaYbL(32);
        return m12119qkFVOXoB(parsableBitArrayM12116RSAaYb, f11801lCixm, true) + 1;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static ParsableBitArray m12116RSAaYb(byte[] bArr) {
        byte b = bArr[0];
        if (b == 127 || b == 100 || b == 64 || b == 113) {
            return new ParsableBitArray(bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (m12126oBRSAaY(bArrCopyOf)) {
            for (int i = 0; i < bArrCopyOf.length - 1; i += 2) {
                byte b2 = bArrCopyOf[i];
                int i2 = i + 1;
                bArrCopyOf[i] = bArrCopyOf[i2];
                bArrCopyOf[i2] = b2;
            }
        }
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            ParsableBitArray parsableBitArray2 = new ParsableBitArray(bArrCopyOf);
            while (parsableBitArray2.m8207EcrQTnpuWeUzy() >= 16) {
                parsableBitArray2.m8223OXoBRSAaYbL(2);
                parsableBitArray.m8221jtfZsNJMlC(parsableBitArray2.m8217puWeUzyhK(14), 14);
            }
        }
        parsableBitArray.m8220zyhKq(bArrCopyOf);
        return parsableBitArray;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int m12117fZsNJMl(byte[] bArr) {
        ParsableBitArray parsableBitArrayM12116RSAaYb = m12116RSAaYb(bArr);
        parsableBitArrayM12116RSAaYb.m8223OXoBRSAaYbL(42);
        return parsableBitArrayM12116RSAaYb.m8217puWeUzyhK(parsableBitArrayM12116RSAaYb.m8222qkFVOXoBRSAaY() ? 12 : 8) + 1;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static DtsHeader m12118lCixm(byte[] bArr) throws ParserException {
        int i;
        int i2;
        int iM8217puWeUzyhK;
        int i3;
        long jM8361XoBRSAaYbLdH;
        int i4;
        ParsableBitArray parsableBitArrayM12116RSAaYb = m12116RSAaYb(bArr);
        parsableBitArrayM12116RSAaYb.m8223OXoBRSAaYbL(40);
        int iM8217puWeUzyhK2 = parsableBitArrayM12116RSAaYb.m8217puWeUzyhK(2);
        if (parsableBitArrayM12116RSAaYb.m8222qkFVOXoBRSAaY()) {
            i = 20;
            i2 = 12;
        } else {
            i = 16;
            i2 = 8;
        }
        parsableBitArrayM12116RSAaYb.m8223OXoBRSAaYbL(i2);
        int iM8217puWeUzyhK3 = parsableBitArrayM12116RSAaYb.m8217puWeUzyhK(i) + 1;
        boolean zM8222qkFVOXoBRSAaY = parsableBitArrayM12116RSAaYb.m8222qkFVOXoBRSAaY();
        int iM8217puWeUzyhK4 = -1;
        int i5 = 0;
        if (zM8222qkFVOXoBRSAaY) {
            iM8217puWeUzyhK = parsableBitArrayM12116RSAaYb.m8217puWeUzyhK(2);
            int iM8217puWeUzyhK5 = (parsableBitArrayM12116RSAaYb.m8217puWeUzyhK(3) + 1) * 512;
            if (parsableBitArrayM12116RSAaYb.m8222qkFVOXoBRSAaY()) {
                parsableBitArrayM12116RSAaYb.m8223OXoBRSAaYbL(36);
            }
            int iM8217puWeUzyhK6 = parsableBitArrayM12116RSAaYb.m8217puWeUzyhK(3) + 1;
            int iM8217puWeUzyhK7 = parsableBitArrayM12116RSAaYb.m8217puWeUzyhK(3) + 1;
            if (iM8217puWeUzyhK6 != 1 || iM8217puWeUzyhK7 != 1) {
                throw ParserException.m7661ixm("Multiple audio presentations or assets not supported");
            }
            int i6 = iM8217puWeUzyhK2 + 1;
            int iM8217puWeUzyhK8 = parsableBitArrayM12116RSAaYb.m8217puWeUzyhK(i6);
            for (int i7 = 0; i7 < i6; i7++) {
                if (((iM8217puWeUzyhK8 >> i7) & 1) == 1) {
                    parsableBitArrayM12116RSAaYb.m8223OXoBRSAaYbL(8);
                }
            }
            if (parsableBitArrayM12116RSAaYb.m8222qkFVOXoBRSAaY()) {
                parsableBitArrayM12116RSAaYb.m8223OXoBRSAaYbL(2);
                int iM8217puWeUzyhK9 = (parsableBitArrayM12116RSAaYb.m8217puWeUzyhK(2) + 1) << 2;
                int iM8217puWeUzyhK10 = parsableBitArrayM12116RSAaYb.m8217puWeUzyhK(2) + 1;
                while (i5 < iM8217puWeUzyhK10) {
                    parsableBitArrayM12116RSAaYb.m8223OXoBRSAaYbL(iM8217puWeUzyhK9);
                    i5++;
                }
            }
            i5 = iM8217puWeUzyhK5;
        } else {
            iM8217puWeUzyhK = -1;
        }
        parsableBitArrayM12116RSAaYb.m8223OXoBRSAaYbL(i);
        parsableBitArrayM12116RSAaYb.m8223OXoBRSAaYbL(12);
        if (zM8222qkFVOXoBRSAaY) {
            if (parsableBitArrayM12116RSAaYb.m8222qkFVOXoBRSAaY()) {
                parsableBitArrayM12116RSAaYb.m8223OXoBRSAaYbL(4);
            }
            if (parsableBitArrayM12116RSAaYb.m8222qkFVOXoBRSAaY()) {
                parsableBitArrayM12116RSAaYb.m8223OXoBRSAaYbL(24);
            }
            if (parsableBitArrayM12116RSAaYb.m8222qkFVOXoBRSAaY()) {
                parsableBitArrayM12116RSAaYb.m8213DjtfZsNJMl(parsableBitArrayM12116RSAaYb.m8217puWeUzyhK(10) + 1);
            }
            parsableBitArrayM12116RSAaYb.m8223OXoBRSAaYbL(5);
            i3 = f11800RSAaYb[parsableBitArrayM12116RSAaYb.m8217puWeUzyhK(4)];
            iM8217puWeUzyhK4 = parsableBitArrayM12116RSAaYb.m8217puWeUzyhK(8) + 1;
        } else {
            i3 = -2147483647;
        }
        int i8 = i3;
        if (zM8222qkFVOXoBRSAaY) {
            if (iM8217puWeUzyhK == 0) {
                i4 = 32000;
            } else if (iM8217puWeUzyhK == 1) {
                i4 = 44100;
            } else {
                if (iM8217puWeUzyhK != 2) {
                    throw ParserException.m7662zyhKqkFVOX("Unsupported reference clock code in DTS HD header: " + iM8217puWeUzyhK, null);
                }
                i4 = 48000;
            }
            jM8361XoBRSAaYbLdH = Util.m8361XoBRSAaYbLdH(i5, 1000000L, i4);
        } else {
            jM8361XoBRSAaYbLdH = -9223372036854775807L;
        }
        return new DtsHeader("audio/vnd.dts.hd;profile=lbr", iM8217puWeUzyhK4, i8, iM8217puWeUzyhK3, jM8361XoBRSAaYbLdH, 0);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static int m12119qkFVOXoB(ParsableBitArray parsableBitArray, int[] iArr, boolean z) {
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 3 && parsableBitArray.m8222qkFVOXoBRSAaY(); i3++) {
            i2++;
        }
        if (z) {
            int i4 = 0;
            while (i < i2) {
                i4 += 1 << iArr[i];
                i++;
            }
            i = i4;
        }
        return i + parsableBitArray.m8217puWeUzyhK(iArr[i2]);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m12120ixm(int i) {
        if (i == 2147385345 || i == -25230976 || i == 536864768 || i == -14745368) {
            return 1;
        }
        if (i == 1683496997 || i == 622876772) {
            return 2;
        }
        if (i == 1078008818 || i == -233094848) {
            return 3;
        }
        return (i == 1908687592 || i == -398277519) ? 4 : 0;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static Format m12121puWeUzyhK(byte[] bArr, String str, String str2, int i, DrmInitData drmInitData) {
        ParsableBitArray parsableBitArrayM12116RSAaYb = m12116RSAaYb(bArr);
        parsableBitArrayM12116RSAaYb.m8223OXoBRSAaYbL(60);
        int i2 = f11804zyhKqkFVOX[parsableBitArrayM12116RSAaYb.m8217puWeUzyhK(6)];
        int i3 = f11799EcrQTnpuWeUzy[parsableBitArrayM12116RSAaYb.m8217puWeUzyhK(4)];
        int iM8217puWeUzyhK = parsableBitArrayM12116RSAaYb.m8217puWeUzyhK(5);
        int[] iArr = f11802ixm;
        int i4 = iM8217puWeUzyhK >= iArr.length ? -1 : (iArr[iM8217puWeUzyhK] * 1000) / 2;
        parsableBitArrayM12116RSAaYb.m8223OXoBRSAaYbL(10);
        return new Format.Builder().m7440vIEcrQTnpuWeU(str).m7450AaYbLdH("audio/vnd.dts").m7465YbLdHgw(i4).m7449OXoBRS(i2 + (parsableBitArrayM12116RSAaYb.m8217puWeUzyhK(2) > 0 ? 1 : 0)).m7476oBRSAaYb(i3).m7456x6428a58a(drmInitData).m7455SAaYbLdH(str2).m7477jtfZsNJMl(i).m7454eUzyhK();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m12122zyhKqkFVOX(byte[] bArr, int i) throws ParserException {
        int i2 = i - 2;
        if (((bArr[i - 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i2] << 8) & Settings.DEFAULT_INITIAL_WINDOW_SIZE)) != Util.m8406xm(bArr, 0, i2, Settings.DEFAULT_INITIAL_WINDOW_SIZE)) {
            throw ParserException.m7662zyhKqkFVOX("CRC check failed", null);
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static DtsHeader m12123YbLdHgwGPDjtfZsN(byte[] bArr, AtomicInteger atomicInteger) throws ParserException {
        int iM8217puWeUzyhK;
        long jM8361XoBRSAaYbLdH;
        AtomicInteger atomicInteger2;
        int i;
        int i2;
        ParsableBitArray parsableBitArrayM12116RSAaYb = m12116RSAaYb(bArr);
        int i3 = parsableBitArrayM12116RSAaYb.m8217puWeUzyhK(32) == 1078008818 ? 1 : 0;
        int iM12119qkFVOXoB = m12119qkFVOXoB(parsableBitArrayM12116RSAaYb, f11807oBRSAaY, true) + 1;
        if (i3 == 0) {
            iM8217puWeUzyhK = -2147483647;
            jM8361XoBRSAaYbLdH = -9223372036854775807L;
        } else {
            if (!parsableBitArrayM12116RSAaYb.m8222qkFVOXoBRSAaY()) {
                throw ParserException.m7661ixm("Only supports full channel mask-based audio presentation");
            }
            m12122zyhKqkFVOX(bArr, iM12119qkFVOXoB);
            int iM8217puWeUzyhK2 = parsableBitArrayM12116RSAaYb.m8217puWeUzyhK(2);
            if (iM8217puWeUzyhK2 == 0) {
                i = 512;
            } else if (iM8217puWeUzyhK2 == 1) {
                i = 480;
            } else {
                if (iM8217puWeUzyhK2 != 2) {
                    throw ParserException.m7662zyhKqkFVOX("Unsupported base duration index in DTS UHD header: " + iM8217puWeUzyhK2, null);
                }
                i = 384;
            }
            int iM8217puWeUzyhK3 = i * (parsableBitArrayM12116RSAaYb.m8217puWeUzyhK(3) + 1);
            int iM8217puWeUzyhK4 = parsableBitArrayM12116RSAaYb.m8217puWeUzyhK(2);
            if (iM8217puWeUzyhK4 == 0) {
                i2 = 32000;
            } else if (iM8217puWeUzyhK4 == 1) {
                i2 = 44100;
            } else {
                if (iM8217puWeUzyhK4 != 2) {
                    throw ParserException.m7662zyhKqkFVOX("Unsupported clock rate index in DTS UHD header: " + iM8217puWeUzyhK4, null);
                }
                i2 = 48000;
            }
            if (parsableBitArrayM12116RSAaYb.m8222qkFVOXoBRSAaY()) {
                parsableBitArrayM12116RSAaYb.m8223OXoBRSAaYbL(36);
            }
            iM8217puWeUzyhK = (1 << parsableBitArrayM12116RSAaYb.m8217puWeUzyhK(2)) * i2;
            jM8361XoBRSAaYbLdH = Util.m8361XoBRSAaYbLdH(iM8217puWeUzyhK3, 1000000L, i2);
        }
        int i4 = iM8217puWeUzyhK;
        long j = jM8361XoBRSAaYbLdH;
        int iM12119qkFVOXoB2 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            iM12119qkFVOXoB2 += m12119qkFVOXoB(parsableBitArrayM12116RSAaYb, f11805jtfZsNJMlC, true);
        }
        if (i3 != 0) {
            atomicInteger2 = atomicInteger;
            atomicInteger2.set(m12119qkFVOXoB(parsableBitArrayM12116RSAaYb, f11806qkFVOXoBRSAaY, true));
        } else {
            atomicInteger2 = atomicInteger;
        }
        return new DtsHeader("audio/vnd.dts.uhd;profile=p2", 2, i4, iM12119qkFVOXoB + iM12119qkFVOXoB2 + (atomicInteger2.get() != 0 ? m12119qkFVOXoB(parsableBitArrayM12116RSAaYb, f11803puWeUzyhK, true) : 0), j, 0);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m12124jtfZsNJMlC(ByteBuffer byteBuffer) {
        int i;
        byte b;
        int i2;
        byte b2;
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return Segment.SHARE_MINIMUM;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return Buffer.SEGMENTING_THRESHOLD;
        }
        int iPosition = byteBuffer.position();
        byte b3 = byteBuffer.get(iPosition);
        if (b3 != -2) {
            if (b3 == -1) {
                i = (byteBuffer.get(iPosition + 4) & 7) << 4;
                b2 = byteBuffer.get(iPosition + 7);
            } else if (b3 != 31) {
                i = (byteBuffer.get(iPosition + 4) & 1) << 6;
                b = byteBuffer.get(iPosition + 5);
            } else {
                i = (byteBuffer.get(iPosition + 5) & 7) << 4;
                b2 = byteBuffer.get(iPosition + 6);
            }
            i2 = b2 & 60;
            return (((i2 >> 2) | i) + 1) * 32;
        }
        i = (byteBuffer.get(iPosition + 5) & 1) << 6;
        b = byteBuffer.get(iPosition + 4);
        i2 = b & 252;
        return (((i2 >> 2) | i) + 1) * 32;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m12125qkFVOXoBRSAaY(byte[] bArr) {
        int i;
        byte b;
        int i2;
        byte b2;
        byte b3 = bArr[0];
        if (b3 != -2) {
            if (b3 == -1) {
                i = (bArr[4] & 7) << 4;
                b2 = bArr[7];
            } else if (b3 != 31) {
                i = (bArr[4] & 1) << 6;
                b = bArr[5];
            } else {
                i = (bArr[5] & 7) << 4;
                b2 = bArr[6];
            }
            i2 = b2 & 60;
            return (((i2 >> 2) | i) + 1) * 32;
        }
        i = (bArr[5] & 1) << 6;
        b = bArr[4];
        i2 = b & 252;
        return (((i2 >> 2) | i) + 1) * 32;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static boolean m12126oBRSAaY(byte[] bArr) {
        byte b = bArr[0];
        return b == -2 || b == -1 || b == 37 || b == -14 || b == -24;
    }
}
