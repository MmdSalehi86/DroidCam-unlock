package com.dev47apps.obsdroidcam;

import java.util.Arrays;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᇺNㄛJᕰÀ㸩ðለM㝶é㭨úᯉl㪻þህù㒔òᧈÿ㒰C㟜µ㠕ñᜃå㡡iゞxᢑm㜻Ë〤ë㼄ᇽ㟯㩰㴹㨦㭒Ⱂᗟ㥄ᙟ㬃Ἧ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1563NJMlCixm extends AbstractC0575ed {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f20637EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public char[] f20638zyhKqkFVOX;

    public C1563NJMlCixm(char[] cArr) {
        N.m18278jtfZsNJMlC(cArr, "bufferWithData");
        this.f20638zyhKqkFVOX = cArr;
        this.f20637EcrQTnpuWeUzy = cArr.length;
        mo17128EcrQTnpuWeUzy(10);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo17128EcrQTnpuWeUzy(int i) {
        char[] cArr = this.f20638zyhKqkFVOX;
        if (cArr.length < i) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, AbstractC0218Fe.m17451EcrQTnpuWeUzy(i, cArr.length * 2));
            N.m18281oBRSAaY(cArrCopyOf, "copyOf(this, newSize)");
            this.f20638zyhKqkFVOX = cArrCopyOf;
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public int mo17129RSAaYb() {
        return this.f20637EcrQTnpuWeUzy;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0575ed
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public char[] mo17130zyhKqkFVOX() {
        char[] cArrCopyOf = Arrays.copyOf(this.f20638zyhKqkFVOX, mo17129RSAaYb());
        N.m18281oBRSAaY(cArrCopyOf, "copyOf(this, newSize)");
        return cArrCopyOf;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m22302oBRSAaY(char c) {
        AbstractC0575ed.m20158ixm(this, 0, 1, null);
        char[] cArr = this.f20638zyhKqkFVOX;
        int iMo17129RSAaYb = mo17129RSAaYb();
        this.f20637EcrQTnpuWeUzy = iMo17129RSAaYb + 1;
        cArr[iMo17129RSAaYb] = c;
    }
}
