package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class zzpd {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f48776EcrQTnpuWeUzy = 1;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public long f48777ixm = m45432RSAaYb();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzpf f48778zyhKqkFVOX;

    public zzpd(zzpf zzpfVar) {
        this.f48778zyhKqkFVOX = zzpfVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m45431EcrQTnpuWeUzy() {
        return this.f48778zyhKqkFVOX.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX() >= this.f48777ixm;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long m45432RSAaYb() {
        zzpf zzpfVar = this.f48778zyhKqkFVOX;
        Preconditions.m28484qkFVOXoB(zzpfVar);
        long jLongValue = ((Long) zzfx.f47983xm.m44837EcrQTnpuWeUzy(null)).longValue();
        long jLongValue2 = ((Long) zzfx.f47941sNJMlCixm.m44837EcrQTnpuWeUzy(null)).longValue();
        for (int i = 1; i < this.f48776EcrQTnpuWeUzy; i++) {
            jLongValue += jLongValue;
            if (jLongValue >= jLongValue2) {
                break;
            }
        }
        return zzpfVar.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX() + Math.min(jLongValue, jLongValue2);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ long m45433ixm() {
        return this.f48777ixm;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m45434zyhKqkFVOX() {
        this.f48776EcrQTnpuWeUzy++;
        this.f48777ixm = m45432RSAaYb();
    }
}
