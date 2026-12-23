package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzapw {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final byte[] f27975jtfZsNJMlC = {0, 0, 1};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f27976EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f27977RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f27978ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean f27979zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public byte[] f27980oBRSAaY = new byte[128];

    public zzapw(int i) {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m29956EcrQTnpuWeUzy(int i, int i2) {
        int i3 = this.f27976EcrQTnpuWeUzy;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i == 179 || i == 181) {
                            this.f27978ixm -= i2;
                            this.f27979zyhKqkFVOX = false;
                            return true;
                        }
                    } else if ((i & 240) != 32) {
                        zzeg.m34738ixm("H263Reader", "Unexpected start code value");
                        m29958zyhKqkFVOX();
                    } else {
                        this.f27977RSAaYb = this.f27978ixm;
                        this.f27976EcrQTnpuWeUzy = 4;
                    }
                } else if (i > 31) {
                    zzeg.m34738ixm("H263Reader", "Unexpected start code value");
                    m29958zyhKqkFVOX();
                } else {
                    this.f27976EcrQTnpuWeUzy = 3;
                }
            } else if (i != 181) {
                zzeg.m34738ixm("H263Reader", "Unexpected start code value");
                m29958zyhKqkFVOX();
            } else {
                this.f27976EcrQTnpuWeUzy = 2;
            }
        } else if (i == 176) {
            this.f27976EcrQTnpuWeUzy = 1;
            this.f27979zyhKqkFVOX = true;
        }
        m29957ixm(f27975jtfZsNJMlC, 0, 3);
        return false;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m29957ixm(byte[] bArr, int i, int i2) {
        if (this.f27979zyhKqkFVOX) {
            int i3 = i2 - i;
            byte[] bArr2 = this.f27980oBRSAaY;
            int length = bArr2.length;
            int i4 = this.f27978ixm + i3;
            if (length < i4) {
                this.f27980oBRSAaY = Arrays.copyOf(bArr2, i4 + i4);
            }
            System.arraycopy(bArr, i, this.f27980oBRSAaY, this.f27978ixm, i3);
            this.f27978ixm += i3;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m29958zyhKqkFVOX() {
        this.f27979zyhKqkFVOX = false;
        this.f27978ixm = 0;
        this.f27976EcrQTnpuWeUzy = 0;
    }
}
