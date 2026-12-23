package com.dev47apps.obsdroidcam;

import java.util.Arrays;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1091q extends AbstractC0575ed {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f19846EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int[] f19847zyhKqkFVOX;

    public C1091q(int[] iArr) {
        N.m18278jtfZsNJMlC(iArr, "bufferWithData");
        this.f19847zyhKqkFVOX = iArr;
        this.f19846EcrQTnpuWeUzy = iArr.length;
        mo17128EcrQTnpuWeUzy(10);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo17128EcrQTnpuWeUzy(int i) {
        int[] iArr = this.f19847zyhKqkFVOX;
        if (iArr.length < i) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, AbstractC0218Fe.m17451EcrQTnpuWeUzy(i, iArr.length * 2));
            N.m18281oBRSAaY(iArrCopyOf, "copyOf(this, newSize)");
            this.f19847zyhKqkFVOX = iArrCopyOf;
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public int mo17129RSAaYb() {
        return this.f19846EcrQTnpuWeUzy;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int[] mo17130zyhKqkFVOX() {
        int[] iArrCopyOf = Arrays.copyOf(this.f19847zyhKqkFVOX, mo17129RSAaYb());
        N.m18281oBRSAaY(iArrCopyOf, "copyOf(this, newSize)");
        return iArrCopyOf;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m21191oBRSAaY(int i) {
        AbstractC0575ed.m20158ixm(this, 0, 1, null);
        int[] iArr = this.f19847zyhKqkFVOX;
        int iMo17129RSAaYb = mo17129RSAaYb();
        this.f19846EcrQTnpuWeUzy = iMo17129RSAaYb + 1;
        iArr[iMo17129RSAaYb] = i;
    }
}
