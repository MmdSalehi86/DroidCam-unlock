package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeh {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long[] f37307EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f37308zyhKqkFVOX;

    public zzeh() {
        this(32);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m34760EcrQTnpuWeUzy(long[] jArr) {
        int i = this.f37308zyhKqkFVOX;
        int length = jArr.length;
        int i2 = i + length;
        long[] jArr2 = this.f37307EcrQTnpuWeUzy;
        int length2 = jArr2.length;
        if (i2 > length2) {
            this.f37307EcrQTnpuWeUzy = Arrays.copyOf(jArr2, Math.max(length2 + length2, i2));
        }
        System.arraycopy(jArr, 0, this.f37307EcrQTnpuWeUzy, this.f37308zyhKqkFVOX, length);
        this.f37308zyhKqkFVOX = i2;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int m34761RSAaYb() {
        return this.f37308zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long m34762ixm(int i) {
        if (i >= 0 && i < this.f37308zyhKqkFVOX) {
            return this.f37307EcrQTnpuWeUzy[i];
        }
        int i2 = this.f37308zyhKqkFVOX;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 24 + String.valueOf(i2).length());
        sb.append("Invalid index ");
        sb.append(i);
        sb.append(", size is ");
        sb.append(i2);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m34763zyhKqkFVOX(long j) {
        int i = this.f37308zyhKqkFVOX;
        long[] jArr = this.f37307EcrQTnpuWeUzy;
        if (i == jArr.length) {
            this.f37307EcrQTnpuWeUzy = Arrays.copyOf(jArr, i + i);
        }
        long[] jArr2 = this.f37307EcrQTnpuWeUzy;
        int i2 = this.f37308zyhKqkFVOX;
        this.f37308zyhKqkFVOX = i2 + 1;
        jArr2[i2] = 0;
    }

    public zzeh(int i) {
        this.f37307EcrQTnpuWeUzy = new long[i];
    }
}
