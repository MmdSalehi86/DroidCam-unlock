package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import android.os.Build;
import com.dev47apps.obsdroidcam.AbstractC1053p6;
import com.dev47apps.obsdroidcam.AbstractC1098q6;
import com.dev47apps.obsdroidcam.AbstractC1143r6;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzvn {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m41105EcrQTnpuWeUzy(boolean z) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        List supportedPerformancePoints;
        try {
            zzt zztVar = new zzt();
            zztVar.m40864xm("video/avc");
            zzv zzvVarM40858RSAaYbLdHgwGP = zztVar.m40858RSAaYbLdHgwGP();
            if (zzvVarM40858RSAaYbLdHgwGP.f44838EcrQTnpuWeU != null) {
                List listM41166ixm = zzwf.m41166ixm(zzvv.f44984zyhKqkFVOX, zzvVarM40858RSAaYbLdHgwGP, z, false);
                for (int i = 0; i < listM41166ixm.size(); i++) {
                    if (((zzvm) listM41166ixm.get(i)).f44891RSAaYb != null && (videoCapabilities = ((zzvm) listM41166ixm.get(i)).f44891RSAaYb.getVideoCapabilities()) != null && (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                        AbstractC1098q6.m21197zyhKqkFVOX();
                        return m41106ixm(supportedPerformancePoints, AbstractC1053p6.m21122zyhKqkFVOX(1280, 720, 60));
                    }
                }
            }
        } catch (zzvx unused) {
        }
        return 0;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m41106ixm(List list, MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint) {
        for (int i = 0; i < list.size(); i++) {
            if (AbstractC1143r6.m21296zyhKqkFVOX(list.get(i)).covers(performancePoint)) {
                return 2;
            }
        }
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m41107zyhKqkFVOX(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        List supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
        if (supportedPerformancePoints == null || supportedPerformancePoints.isEmpty()) {
            return 0;
        }
        int iM41106ixm = m41106ixm(supportedPerformancePoints, AbstractC1053p6.m21122zyhKqkFVOX(i, i2, (int) d));
        boolean z = true;
        if (iM41106ixm == 1 && zzvo.f44901zyhKqkFVOX == null) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 37) {
                z = false;
            } else {
                int iM41105EcrQTnpuWeUzy = m41105EcrQTnpuWeUzy(true);
                if (i3 < 35 ? !(m41105EcrQTnpuWeUzy(false) != 2 || iM41105EcrQTnpuWeUzy == 1) : iM41105EcrQTnpuWeUzy != 1) {
                    z = false;
                }
            }
            zzvo.f44901zyhKqkFVOX = Boolean.valueOf(z);
            if (zzvo.f44901zyhKqkFVOX.booleanValue()) {
                return 0;
            }
        }
        return iM41106ixm;
    }
}
