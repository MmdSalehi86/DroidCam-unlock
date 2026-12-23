package com.dev47apps.obsdroidcam;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class Zn extends AbstractC0575ed {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f18332EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public short[] f18333zyhKqkFVOX;

    public /* synthetic */ Zn(short[] sArr, AbstractC2384x95afd76d abstractC2384x95afd76d) {
        this(sArr);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo17128EcrQTnpuWeUzy(int i) {
        if (Yn.m19433OXoBRSAaYbL(this.f18333zyhKqkFVOX) < i) {
            short[] sArr = this.f18333zyhKqkFVOX;
            short[] sArrCopyOf = Arrays.copyOf(sArr, AbstractC0218Fe.m17451EcrQTnpuWeUzy(i, Yn.m19433OXoBRSAaYbL(sArr) * 2));
            N.m18281oBRSAaY(sArrCopyOf, "copyOf(this, newSize)");
            this.f18333zyhKqkFVOX = Yn.m19431jtfZsNJMlC(sArrCopyOf);
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public int mo17129RSAaYb() {
        return this.f18332EcrQTnpuWeUzy;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public /* bridge */ /* synthetic */ Object mo17130zyhKqkFVOX() {
        return Yn.m19429ixm(m19551jtfZsNJMlC());
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public short[] m19551jtfZsNJMlC() {
        short[] sArrCopyOf = Arrays.copyOf(this.f18333zyhKqkFVOX, mo17129RSAaYb());
        N.m18281oBRSAaY(sArrCopyOf, "copyOf(this, newSize)");
        return Yn.m19431jtfZsNJMlC(sArrCopyOf);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m19552oBRSAaY(short s) {
        AbstractC0575ed.m20158ixm(this, 0, 1, null);
        short[] sArr = this.f18333zyhKqkFVOX;
        int iMo17129RSAaYb = mo17129RSAaYb();
        this.f18332EcrQTnpuWeUzy = iMo17129RSAaYb + 1;
        Yn.m19432xm(sArr, iMo17129RSAaYb, s);
    }

    public Zn(short[] sArr) {
        this.f18333zyhKqkFVOX = sArr;
        this.f18332EcrQTnpuWeUzy = Yn.m19433OXoBRSAaYbL(sArr);
        mo17128EcrQTnpuWeUzy(10);
    }
}
