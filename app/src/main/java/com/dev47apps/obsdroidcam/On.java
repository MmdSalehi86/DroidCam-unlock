package com.dev47apps.obsdroidcam;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class On extends AbstractC0575ed {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f17460EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int[] f17461zyhKqkFVOX;

    public /* synthetic */ On(int[] iArr, AbstractC2384x95afd76d abstractC2384x95afd76d) {
        this(iArr);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo17128EcrQTnpuWeUzy(int i) {
        if (Nn.m18327OXoBRSAaYbL(this.f17461zyhKqkFVOX) < i) {
            int[] iArr = this.f17461zyhKqkFVOX;
            int[] iArrCopyOf = Arrays.copyOf(iArr, AbstractC0218Fe.m17451EcrQTnpuWeUzy(i, Nn.m18327OXoBRSAaYbL(iArr) * 2));
            N.m18281oBRSAaY(iArrCopyOf, "copyOf(this, newSize)");
            this.f17461zyhKqkFVOX = Nn.m18325jtfZsNJMlC(iArrCopyOf);
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public int mo17129RSAaYb() {
        return this.f17460EcrQTnpuWeUzy;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public /* bridge */ /* synthetic */ Object mo17130zyhKqkFVOX() {
        return Nn.m18323ixm(m18384jtfZsNJMlC());
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int[] m18384jtfZsNJMlC() {
        int[] iArrCopyOf = Arrays.copyOf(this.f17461zyhKqkFVOX, mo17129RSAaYb());
        N.m18281oBRSAaY(iArrCopyOf, "copyOf(this, newSize)");
        return Nn.m18325jtfZsNJMlC(iArrCopyOf);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m18385oBRSAaY(int i) {
        AbstractC0575ed.m20158ixm(this, 0, 1, null);
        int[] iArr = this.f17461zyhKqkFVOX;
        int iMo17129RSAaYb = mo17129RSAaYb();
        this.f17460EcrQTnpuWeUzy = iMo17129RSAaYb + 1;
        Nn.m18326xm(iArr, iMo17129RSAaYb, i);
    }

    public On(int[] iArr) {
        this.f17461zyhKqkFVOX = iArr;
        this.f17460EcrQTnpuWeUzy = Nn.m18327OXoBRSAaYbL(iArr);
        mo17128EcrQTnpuWeUzy(10);
    }
}
