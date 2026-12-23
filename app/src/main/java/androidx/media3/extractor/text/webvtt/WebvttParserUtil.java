package androidx.media3.extractor.text.webvtt;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class WebvttParserUtil {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Pattern f13023zyhKqkFVOX = Pattern.compile("^NOTE([ \t].*)?$");

    private WebvttParserUtil() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static float m13121EcrQTnpuWeUzy(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m13122RSAaYb(ParsableByteArray parsableByteArray) throws ParserException {
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        if (m13124zyhKqkFVOX(parsableByteArray)) {
            return;
        }
        parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
        throw ParserException.m7662zyhKqkFVOX("Expected WEBVTT. Got " + parsableByteArray.m8245DjtfZsNJMl(), null);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static long m13123ixm(String str) {
        String[] strArrM8407sNJMlCi = Util.m8407sNJMlCi(str, "\\.");
        long j = 0;
        for (String str2 : Util.m8412DjtfZsNJ(strArrM8407sNJMlCi[0], ":")) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (strArrM8407sNJMlCi.length == 2) {
            j2 += Long.parseLong(strArrM8407sNJMlCi[1]);
        }
        return j2 * 1000;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m13124zyhKqkFVOX(ParsableByteArray parsableByteArray) {
        String strM8245DjtfZsNJMl = parsableByteArray.m8245DjtfZsNJMl();
        return strM8245DjtfZsNJMl != null && strM8245DjtfZsNJMl.startsWith("WEBVTT");
    }
}
