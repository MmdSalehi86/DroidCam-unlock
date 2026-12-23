package com.dev47apps.obsdroidcam;

import java.util.Arrays;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ṰÒ㽾ä㐕o㦋BላíヘüᾧÎ㯌ÔᙺýᕣR㲌SጼAṠÑⲐaᜈêḜã㤟æ㥜YᬲÐᓲb㽮Ó㻗LᨌdἳH㥆ì㘷g, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1864oBRSAaYbLdHg extends AbstractC0575ed {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f21712EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public float[] f21713zyhKqkFVOX;

    public C1864oBRSAaYbLdHg(float[] fArr) {
        N.m18278jtfZsNJMlC(fArr, "bufferWithData");
        this.f21713zyhKqkFVOX = fArr;
        this.f21712EcrQTnpuWeUzy = fArr.length;
        mo17128EcrQTnpuWeUzy(10);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo17128EcrQTnpuWeUzy(int i) {
        float[] fArr = this.f21713zyhKqkFVOX;
        if (fArr.length < i) {
            float[] fArrCopyOf = Arrays.copyOf(fArr, AbstractC0218Fe.m17451EcrQTnpuWeUzy(i, fArr.length * 2));
            N.m18281oBRSAaY(fArrCopyOf, "copyOf(this, newSize)");
            this.f21713zyhKqkFVOX = fArrCopyOf;
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public int mo17129RSAaYb() {
        return this.f21712EcrQTnpuWeUzy;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public float[] mo17130zyhKqkFVOX() {
        float[] fArrCopyOf = Arrays.copyOf(this.f21713zyhKqkFVOX, mo17129RSAaYb());
        N.m18281oBRSAaY(fArrCopyOf, "copyOf(this, newSize)");
        return fArrCopyOf;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m23866oBRSAaY(float f) {
        AbstractC0575ed.m20158ixm(this, 0, 1, null);
        float[] fArr = this.f21713zyhKqkFVOX;
        int iMo17129RSAaYb = mo17129RSAaYb();
        this.f21712EcrQTnpuWeUzy = iMo17129RSAaYb + 1;
        fArr[iMo17129RSAaYb] = f;
    }
}
