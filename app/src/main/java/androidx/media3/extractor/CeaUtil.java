package androidx.media3.extractor;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;

/* JADX INFO: loaded from: classes.dex */
public final class CeaUtil {
    private CeaUtil() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m12074EcrQTnpuWeUzy(long j, ParsableByteArray parsableByteArray, TrackOutput[] trackOutputArr) {
        int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
        if ((iM8236EcrQTnpuWeU & 64) != 0) {
            parsableByteArray.m8261ixm(1);
            int i = (iM8236EcrQTnpuWeU & 31) * 3;
            int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
            for (TrackOutput trackOutput : trackOutputArr) {
                parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                trackOutput.mo11070RSAaYb(parsableByteArray, i);
                Assertions.m8065qkFVOXoBRSAaY(j != -9223372036854775807L);
                trackOutput.mo9274jtfZsNJMlC(j, 1, i, 0, null);
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m12075ixm(ParsableByteArray parsableByteArray) {
        int i = 0;
        while (parsableByteArray.m8258zyhKqkFVOX() != 0) {
            int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
            i += iM8236EcrQTnpuWeU;
            if (iM8236EcrQTnpuWeU != 255) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m12076zyhKqkFVOX(long j, ParsableByteArray parsableByteArray, TrackOutput[] trackOutputArr) {
        while (true) {
            if (parsableByteArray.m8258zyhKqkFVOX() <= 1) {
                return;
            }
            int iM12075ixm = m12075ixm(parsableByteArray);
            int iM12075ixm2 = m12075ixm(parsableByteArray);
            int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC() + iM12075ixm2;
            if (iM12075ixm2 == -1 || iM12075ixm2 > parsableByteArray.m8258zyhKqkFVOX()) {
                Log.m8166puWeUzyhK("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iM8264jtfZsNJMlC = parsableByteArray.m8266qkFVOXoBRSAaY();
            } else if (iM12075ixm == 4 && iM12075ixm2 >= 8) {
                int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
                int iM8233OXoBRS = parsableByteArray.m8233OXoBRS();
                int iM8268zyhKqkFVOX = iM8233OXoBRS == 49 ? parsableByteArray.m8268zyhKqkFVOX() : 0;
                int iM8236EcrQTnpuWeU2 = parsableByteArray.m8236EcrQTnpuWeU();
                if (iM8233OXoBRS == 47) {
                    parsableByteArray.m8261ixm(1);
                }
                boolean z = iM8236EcrQTnpuWeU == 181 && (iM8233OXoBRS == 49 || iM8233OXoBRS == 47) && iM8236EcrQTnpuWeU2 == 3;
                if (iM8233OXoBRS == 49) {
                    z &= iM8268zyhKqkFVOX == 1195456820;
                }
                if (z) {
                    m12074EcrQTnpuWeUzy(j, parsableByteArray, trackOutputArr);
                }
            }
            parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
        }
    }
}
