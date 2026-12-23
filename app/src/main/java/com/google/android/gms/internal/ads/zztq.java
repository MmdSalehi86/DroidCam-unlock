package com.google.android.gms.internal.ads;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
final class zztq {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long f44680EcrQTnpuWeUzy = -9223372036854775807L;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public long f44681ixm = -9223372036854775807L;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Exception f44682zyhKqkFVOX;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m40949EcrQTnpuWeUzy() {
        if (this.f44682zyhKqkFVOX == null) {
            return false;
        }
        return zztr.m40953RSAaY() || SystemClock.elapsedRealtime() < this.f44681ixm;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m40950ixm() {
        this.f44682zyhKqkFVOX = null;
        this.f44680EcrQTnpuWeUzy = -9223372036854775807L;
        this.f44681ixm = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m40951zyhKqkFVOX(Exception exc) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f44682zyhKqkFVOX == null) {
            this.f44682zyhKqkFVOX = exc;
        }
        if (this.f44680EcrQTnpuWeUzy == -9223372036854775807L && !zztr.m40953RSAaY()) {
            this.f44680EcrQTnpuWeUzy = 200 + jElapsedRealtime;
        }
        long j = this.f44680EcrQTnpuWeUzy;
        if (j == -9223372036854775807L || jElapsedRealtime < j) {
            this.f44681ixm = jElapsedRealtime + 50;
            return;
        }
        Exception exc2 = this.f44682zyhKqkFVOX;
        if (exc2 != exc) {
            exc2.addSuppressed(exc);
        }
        Exception exc3 = this.f44682zyhKqkFVOX;
        m40950ixm();
        throw exc3;
    }
}
