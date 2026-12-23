package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.hs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0725hs {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final EnumC0680gs m20438EcrQTnpuWeUzy(A0 a0, InterfaceC0213Eh interfaceC0213Eh) {
        N.m18278jtfZsNJMlC(a0, "<this>");
        N.m18278jtfZsNJMlC(interfaceC0213Eh, "desc");
        AbstractC0261Kh abstractC0261KhMo17159oBRSAaY = interfaceC0213Eh.mo17159oBRSAaY();
        if (abstractC0261KhMo17159oBRSAaY instanceof AbstractC1517zc) {
            return EnumC0680gs.POLY_OBJ;
        }
        if (N.m18265EcrQTnpuWeUzy(abstractC0261KhMo17159oBRSAaY, Tk.EcrQTnpuWeUzy.f17819zyhKqkFVOX)) {
            return EnumC0680gs.LIST;
        }
        if (!N.m18265EcrQTnpuWeUzy(abstractC0261KhMo17159oBRSAaY, Tk.ixm.f17821zyhKqkFVOX)) {
            return EnumC0680gs.OBJ;
        }
        InterfaceC0213Eh interfaceC0213EhM20439zyhKqkFVOX = m20439zyhKqkFVOX(interfaceC0213Eh.mo17153lCixm(0), a0.mo16915zyhKqkFVOX());
        AbstractC0261Kh abstractC0261KhMo17159oBRSAaY2 = interfaceC0213EhM20439zyhKqkFVOX.mo17159oBRSAaY();
        if ((abstractC0261KhMo17159oBRSAaY2 instanceof AbstractC0710hd) || N.m18265EcrQTnpuWeUzy(abstractC0261KhMo17159oBRSAaY2, AbstractC0261Kh.EcrQTnpuWeUzy.f17170zyhKqkFVOX)) {
            return EnumC0680gs.MAP;
        }
        if (a0.m16917oBRSAaY().m17387EcrQTnpuWeUzy()) {
            return EnumC0680gs.LIST;
        }
        throw W0.m19251RSAaYb(interfaceC0213EhM20439zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final InterfaceC0213Eh m20439zyhKqkFVOX(InterfaceC0213Eh interfaceC0213Eh, Vh vh) {
        InterfaceC0213Eh interfaceC0213EhM20439zyhKqkFVOX;
        N.m18278jtfZsNJMlC(interfaceC0213Eh, "<this>");
        N.m18278jtfZsNJMlC(vh, "module");
        if (!N.m18265EcrQTnpuWeUzy(interfaceC0213Eh.mo17159oBRSAaY(), AbstractC0261Kh.zyhKqkFVOX.f17171zyhKqkFVOX)) {
            return interfaceC0213Eh.isInline() ? m20439zyhKqkFVOX(interfaceC0213Eh.mo17153lCixm(0), vh) : interfaceC0213Eh;
        }
        InterfaceC0213Eh interfaceC0213EhM22574EcrQTnpuWeUzy = AbstractC1585uWeUzyhK.m22574EcrQTnpuWeUzy(vh, interfaceC0213Eh);
        return (interfaceC0213EhM22574EcrQTnpuWeUzy == null || (interfaceC0213EhM20439zyhKqkFVOX = m20439zyhKqkFVOX(interfaceC0213EhM22574EcrQTnpuWeUzy, vh)) == null) ? interfaceC0213Eh : interfaceC0213EhM20439zyhKqkFVOX;
    }
}
