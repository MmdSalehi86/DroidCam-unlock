package com.dev47apps.obsdroidcam;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class Bi extends AbstractC0575ed {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f16582EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public short[] f16583zyhKqkFVOX;

    public Bi(short[] sArr) {
        N.m18278jtfZsNJMlC(sArr, "bufferWithData");
        this.f16583zyhKqkFVOX = sArr;
        this.f16582EcrQTnpuWeUzy = sArr.length;
        mo17128EcrQTnpuWeUzy(10);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo17128EcrQTnpuWeUzy(int i) {
        short[] sArr = this.f16583zyhKqkFVOX;
        if (sArr.length < i) {
            short[] sArrCopyOf = Arrays.copyOf(sArr, AbstractC0218Fe.m17451EcrQTnpuWeUzy(i, sArr.length * 2));
            N.m18281oBRSAaY(sArrCopyOf, "copyOf(this, newSize)");
            this.f16583zyhKqkFVOX = sArrCopyOf;
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int mo17129RSAaYb() {
        return this.f16582EcrQTnpuWeUzy;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public short[] mo17130zyhKqkFVOX() {
        short[] sArrCopyOf = Arrays.copyOf(this.f16583zyhKqkFVOX, mo17129RSAaYb());
        N.m18281oBRSAaY(sArrCopyOf, "copyOf(this, newSize)");
        return sArrCopyOf;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m17132oBRSAaY(short s) {
        AbstractC0575ed.m20158ixm(this, 0, 1, null);
        short[] sArr = this.f16583zyhKqkFVOX;
        int iMo17129RSAaYb = mo17129RSAaYb();
        this.f16582EcrQTnpuWeUzy = iMo17129RSAaYb + 1;
        sArr[iMo17129RSAaYb] = s;
    }
}
