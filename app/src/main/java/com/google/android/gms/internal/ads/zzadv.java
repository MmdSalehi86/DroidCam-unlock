package com.google.android.gms.internal.ads;

import android.util.Range;

/* JADX INFO: loaded from: classes2.dex */
final class zzadv {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long f26522EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Range f26523RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public double f26524ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public long f26525zyhKqkFVOX;

    public zzadv(float f) {
        Range range = new Range(Double.valueOf(0.0d), Double.valueOf(1.0d));
        this.f26523RSAaYb = range;
        this.f26524ixm = ((Double) range.getUpper()).doubleValue();
        this.f26525zyhKqkFVOX = -9223372036854775807L;
        this.f26522EcrQTnpuWeUzy = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long m29237EcrQTnpuWeUzy(long j) {
        long j2 = this.f26525zyhKqkFVOX;
        if (j2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (long) (this.f26522EcrQTnpuWeUzy + ((j - j2) * this.f26524ixm));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m29238RSAaYb() {
        this.f26524ixm = ((Double) this.f26523RSAaYb.getUpper()).doubleValue();
        this.f26525zyhKqkFVOX = -9223372036854775807L;
        this.f26522EcrQTnpuWeUzy = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m29239ixm(float f) {
        zzgtj.m37387zyhKqkFVOX(f > 0.0f);
        this.f26523RSAaYb = new Range(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) f)));
        m29238RSAaYb();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m29240zyhKqkFVOX(long j, long j2) {
        double dDoubleValue;
        zzgtj.m37387zyhKqkFVOX(j != -9223372036854775807L);
        zzgtj.m37387zyhKqkFVOX(j2 != -9223372036854775807L);
        long j3 = this.f26525zyhKqkFVOX;
        if (j3 != -9223372036854775807L) {
            long j4 = this.f26522EcrQTnpuWeUzy;
            if (j4 == -9223372036854775807L || j == j3) {
                dDoubleValue = ((Double) this.f26523RSAaYb.getUpper()).doubleValue();
            } else {
                dDoubleValue = (j2 - j4) / (j - j3);
            }
        } else {
            dDoubleValue = ((Double) this.f26523RSAaYb.getUpper()).doubleValue();
        }
        this.f26524ixm = (this.f26524ixm * 0.800000011920929d) + (((Double) this.f26523RSAaYb.clamp(Double.valueOf(dDoubleValue))).doubleValue() * 0.20000000298023224d);
        this.f26525zyhKqkFVOX = j;
        this.f26522EcrQTnpuWeUzy = j2;
    }
}
