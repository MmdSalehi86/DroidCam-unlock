package com.google.android.gms.internal.ads;

import android.media.metrics.LogSessionId;
import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public final class zzqf {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzqf f44379ixm;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzqe f44380EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f44381zyhKqkFVOX;

    static {
        new zzqf("");
        f44379ixm = new zzqf("preload");
    }

    public zzqf(String str) {
        this.f44381zyhKqkFVOX = str;
        this.f44380EcrQTnpuWeUzy = Build.VERSION.SDK_INT >= 31 ? new zzqe() : null;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized void m40630EcrQTnpuWeUzy(LogSessionId logSessionId) {
        zzqe zzqeVar = this.f44380EcrQTnpuWeUzy;
        if (zzqeVar == null) {
            throw null;
        }
        zzgtj.m37382lCixm(zzqeVar.f44378zyhKqkFVOX.equals(LogSessionId.LOG_SESSION_ID_NONE));
        zzqeVar.f44378zyhKqkFVOX = logSessionId;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized LogSessionId m40631zyhKqkFVOX() {
        zzqe zzqeVar;
        zzqeVar = this.f44380EcrQTnpuWeUzy;
        if (zzqeVar == null) {
            throw null;
        }
        return zzqeVar.f44378zyhKqkFVOX;
    }
}
