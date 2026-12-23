package com.google.android.gms.internal.ads;

import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzajv {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f27046EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f27047ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long f27048zyhKqkFVOX;

    public zzajv(long j, long j2, int i) {
        zzgtj.m37387zyhKqkFVOX(j < j2);
        this.f27048zyhKqkFVOX = j;
        this.f27046EcrQTnpuWeUzy = j2;
        this.f27047ixm = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzajv.class == obj.getClass()) {
            zzajv zzajvVar = (zzajv) obj;
            if (this.f27048zyhKqkFVOX == zzajvVar.f27048zyhKqkFVOX && this.f27046EcrQTnpuWeUzy == zzajvVar.f27046EcrQTnpuWeUzy && this.f27047ixm == zzajvVar.f27047ixm) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f27048zyhKqkFVOX), Long.valueOf(this.f27046EcrQTnpuWeUzy), Integer.valueOf(this.f27047ixm));
    }

    public final String toString() {
        Object[] objArr = {Long.valueOf(this.f27048zyhKqkFVOX), Long.valueOf(this.f27046EcrQTnpuWeUzy), Integer.valueOf(this.f27047ixm)};
        String str = zzfl.f39469zyhKqkFVOX;
        return String.format(Locale.US, "Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", objArr);
    }
}
