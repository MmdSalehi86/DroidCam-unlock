package androidx.media3.extractor.mp4;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.metadata.mp4.SmtaMetadataEntry;

/* JADX INFO: loaded from: classes.dex */
public final class SmtaAtomUtil {
    private SmtaAtomUtil() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Metadata m12696EcrQTnpuWeUzy(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.m8261ixm(12);
        while (parsableByteArray.m8264jtfZsNJMlC() < i) {
            int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
            int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
            if (parsableByteArray.m8268zyhKqkFVOX() == 1935766900) {
                if (iM8268zyhKqkFVOX < 16) {
                    return null;
                }
                parsableByteArray.m8261ixm(4);
                int i2 = -1;
                int i3 = 0;
                for (int i4 = 0; i4 < 2; i4++) {
                    int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
                    int iM8236EcrQTnpuWeU2 = parsableByteArray.m8236EcrQTnpuWeU();
                    if (iM8236EcrQTnpuWeU == 0) {
                        i2 = iM8236EcrQTnpuWeU2;
                    } else if (iM8236EcrQTnpuWeU == 1) {
                        i3 = iM8236EcrQTnpuWeU2;
                    }
                }
                int iM12697zyhKqkFVOX = m12697zyhKqkFVOX(i2, parsableByteArray, i);
                if (iM12697zyhKqkFVOX == -2147483647) {
                    return null;
                }
                return new Metadata(new SmtaMetadataEntry(iM12697zyhKqkFVOX, i3));
            }
            parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC + iM8268zyhKqkFVOX);
        }
        return null;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m12697zyhKqkFVOX(int i, ParsableByteArray parsableByteArray, int i2) {
        if (i == 12) {
            return 240;
        }
        if (i == 13) {
            return 120;
        }
        if (i == 21 && parsableByteArray.m8258zyhKqkFVOX() >= 8 && parsableByteArray.m8264jtfZsNJMlC() + 8 <= i2) {
            int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
            int iM8268zyhKqkFVOX2 = parsableByteArray.m8268zyhKqkFVOX();
            if (iM8268zyhKqkFVOX >= 12 && iM8268zyhKqkFVOX2 == 1936877170) {
                return parsableByteArray.m8252Cixm();
            }
        }
        return -2147483647;
    }
}
