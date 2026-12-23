package com.dev47apps.obsdroidcam;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class O3 extends AbstractC0575ed {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f17427EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public long[] f17428zyhKqkFVOX;

    public O3(long[] jArr) {
        N.m18278jtfZsNJMlC(jArr, "bufferWithData");
        this.f17428zyhKqkFVOX = jArr;
        this.f17427EcrQTnpuWeUzy = jArr.length;
        mo17128EcrQTnpuWeUzy(10);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo17128EcrQTnpuWeUzy(int i) {
        long[] jArr = this.f17428zyhKqkFVOX;
        if (jArr.length < i) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, AbstractC0218Fe.m17451EcrQTnpuWeUzy(i, jArr.length * 2));
            N.m18281oBRSAaY(jArrCopyOf, "copyOf(this, newSize)");
            this.f17428zyhKqkFVOX = jArrCopyOf;
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public int mo17129RSAaYb() {
        return this.f17427EcrQTnpuWeUzy;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public long[] mo17130zyhKqkFVOX() {
        long[] jArrCopyOf = Arrays.copyOf(this.f17428zyhKqkFVOX, mo17129RSAaYb());
        N.m18281oBRSAaY(jArrCopyOf, "copyOf(this, newSize)");
        return jArrCopyOf;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m18345oBRSAaY(long j) {
        AbstractC0575ed.m20158ixm(this, 0, 1, null);
        long[] jArr = this.f17428zyhKqkFVOX;
        int iMo17129RSAaYb = mo17129RSAaYb();
        this.f17427EcrQTnpuWeUzy = iMo17129RSAaYb + 1;
        jArr[iMo17129RSAaYb] = j;
    }
}
