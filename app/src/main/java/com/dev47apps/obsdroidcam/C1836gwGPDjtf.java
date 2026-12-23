package com.dev47apps.obsdroidcam;

import java.util.Arrays;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᶄì㳷gᶚw㻖á㡖GᳫPᇢD㪊jㆤÇ㕒t㧖â㫨ÛቤfẁÁⱬà, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1836gwGPDjtf extends AbstractC0575ed {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f21657EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean[] f21658zyhKqkFVOX;

    public C1836gwGPDjtf(boolean[] zArr) {
        N.m18278jtfZsNJMlC(zArr, "bufferWithData");
        this.f21658zyhKqkFVOX = zArr;
        this.f21657EcrQTnpuWeUzy = zArr.length;
        mo17128EcrQTnpuWeUzy(10);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo17128EcrQTnpuWeUzy(int i) {
        boolean[] zArr = this.f21658zyhKqkFVOX;
        if (zArr.length < i) {
            boolean[] zArrCopyOf = Arrays.copyOf(zArr, AbstractC0218Fe.m17451EcrQTnpuWeUzy(i, zArr.length * 2));
            N.m18281oBRSAaY(zArrCopyOf, "copyOf(this, newSize)");
            this.f21658zyhKqkFVOX = zArrCopyOf;
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public int mo17129RSAaYb() {
        return this.f21657EcrQTnpuWeUzy;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean[] mo17130zyhKqkFVOX() {
        boolean[] zArrCopyOf = Arrays.copyOf(this.f21658zyhKqkFVOX, mo17129RSAaYb());
        N.m18281oBRSAaY(zArrCopyOf, "copyOf(this, newSize)");
        return zArrCopyOf;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m23777oBRSAaY(boolean z) {
        AbstractC0575ed.m20158ixm(this, 0, 1, null);
        boolean[] zArr = this.f21658zyhKqkFVOX;
        int iMo17129RSAaYb = mo17129RSAaYb();
        this.f21657EcrQTnpuWeUzy = iMo17129RSAaYb + 1;
        zArr[iMo17129RSAaYb] = z;
    }
}
