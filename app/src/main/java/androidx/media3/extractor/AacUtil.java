package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
public final class AacUtil {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final int[] f11695zyhKqkFVOX = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final int[] f11694EcrQTnpuWeUzy = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface AacAudioObjectType {
    }

    public static final class Config {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f11696EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final String f11697ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f11698zyhKqkFVOX;

        public Config(int i, int i2, String str) {
            this.f11698zyhKqkFVOX = i;
            this.f11696EcrQTnpuWeUzy = i2;
            this.f11697ixm = str;
        }
    }

    private AacUtil() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m12010EcrQTnpuWeUzy(ParsableBitArray parsableBitArray) {
        int iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(5);
        return iM8217puWeUzyhK == 31 ? parsableBitArray.m8217puWeUzyhK(6) + 32 : iM8217puWeUzyhK;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Config m12011RSAaYb(ParsableBitArray parsableBitArray, boolean z) throws ParserException {
        int iM12010EcrQTnpuWeUzy = m12010EcrQTnpuWeUzy(parsableBitArray);
        int iM12012ixm = m12012ixm(parsableBitArray);
        int iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(4);
        String str = "mp4a.40." + iM12010EcrQTnpuWeUzy;
        if (iM12010EcrQTnpuWeUzy == 5 || iM12010EcrQTnpuWeUzy == 29) {
            iM12012ixm = m12012ixm(parsableBitArray);
            iM12010EcrQTnpuWeUzy = m12010EcrQTnpuWeUzy(parsableBitArray);
            if (iM12010EcrQTnpuWeUzy == 22) {
                iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(4);
            }
        }
        if (z) {
            if (iM12010EcrQTnpuWeUzy != 1 && iM12010EcrQTnpuWeUzy != 2 && iM12010EcrQTnpuWeUzy != 3 && iM12010EcrQTnpuWeUzy != 4 && iM12010EcrQTnpuWeUzy != 6 && iM12010EcrQTnpuWeUzy != 7 && iM12010EcrQTnpuWeUzy != 17) {
                switch (iM12010EcrQTnpuWeUzy) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw ParserException.m7661ixm("Unsupported audio object type: " + iM12010EcrQTnpuWeUzy);
                }
            }
            m12014jtfZsNJMlC(parsableBitArray, iM12010EcrQTnpuWeUzy, iM8217puWeUzyhK);
            switch (iM12010EcrQTnpuWeUzy) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(2);
                    if (iM8217puWeUzyhK2 == 2 || iM8217puWeUzyhK2 == 3) {
                        throw ParserException.m7661ixm("Unsupported epConfig: " + iM8217puWeUzyhK2);
                    }
                    break;
            }
        }
        int i = f11694EcrQTnpuWeUzy[iM8217puWeUzyhK];
        if (i != -1) {
            return new Config(iM12012ixm, i, str);
        }
        throw ParserException.m7662zyhKqkFVOX(null, null);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m12012ixm(ParsableBitArray parsableBitArray) throws ParserException {
        int iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(4);
        if (iM8217puWeUzyhK == 15) {
            if (parsableBitArray.m8207EcrQTnpuWeUzy() >= 24) {
                return parsableBitArray.m8217puWeUzyhK(24);
            }
            throw ParserException.m7662zyhKqkFVOX("AAC header insufficient data", null);
        }
        if (iM8217puWeUzyhK < 13) {
            return f11695zyhKqkFVOX[iM8217puWeUzyhK];
        }
        throw ParserException.m7662zyhKqkFVOX("AAC header wrong Sampling Frequency Index", null);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static byte[] m12013zyhKqkFVOX(int i, int i2, int i3) {
        return new byte[]{(byte) (((i << 3) & 248) | ((i2 >> 1) & 7)), (byte) (((i2 << 7) & 128) | ((i3 << 3) & 120))};
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static void m12014jtfZsNJMlC(ParsableBitArray parsableBitArray, int i, int i2) {
        if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
            Log.m8166puWeUzyhK("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
            parsableBitArray.m8223OXoBRSAaYbL(14);
        }
        boolean zM8222qkFVOXoBRSAaY = parsableBitArray.m8222qkFVOXoBRSAaY();
        if (i2 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i == 6 || i == 20) {
            parsableBitArray.m8223OXoBRSAaYbL(3);
        }
        if (zM8222qkFVOXoBRSAaY) {
            if (i == 22) {
                parsableBitArray.m8223OXoBRSAaYbL(16);
            }
            if (i == 17 || i == 19 || i == 20 || i == 23) {
                parsableBitArray.m8223OXoBRSAaYbL(3);
            }
            parsableBitArray.m8223OXoBRSAaYbL(1);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static Config m12015oBRSAaY(byte[] bArr) {
        return m12011RSAaYb(new ParsableBitArray(bArr), false);
    }
}
