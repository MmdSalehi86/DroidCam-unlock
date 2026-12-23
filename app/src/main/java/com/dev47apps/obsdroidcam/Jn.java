package com.dev47apps.obsdroidcam;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class Jn extends AbstractC0575ed {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f17123EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public byte[] f17124zyhKqkFVOX;

    public /* synthetic */ Jn(byte[] bArr, AbstractC2384x95afd76d abstractC2384x95afd76d) {
        this(bArr);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo17128EcrQTnpuWeUzy(int i) {
        if (In.m17711OXoBRSAaYbL(this.f17124zyhKqkFVOX) < i) {
            byte[] bArr = this.f17124zyhKqkFVOX;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, AbstractC0218Fe.m17451EcrQTnpuWeUzy(i, In.m17711OXoBRSAaYbL(bArr) * 2));
            N.m18281oBRSAaY(bArrCopyOf, "copyOf(this, newSize)");
            this.f17124zyhKqkFVOX = In.m17709jtfZsNJMlC(bArrCopyOf);
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public int mo17129RSAaYb() {
        return this.f17123EcrQTnpuWeUzy;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public /* bridge */ /* synthetic */ Object mo17130zyhKqkFVOX() {
        return In.m17707ixm(m17796jtfZsNJMlC());
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public byte[] m17796jtfZsNJMlC() {
        byte[] bArrCopyOf = Arrays.copyOf(this.f17124zyhKqkFVOX, mo17129RSAaYb());
        N.m18281oBRSAaY(bArrCopyOf, "copyOf(this, newSize)");
        return In.m17709jtfZsNJMlC(bArrCopyOf);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m17797oBRSAaY(byte b) {
        AbstractC0575ed.m20158ixm(this, 0, 1, null);
        byte[] bArr = this.f17124zyhKqkFVOX;
        int iMo17129RSAaYb = mo17129RSAaYb();
        this.f17123EcrQTnpuWeUzy = iMo17129RSAaYb + 1;
        In.m17710xm(bArr, iMo17129RSAaYb, b);
    }

    public Jn(byte[] bArr) {
        this.f17124zyhKqkFVOX = bArr;
        this.f17123EcrQTnpuWeUzy = In.m17711OXoBRSAaYbL(bArr);
        mo17128EcrQTnpuWeUzy(10);
    }
}
