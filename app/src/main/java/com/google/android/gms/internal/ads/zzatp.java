package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import androidx.media3.exoplayer.source.mediaparser.XJJ.QoFXof;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzatp {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final boolean f28377ixm = zzatq.f28380EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f28379zyhKqkFVOX = new ArrayList();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f28378EcrQTnpuWeUzy = false;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized void m30160EcrQTnpuWeUzy(String str) {
        this.f28378EcrQTnpuWeUzy = true;
        List<zzato> list = this.f28379zyhKqkFVOX;
        long j = list.size() == 0 ? 0L : ((zzato) list.get(list.size() - 1)).f28375ixm - ((zzato) list.get(0)).f28375ixm;
        if (j > 0) {
            long j2 = ((zzato) list.get(0)).f28375ixm;
            zzatq.m30162EcrQTnpuWeUzy("(%-4d ms) %s", Long.valueOf(j), str);
            for (zzato zzatoVar : list) {
                long j3 = zzatoVar.f28375ixm;
                zzatq.m30162EcrQTnpuWeUzy("(+%-4d) [%2d] %s", Long.valueOf(j3 - j2), Long.valueOf(zzatoVar.f28374EcrQTnpuWeUzy), zzatoVar.f28376zyhKqkFVOX);
                j2 = j3;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void m30161zyhKqkFVOX(String str, long j) {
        if (this.f28378EcrQTnpuWeUzy) {
            throw new IllegalStateException("Marker added to finished log");
        }
        this.f28379zyhKqkFVOX.add(new zzato(str, j, SystemClock.elapsedRealtime()));
    }

    public final void finalize() {
        if (this.f28378EcrQTnpuWeUzy) {
            return;
        }
        m30160EcrQTnpuWeUzy(QoFXof.OTBr);
        zzatq.m30164ixm("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
    }
}
