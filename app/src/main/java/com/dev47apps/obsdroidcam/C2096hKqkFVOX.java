package com.dev47apps.obsdroidcam;

import java.util.Arrays;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㒰Å㟜Ã㠕Äᜃï㡡Ýゞhᢑô㜻K〤Ï㼄Âᇽq㟯Í㩰k㴹F㨦V㭒çⰒOᗟÕ㥄ØᙟX, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2096hKqkFVOX extends AbstractC0575ed {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f22496EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public double[] f22497zyhKqkFVOX;

    public C2096hKqkFVOX(double[] dArr) {
        N.m18278jtfZsNJMlC(dArr, "bufferWithData");
        this.f22497zyhKqkFVOX = dArr;
        this.f22496EcrQTnpuWeUzy = dArr.length;
        mo17128EcrQTnpuWeUzy(10);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo17128EcrQTnpuWeUzy(int i) {
        double[] dArr = this.f22497zyhKqkFVOX;
        if (dArr.length < i) {
            double[] dArrCopyOf = Arrays.copyOf(dArr, AbstractC0218Fe.m17451EcrQTnpuWeUzy(i, dArr.length * 2));
            N.m18281oBRSAaY(dArrCopyOf, "copyOf(this, newSize)");
            this.f22497zyhKqkFVOX = dArrCopyOf;
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public int mo17129RSAaYb() {
        return this.f22496EcrQTnpuWeUzy;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public double[] mo17130zyhKqkFVOX() {
        double[] dArrCopyOf = Arrays.copyOf(this.f22497zyhKqkFVOX, mo17129RSAaYb());
        N.m18281oBRSAaY(dArrCopyOf, "copyOf(this, newSize)");
        return dArrCopyOf;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m24715oBRSAaY(double d) {
        AbstractC0575ed.m20158ixm(this, 0, 1, null);
        double[] dArr = this.f22497zyhKqkFVOX;
        int iMo17129RSAaYb = mo17129RSAaYb();
        this.f22496EcrQTnpuWeUzy = iMo17129RSAaYb + 1;
        dArr[iMo17129RSAaYb] = d;
    }
}
