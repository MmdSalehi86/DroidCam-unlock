package com.dev47apps.obsdroidcam;

import java.util.Set;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.gn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0675gn implements InterfaceC0630fn {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final AbstractC0585en f19073EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final InterfaceC0808jn f19074ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Set f19075zyhKqkFVOX;

    public C0675gn(Set set, AbstractC0585en abstractC0585en, InterfaceC0808jn interfaceC0808jn) {
        this.f19075zyhKqkFVOX = set;
        this.f19073EcrQTnpuWeUzy = abstractC0585en;
        this.f19074ixm = interfaceC0808jn;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0630fn
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public InterfaceC0496cn mo20308zyhKqkFVOX(String str, Class cls, C1944fZsNJMlCixm c1944fZsNJMlCixm, Xm xm) {
        if (this.f19075zyhKqkFVOX.contains(c1944fZsNJMlCixm)) {
            return new C0764in(this.f19073EcrQTnpuWeUzy, str, c1944fZsNJMlCixm, xm, this.f19074ixm);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", c1944fZsNJMlCixm, this.f19075zyhKqkFVOX));
    }
}
