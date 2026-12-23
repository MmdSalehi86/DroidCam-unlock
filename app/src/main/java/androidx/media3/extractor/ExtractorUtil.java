package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class ExtractorUtil {
    private ExtractorUtil() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static boolean m12127EcrQTnpuWeUzy(ExtractorInput extractorInput, byte[] bArr, int i, int i2, boolean z) throws EOFException {
        try {
            return extractorInput.mo12097oBRSAaY(bArr, i, i2, z);
        } catch (EOFException e) {
            if (z) {
                return false;
            }
            throw e;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static boolean m12128RSAaYb(ExtractorInput extractorInput, byte[] bArr, int i, int i2) {
        try {
            extractorInput.readFully(bArr, i, i2);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m12129ixm(ExtractorInput extractorInput, byte[] bArr, int i, int i2) {
        int i3 = 0;
        while (i3 < i2) {
            int iMo12089puWeUzyhK = extractorInput.mo12089puWeUzyhK(bArr, i + i3, i2 - i3);
            if (iMo12089puWeUzyhK == -1) {
                break;
            }
            i3 += iMo12089puWeUzyhK;
        }
        return i3;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m12130zyhKqkFVOX(boolean z, String str) throws ParserException {
        if (!z) {
            throw ParserException.m7662zyhKqkFVOX(str, null);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static boolean m12131oBRSAaY(ExtractorInput extractorInput, int i) {
        try {
            extractorInput.mo12091YbLdHgwGPDjtfZsN(i);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
