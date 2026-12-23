package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzapu {

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final byte[] f27952oBRSAaY = {0, 0, 1};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f27953EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public byte[] f27954RSAaYb = new byte[128];

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f27955ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean f27956zyhKqkFVOX;

    public zzapu(int i) {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m29953EcrQTnpuWeUzy(int i, int i2) {
        if (this.f27956zyhKqkFVOX) {
            int i3 = this.f27953EcrQTnpuWeUzy - i2;
            this.f27953EcrQTnpuWeUzy = i3;
            if (this.f27955ixm != 0 || i != 181) {
                this.f27956zyhKqkFVOX = false;
                return true;
            }
            this.f27955ixm = i3;
        } else if (i == 179) {
            this.f27956zyhKqkFVOX = true;
        }
        m29954ixm(f27952oBRSAaY, 0, 3);
        return false;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m29954ixm(byte[] bArr, int i, int i2) {
        if (this.f27956zyhKqkFVOX) {
            int i3 = i2 - i;
            byte[] bArr2 = this.f27954RSAaYb;
            int length = bArr2.length;
            int i4 = this.f27953EcrQTnpuWeUzy + i3;
            if (length < i4) {
                this.f27954RSAaYb = Arrays.copyOf(bArr2, i4 + i4);
            }
            System.arraycopy(bArr, i, this.f27954RSAaYb, this.f27953EcrQTnpuWeUzy, i3);
            this.f27953EcrQTnpuWeUzy += i3;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m29955zyhKqkFVOX() {
        this.f27956zyhKqkFVOX = false;
        this.f27953EcrQTnpuWeUzy = 0;
        this.f27955ixm = 0;
    }
}
