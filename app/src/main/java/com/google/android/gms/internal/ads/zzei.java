package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzei {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f37351EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long[] f37352RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f37353ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f37354zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f37355oBRSAaY;

    public zzei() {
        throw null;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long m34782EcrQTnpuWeUzy() {
        int i = this.f37353ixm;
        if (i == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = this.f37352RSAaYb;
        int i2 = this.f37354zyhKqkFVOX;
        long j = jArr[i2];
        this.f37354zyhKqkFVOX = this.f37355oBRSAaY & (i2 + 1);
        this.f37353ixm = i - 1;
        return j;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m34783RSAaYb() {
        return this.f37353ixm == 0;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long m34784ixm() {
        if (this.f37353ixm != 0) {
            return this.f37352RSAaYb[this.f37354zyhKqkFVOX];
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m34785zyhKqkFVOX(long j) {
        int i = this.f37353ixm;
        long[] jArr = this.f37352RSAaYb;
        int length = jArr.length;
        if (i == length) {
            int i2 = length + length;
            if (i2 < 0) {
                throw new IllegalStateException();
            }
            long[] jArr2 = new long[i2];
            int i3 = this.f37354zyhKqkFVOX;
            int i4 = length - i3;
            System.arraycopy(jArr, i3, jArr2, 0, i4);
            System.arraycopy(this.f37352RSAaYb, 0, jArr2, i4, i3);
            this.f37354zyhKqkFVOX = 0;
            this.f37351EcrQTnpuWeUzy = this.f37353ixm - 1;
            this.f37352RSAaYb = jArr2;
            this.f37355oBRSAaY = jArr2.length - 1;
            jArr = jArr2;
        }
        int i5 = (this.f37351EcrQTnpuWeUzy + 1) & this.f37355oBRSAaY;
        this.f37351EcrQTnpuWeUzy = i5;
        jArr[i5] = j;
        this.f37353ixm++;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m34786oBRSAaY() {
        this.f37354zyhKqkFVOX = 0;
        this.f37351EcrQTnpuWeUzy = -1;
        this.f37353ixm = 0;
    }

    public zzei(int i) {
        int i2 = 16;
        if (Integer.bitCount(16) != 1) {
            int iHighestOneBit = Integer.highestOneBit(15);
            i2 = iHighestOneBit + iHighestOneBit;
        }
        this.f37354zyhKqkFVOX = 0;
        this.f37351EcrQTnpuWeUzy = -1;
        this.f37353ixm = 0;
        long[] jArr = new long[i2];
        this.f37352RSAaYb = jArr;
        this.f37355oBRSAaY = jArr.length - 1;
    }
}
