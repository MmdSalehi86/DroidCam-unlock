package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzamt {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f27513RSAaYb;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f27516oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzamu f27515zyhKqkFVOX = new zzamu();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzet f27512EcrQTnpuWeUzy = new zzet(new byte[65025], 0);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f27514ixm = -1;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m29746EcrQTnpuWeUzy(zzafz zzafzVar) {
        if (this.f27516oBRSAaY) {
            this.f27516oBRSAaY = false;
            this.f27512EcrQTnpuWeUzy.m35168EcrQTnpuWeUz(0);
        }
        while (true) {
            if (this.f27516oBRSAaY) {
                return true;
            }
            int i = this.f27514ixm;
            if (i < 0) {
                zzamu zzamuVar = this.f27515zyhKqkFVOX;
                if (!zzamuVar.m29752EcrQTnpuWeUzy(zzafzVar, -1L) || !zzamuVar.m29753ixm(zzafzVar, true)) {
                    return false;
                }
                int iM29750jtfZsNJMlC = zzamuVar.f27518RSAaYb;
                if ((zzamuVar.f27520zyhKqkFVOX & 1) == 1 && this.f27512EcrQTnpuWeUzy.m35183jtfZsNJMlC() == 0) {
                    iM29750jtfZsNJMlC += m29750jtfZsNJMlC(0);
                    i = this.f27513RSAaYb;
                } else {
                    i = 0;
                }
                if (!zzagc.m29414RSAaYb(zzafzVar, iM29750jtfZsNJMlC)) {
                    return false;
                }
                this.f27514ixm = i;
            }
            int iM29750jtfZsNJMlC2 = m29750jtfZsNJMlC(i);
            int i2 = this.f27514ixm + this.f27513RSAaYb;
            if (iM29750jtfZsNJMlC2 > 0) {
                zzet zzetVar = this.f27512EcrQTnpuWeUzy;
                zzetVar.m35151RSAaY(zzetVar.m35183jtfZsNJMlC() + iM29750jtfZsNJMlC2);
                if (!zzagc.m29415ixm(zzafzVar, zzetVar.m35148EcrQTnpuWeU(), zzetVar.m35183jtfZsNJMlC(), iM29750jtfZsNJMlC2)) {
                    return false;
                }
                zzetVar.m35153zyhKqkFVO(zzetVar.m35183jtfZsNJMlC() + iM29750jtfZsNJMlC2);
                this.f27516oBRSAaY = this.f27515zyhKqkFVOX.f27521jtfZsNJMlC[i2 + (-1)] != 255;
            }
            if (i2 == this.f27515zyhKqkFVOX.f27519ixm) {
                i2 = -1;
            }
            this.f27514ixm = i2;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzet m29747RSAaYb() {
        return this.f27512EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzamu m29748ixm() {
        return this.f27515zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m29749zyhKqkFVOX() {
        this.f27515zyhKqkFVOX.m29754zyhKqkFVOX();
        this.f27512EcrQTnpuWeUzy.m35168EcrQTnpuWeUz(0);
        this.f27514ixm = -1;
        this.f27516oBRSAaY = false;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int m29750jtfZsNJMlC(int i) {
        int i2;
        int i3 = 0;
        this.f27513RSAaYb = 0;
        do {
            int i4 = this.f27513RSAaYb;
            int i5 = i + i4;
            zzamu zzamuVar = this.f27515zyhKqkFVOX;
            if (i5 >= zzamuVar.f27519ixm) {
                break;
            }
            this.f27513RSAaYb = i4 + 1;
            i2 = zzamuVar.f27521jtfZsNJMlC[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m29751oBRSAaY() {
        zzet zzetVar = this.f27512EcrQTnpuWeUzy;
        if (zzetVar.m35148EcrQTnpuWeU().length == 65025) {
            return;
        }
        zzetVar.m35149VOXoBRSAa(Arrays.copyOf(zzetVar.m35148EcrQTnpuWeU(), Math.max(65025, zzetVar.m35183jtfZsNJMlC())), zzetVar.m35183jtfZsNJMlC());
    }
}
