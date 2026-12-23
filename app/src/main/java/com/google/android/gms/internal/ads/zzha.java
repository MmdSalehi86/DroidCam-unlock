package com.google.android.gms.internal.ads;

import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes2.dex */
public final class zzha {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f41993EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f41994RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f41995ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final byte[] f41996zyhKqkFVOX;

    public zzha(byte[] bArr) {
        this.f41996zyhKqkFVOX = bArr;
        this.f41993EcrQTnpuWeUzy = bArr.length;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int m37696EcrQTnpuWeUzy(int i) {
        int i2 = this.f41995ixm;
        int i3 = 8 - this.f41994RSAaYb;
        int i4 = i2 + 1;
        byte[] bArr = this.f41996zyhKqkFVOX;
        int iMin = Math.min(i, i3);
        int i5 = ((bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> this.f41994RSAaYb) & (255 >> (8 - iMin));
        while (iMin < i) {
            i5 |= (bArr[i4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << iMin;
            iMin += 8;
            i4++;
        }
        int i6 = i5 & ((-1) >>> (32 - i));
        m37698ixm(i);
        return i6;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int m37697RSAaYb() {
        return (this.f41995ixm * 8) + this.f41994RSAaYb;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m37698ixm(int i) {
        int i2;
        int i3 = i / 8;
        int i4 = this.f41995ixm + i3;
        this.f41995ixm = i4;
        int i5 = this.f41994RSAaYb + (i - (i3 * 8));
        this.f41994RSAaYb = i5;
        if (i5 > 7) {
            i4++;
            this.f41995ixm = i4;
            i5 -= 8;
            this.f41994RSAaYb = i5;
        }
        boolean z = false;
        if (i4 >= 0 && (i4 < (i2 = this.f41993EcrQTnpuWeUzy) || (i4 == i2 && i5 == 0))) {
            z = true;
        }
        zzgtj.m37382lCixm(z);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m37699zyhKqkFVOX() {
        int i = (this.f41996zyhKqkFVOX[this.f41995ixm] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> this.f41994RSAaYb;
        m37698ixm(1);
        return 1 == (i & 1);
    }
}
