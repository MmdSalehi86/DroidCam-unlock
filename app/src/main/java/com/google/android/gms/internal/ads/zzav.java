package com.google.android.gms.internal.ads;

import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class zzav {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zzav f28479RSAaYb = new zzav(1.0f, 1.0f);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final float f28480EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f28481ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final float f28482zyhKqkFVOX;

    static {
        String str = zzfl.f39469zyhKqkFVOX;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public zzav(float f, float f2) {
        zzgtj.m37387zyhKqkFVOX(f > 0.0f);
        zzgtj.m37387zyhKqkFVOX(f2 > 0.0f);
        this.f28482zyhKqkFVOX = f;
        this.f28480EcrQTnpuWeUzy = f2;
        this.f28481ixm = Math.round(f * 1000.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzav.class == obj.getClass()) {
            zzav zzavVar = (zzav) obj;
            if (this.f28482zyhKqkFVOX == zzavVar.f28482zyhKqkFVOX && this.f28480EcrQTnpuWeUzy == zzavVar.f28480EcrQTnpuWeUzy) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.floatToRawIntBits(this.f28482zyhKqkFVOX) + 527) * 31) + Float.floatToRawIntBits(this.f28480EcrQTnpuWeUzy);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f28482zyhKqkFVOX), Float.valueOf(this.f28480EcrQTnpuWeUzy)};
        String str = zzfl.f39469zyhKqkFVOX;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long m30219zyhKqkFVOX(long j) {
        return j * ((long) this.f28481ixm);
    }
}
