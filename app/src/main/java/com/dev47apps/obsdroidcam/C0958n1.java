package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.n1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0958n1 implements S1 {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final C0958n1 f19582zyhKqkFVOX = new C0958n1();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final InterfaceC0213Eh f19581EcrQTnpuWeUzy = AbstractC0245Ih.m17694RSAaYb("kotlinx.serialization.json.JsonPrimitive", AbstractC0710hd.lCixm.f19123zyhKqkFVOX, new InterfaceC0213Eh[0], null, 8, null);

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public InterfaceC0213Eh getDescriptor() {
        return f19581EcrQTnpuWeUzy;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, AbstractC0823k1 abstractC0823k1) {
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        N.m18278jtfZsNJMlC(abstractC0823k1, "value");
        S0.m18737puWeUzyhK(interfaceC2499zyhKqkFVOX);
        if (abstractC0823k1 instanceof C0555e1) {
            interfaceC2499zyhKqkFVOX.mo17489lCixm(C0600f1.f18989zyhKqkFVOX, C0555e1.f18870VOXoBRSAa);
        } else {
            interfaceC2499zyhKqkFVOX.mo17489lCixm(C0422b1.f18450zyhKqkFVOX, (C0377a1) abstractC0823k1);
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC0823k1 deserialize(puWeUzyh puweuzyh) {
        N.m18278jtfZsNJMlC(puweuzyh, "decoder");
        N0 n0Mo17855RSAaYbLdHgwGP = S0.m18735RSAaYb(puweuzyh).mo17855RSAaYbLdHgwGP();
        if (n0Mo17855RSAaYbLdHgwGP instanceof AbstractC0823k1) {
            return (AbstractC0823k1) n0Mo17855RSAaYbLdHgwGP;
        }
        throw W0.m19258jtfZsNJMlC(-1, "Unexpected JSON element, expected JsonPrimitive, had " + AbstractC0399af.m19654EcrQTnpuWeUzy(n0Mo17855RSAaYbLdHgwGP.getClass()), n0Mo17855RSAaYbLdHgwGP.toString());
    }
}
