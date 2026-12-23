package com.dev47apps.obsdroidcam;

import java.util.Arrays;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᓋNⵌJぽÀᯜðⱢMᆽéᦪúዘlቋþ㰮ùₜòᐋÿốC㤈µ, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class NJMlC extends AbstractC0575ed {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f20854EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public byte[] f20855zyhKqkFVOX;

    public NJMlC(byte[] bArr) {
        N.m18278jtfZsNJMlC(bArr, "bufferWithData");
        this.f20855zyhKqkFVOX = bArr;
        this.f20854EcrQTnpuWeUzy = bArr.length;
        mo17128EcrQTnpuWeUzy(10);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo17128EcrQTnpuWeUzy(int i) {
        byte[] bArr = this.f20855zyhKqkFVOX;
        if (bArr.length < i) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, AbstractC0218Fe.m17451EcrQTnpuWeUzy(i, bArr.length * 2));
            N.m18281oBRSAaY(bArrCopyOf, "copyOf(this, newSize)");
            this.f20855zyhKqkFVOX = bArrCopyOf;
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public int mo17129RSAaYb() {
        return this.f20854EcrQTnpuWeUzy;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public byte[] mo17130zyhKqkFVOX() {
        byte[] bArrCopyOf = Arrays.copyOf(this.f20855zyhKqkFVOX, mo17129RSAaYb());
        N.m18281oBRSAaY(bArrCopyOf, "copyOf(this, newSize)");
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m22712oBRSAaY(byte b) {
        AbstractC0575ed.m20158ixm(this, 0, 1, null);
        byte[] bArr = this.f20855zyhKqkFVOX;
        int iMo17129RSAaYb = mo17129RSAaYb();
        this.f20854EcrQTnpuWeUzy = iMo17129RSAaYb + 1;
        bArr[iMo17129RSAaYb] = b;
    }
}
