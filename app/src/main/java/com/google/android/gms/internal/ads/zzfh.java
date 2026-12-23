package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfh {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Object[] f39099EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f39100RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f39101ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public long[] f39102zyhKqkFVOX;

    public zzfh() {
        throw null;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized void m35517EcrQTnpuWeUzy() {
        this.f39101ixm = 0;
        this.f39100RSAaYb = 0;
        Arrays.fill(this.f39099EcrQTnpuWeUzy, (Object) null);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final synchronized Object m35518RSAaYb() {
        if (this.f39100RSAaYb == 0) {
            return null;
        }
        return m35521jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final synchronized int m35519ixm() {
        return this.f39100RSAaYb;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void m35520zyhKqkFVOX(long j, Object obj) {
        try {
            int i = this.f39100RSAaYb;
            if (i > 0) {
                if (j <= this.f39102zyhKqkFVOX[((this.f39101ixm + i) - 1) % this.f39099EcrQTnpuWeUzy.length]) {
                    m35517EcrQTnpuWeUzy();
                }
            }
            int length = this.f39099EcrQTnpuWeUzy.length;
            if (this.f39100RSAaYb >= length) {
                int i2 = length + length;
                long[] jArr = new long[i2];
                Object[] objArr = new Object[i2];
                int i3 = this.f39101ixm;
                int i4 = length - i3;
                System.arraycopy(this.f39102zyhKqkFVOX, i3, jArr, 0, i4);
                System.arraycopy(this.f39099EcrQTnpuWeUzy, this.f39101ixm, objArr, 0, i4);
                int i5 = this.f39101ixm;
                if (i5 > 0) {
                    System.arraycopy(this.f39102zyhKqkFVOX, 0, jArr, i4, i5);
                    System.arraycopy(this.f39099EcrQTnpuWeUzy, 0, objArr, i4, this.f39101ixm);
                }
                this.f39102zyhKqkFVOX = jArr;
                this.f39099EcrQTnpuWeUzy = objArr;
                this.f39101ixm = 0;
            }
            int i6 = this.f39101ixm;
            int i7 = this.f39100RSAaYb;
            Object[] objArr2 = this.f39099EcrQTnpuWeUzy;
            int length2 = (i6 + i7) % objArr2.length;
            this.f39102zyhKqkFVOX[length2] = j;
            objArr2[length2] = obj;
            this.f39100RSAaYb = i7 + 1;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Object m35521jtfZsNJMlC() {
        zzgtj.m37382lCixm(this.f39100RSAaYb > 0);
        Object[] objArr = this.f39099EcrQTnpuWeUzy;
        int i = this.f39101ixm;
        Object obj = objArr[i];
        objArr[i] = null;
        this.f39101ixm = (i + 1) % objArr.length;
        this.f39100RSAaYb--;
        return obj;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final synchronized Object m35522oBRSAaY(long j) {
        Object objM35521jtfZsNJMlC;
        objM35521jtfZsNJMlC = null;
        while (this.f39100RSAaYb > 0 && j - this.f39102zyhKqkFVOX[this.f39101ixm] >= 0) {
            objM35521jtfZsNJMlC = m35521jtfZsNJMlC();
        }
        return objM35521jtfZsNJMlC;
    }

    public zzfh(int i) {
        this.f39102zyhKqkFVOX = new long[10];
        this.f39099EcrQTnpuWeUzy = new Object[10];
    }
}
