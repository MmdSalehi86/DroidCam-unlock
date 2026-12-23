package androidx.media3.exoplayer.mediacodec;

import androidx.media3.common.Format;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.AbstractC1053p6;
import com.dev47apps.obsdroidcam.AbstractC1098q6;
import com.dev47apps.obsdroidcam.AbstractC1143r6;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class MediaCodecPerformancePointCoverageProvider {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Boolean f9929zyhKqkFVOX;

    public static final class Api29 {
        private Api29() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static int m10412EcrQTnpuWeUzy(List list, android.media.MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint) {
            for (int i = 0; i < list.size(); i++) {
                if (AbstractC1143r6.m21296zyhKqkFVOX(list.get(i)).covers(performancePoint)) {
                    return 2;
                }
            }
            return 1;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static boolean m10413ixm() {
            List supportedPerformancePoints;
            if (Util.f8239zyhKqkFVOX >= 35) {
                return false;
            }
            try {
                Format formatM7454eUzyhK = new Format.Builder().m7450AaYbLdH("video/avc").m7454eUzyhK();
                if (formatM7454eUzyhK.f7273zyhKq != null) {
                    List listM10526xm = MediaCodecUtil.m10526xm(MediaCodecSelector.f10009zyhKqkFVOX, formatM7454eUzyhK, false, false);
                    for (int i = 0; i < listM10526xm.size(); i++) {
                        if (((MediaCodecInfo) listM10526xm.get(i)).f9919RSAaYb != null && ((MediaCodecInfo) listM10526xm.get(i)).f9919RSAaYb.getVideoCapabilities() != null && (supportedPerformancePoints = ((MediaCodecInfo) listM10526xm.get(i)).f9919RSAaYb.getVideoCapabilities().getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                            AbstractC1098q6.m21197zyhKqkFVOX();
                            return m10412EcrQTnpuWeUzy(supportedPerformancePoints, AbstractC1053p6.m21122zyhKqkFVOX(1280, 720, 60)) == 1;
                        }
                    }
                }
            } catch (MediaCodecUtil.DecoderQueryException unused) {
            }
            return true;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static int m10414zyhKqkFVOX(android.media.MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
            List supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
            if (supportedPerformancePoints == null || supportedPerformancePoints.isEmpty()) {
                return 0;
            }
            AbstractC1098q6.m21197zyhKqkFVOX();
            int iM10412EcrQTnpuWeUzy = m10412EcrQTnpuWeUzy(supportedPerformancePoints, AbstractC1053p6.m21122zyhKqkFVOX(i, i2, (int) d));
            if (iM10412EcrQTnpuWeUzy == 1 && MediaCodecPerformancePointCoverageProvider.f9929zyhKqkFVOX == null) {
                Boolean unused = MediaCodecPerformancePointCoverageProvider.f9929zyhKqkFVOX = Boolean.valueOf(m10413ixm());
                if (MediaCodecPerformancePointCoverageProvider.f9929zyhKqkFVOX.booleanValue()) {
                    return 0;
                }
            }
            return iM10412EcrQTnpuWeUzy;
        }
    }

    private MediaCodecPerformancePointCoverageProvider() {
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m10410ixm(android.media.MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        if (Util.f8239zyhKqkFVOX < 29) {
            return 0;
        }
        Boolean bool = f9929zyhKqkFVOX;
        if (bool == null || !bool.booleanValue()) {
            return Api29.m10414zyhKqkFVOX(videoCapabilities, i, i2, d);
        }
        return 0;
    }
}
