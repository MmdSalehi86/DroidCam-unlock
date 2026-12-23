package com.google.android.gms.internal.ads;

import com.applovin.shadow.okhttp3.internal.ws.RealWebSocket;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes2.dex */
final class zzaki {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f27199EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzet f27200zyhKqkFVOX = new zzet(8);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long m29571EcrQTnpuWeUzy(zzafz zzafzVar) {
        int i;
        zzet zzetVar = this.f27200zyhKqkFVOX;
        zzafp zzafpVar = (zzafp) zzafzVar;
        int i2 = 0;
        zzafpVar.mo29376ixm(zzetVar.m35148EcrQTnpuWeU(), 0, 1, false);
        int i3 = zzetVar.m35148EcrQTnpuWeU()[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (i3 == 0) {
            return Long.MIN_VALUE;
        }
        int i4 = 128;
        int i5 = 0;
        while (true) {
            i = i5 + 1;
            if ((i3 & i4) != 0) {
                break;
            }
            i4 >>= 1;
            i5 = i;
        }
        int i6 = i3 & (~i4);
        zzafpVar.mo29376ixm(zzetVar.m35148EcrQTnpuWeU(), 1, i5, false);
        while (i2 < i5) {
            i2++;
            i6 = (zzetVar.m35148EcrQTnpuWeU()[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + (i6 << 8);
        }
        this.f27199EcrQTnpuWeUzy += i;
        return i6;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m29572zyhKqkFVOX(zzafz zzafzVar) throws EOFException, InterruptedIOException {
        long jMo29365EcrQTnpuWeU = zzafzVar.mo29365EcrQTnpuWeU();
        long j = RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
        if (jMo29365EcrQTnpuWeU != -1 && jMo29365EcrQTnpuWeU <= RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            j = jMo29365EcrQTnpuWeU;
        }
        zzet zzetVar = this.f27200zyhKqkFVOX;
        zzafp zzafpVar = (zzafp) zzafzVar;
        zzafpVar.mo29376ixm(zzetVar.m35148EcrQTnpuWeU(), 0, 4, false);
        this.f27199EcrQTnpuWeUzy = 4;
        for (long jM35185tfZsNJMlCixm = zzetVar.m35185tfZsNJMlCixm(); jM35185tfZsNJMlCixm != 440786851; jM35185tfZsNJMlCixm = ((jM35185tfZsNJMlCixm << 8) & (-256)) | ((long) (zzetVar.m35148EcrQTnpuWeU()[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED))) {
            int i = (int) j;
            int i2 = this.f27199EcrQTnpuWeUzy + 1;
            this.f27199EcrQTnpuWeUzy = i2;
            if (i2 == i) {
                return false;
            }
            zzafpVar.mo29376ixm(zzetVar.m35148EcrQTnpuWeU(), 0, 1, false);
        }
        long jM29571EcrQTnpuWeUzy = m29571EcrQTnpuWeUzy(zzafzVar);
        long j2 = this.f27199EcrQTnpuWeUzy;
        if (jM29571EcrQTnpuWeUzy != Long.MIN_VALUE) {
            long j3 = j2 + jM29571EcrQTnpuWeUzy;
            if (jMo29365EcrQTnpuWeU == -1 || j3 < jMo29365EcrQTnpuWeU) {
                while (true) {
                    long j4 = this.f27199EcrQTnpuWeUzy;
                    if (j4 < j3) {
                        if (m29571EcrQTnpuWeUzy(zzafzVar) == Long.MIN_VALUE) {
                            return false;
                        }
                        long jM29571EcrQTnpuWeUzy2 = m29571EcrQTnpuWeUzy(zzafzVar);
                        if (jM29571EcrQTnpuWeUzy2 < 0) {
                            return false;
                        }
                        if (jM29571EcrQTnpuWeUzy2 != 0) {
                            int i3 = (int) jM29571EcrQTnpuWeUzy2;
                            zzafpVar.m29373ixm(i3, false);
                            this.f27199EcrQTnpuWeUzy += i3;
                        }
                    } else if (j4 == j3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
