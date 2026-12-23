package androidx.media3.exoplayer.drm;

import android.util.Pair;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class WidevineUtil {
    private WidevineUtil() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Pair m10266EcrQTnpuWeUzy(DrmSession drmSession) {
        Map mapMo10120RSAaYb = drmSession.mo10120RSAaYb();
        if (mapMo10120RSAaYb == null) {
            return null;
        }
        return new Pair(Long.valueOf(m10267zyhKqkFVOX(mapMo10120RSAaYb, "LicenseDurationRemaining")), Long.valueOf(m10267zyhKqkFVOX(mapMo10120RSAaYb, "PlaybackDurationRemaining")));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static long m10267zyhKqkFVOX(Map map, String str) {
        if (map == null) {
            return -9223372036854775807L;
        }
        try {
            String str2 = (String) map.get(str);
            if (str2 != null) {
                return Long.parseLong(str2);
            }
            return -9223372036854775807L;
        } catch (NumberFormatException unused) {
            return -9223372036854775807L;
        }
    }
}
