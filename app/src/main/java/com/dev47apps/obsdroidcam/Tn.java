package com.dev47apps.obsdroidcam;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class Tn extends AbstractC0575ed {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f17824EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public long[] f17825zyhKqkFVOX;

    public /* synthetic */ Tn(long[] jArr, AbstractC2384x95afd76d abstractC2384x95afd76d) {
        this(jArr);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo17128EcrQTnpuWeUzy(int i) {
        if (Sn.m18866OXoBRSAaYbL(this.f17825zyhKqkFVOX) < i) {
            long[] jArr = this.f17825zyhKqkFVOX;
            long[] jArrCopyOf = Arrays.copyOf(jArr, AbstractC0218Fe.m17451EcrQTnpuWeUzy(i, Sn.m18866OXoBRSAaYbL(jArr) * 2));
            N.m18281oBRSAaY(jArrCopyOf, "copyOf(this, newSize)");
            this.f17825zyhKqkFVOX = Sn.m18864jtfZsNJMlC(jArrCopyOf);
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public int mo17129RSAaYb() {
        return this.f17824EcrQTnpuWeUzy;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public /* bridge */ /* synthetic */ Object mo17130zyhKqkFVOX() {
        return Sn.m18862ixm(m18919jtfZsNJMlC());
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public long[] m18919jtfZsNJMlC() {
        long[] jArrCopyOf = Arrays.copyOf(this.f17825zyhKqkFVOX, mo17129RSAaYb());
        N.m18281oBRSAaY(jArrCopyOf, "copyOf(this, newSize)");
        return Sn.m18864jtfZsNJMlC(jArrCopyOf);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m18920oBRSAaY(long j) {
        AbstractC0575ed.m20158ixm(this, 0, 1, null);
        long[] jArr = this.f17825zyhKqkFVOX;
        int iMo17129RSAaYb = mo17129RSAaYb();
        this.f17824EcrQTnpuWeUzy = iMo17129RSAaYb + 1;
        Sn.m18865xm(jArr, iMo17129RSAaYb, j);
    }

    public Tn(long[] jArr) {
        this.f17825zyhKqkFVOX = jArr;
        this.f17824EcrQTnpuWeUzy = Sn.m18866OXoBRSAaYbL(jArr);
        mo17128EcrQTnpuWeUzy(10);
    }
}
