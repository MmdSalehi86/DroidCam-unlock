package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.qm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1122qm {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Object[] f19911EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f19912RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final InterfaceC0719hm[] f19913ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceC2263LdHgwGPDjt f19914zyhKqkFVOX;

    public C1122qm(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, int i) {
        this.f19914zyhKqkFVOX = interfaceC2263LdHgwGPDjt;
        this.f19911EcrQTnpuWeUzy = new Object[i];
        this.f19913ixm = new InterfaceC0719hm[i];
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m21270EcrQTnpuWeUzy(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) {
        int length = this.f19913ixm.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            InterfaceC0719hm interfaceC0719hm = this.f19913ixm[length];
            N.m18273ixm(interfaceC0719hm);
            interfaceC0719hm.m20435OXoBRS(interfaceC2263LdHgwGPDjt, this.f19911EcrQTnpuWeUzy[length]);
            if (i < 0) {
                return;
            } else {
                length = i;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m21271zyhKqkFVOX(InterfaceC0719hm interfaceC0719hm, Object obj) {
        Object[] objArr = this.f19911EcrQTnpuWeUzy;
        int i = this.f19912RSAaYb;
        objArr[i] = obj;
        InterfaceC0719hm[] interfaceC0719hmArr = this.f19913ixm;
        this.f19912RSAaYb = i + 1;
        N.m18267RSAaYb(interfaceC0719hm, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        interfaceC0719hmArr[i] = interfaceC0719hm;
    }
}
