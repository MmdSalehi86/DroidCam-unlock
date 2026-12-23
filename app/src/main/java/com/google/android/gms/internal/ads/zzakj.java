package com.google.android.gms.internal.ads;

import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes2.dex */
final class zzakj {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final long[] f27201RSAaYb = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f27202EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f27203ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final byte[] f27204zyhKqkFVOX = new byte[8];

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m29573RSAaYb(int i) {
        int i2 = 0;
        while (i2 < 8) {
            int i3 = i2 + 1;
            if ((f27201RSAaYb[i2] & ((long) i)) != 0) {
                return i3;
            }
            i2 = i3;
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static long m29574oBRSAaY(byte[] bArr, int i, boolean z) {
        long j = ((long) bArr[0]) & 255;
        if (z) {
            j &= ~f27201RSAaYb[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (((long) bArr[i2]) & 255);
        }
        return j;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long m29575EcrQTnpuWeUzy(zzafz zzafzVar, boolean z, boolean z2, int i) {
        if (this.f27202EcrQTnpuWeUzy == 0) {
            byte[] bArr = this.f27204zyhKqkFVOX;
            if (!zzafzVar.mo29381Cixm(bArr, 0, 1, z)) {
                return -1L;
            }
            int iM29573RSAaYb = m29573RSAaYb(bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            this.f27203ixm = iM29573RSAaYb;
            if (iM29573RSAaYb == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f27202EcrQTnpuWeUzy = 1;
        }
        int i2 = this.f27203ixm;
        if (i2 > i) {
            this.f27202EcrQTnpuWeUzy = 0;
            return -2L;
        }
        if (i2 != 1) {
            zzafzVar.mo29372sNJMlCixm(this.f27204zyhKqkFVOX, 1, i2 - 1);
        }
        this.f27202EcrQTnpuWeUzy = 0;
        return m29574oBRSAaY(this.f27204zyhKqkFVOX, this.f27203ixm, z2);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m29576ixm() {
        return this.f27203ixm;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m29577zyhKqkFVOX() {
        this.f27202EcrQTnpuWeUzy = 0;
        this.f27203ixm = 0;
    }
}
