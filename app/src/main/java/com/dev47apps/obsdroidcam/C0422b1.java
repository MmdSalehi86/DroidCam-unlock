package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.b1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0422b1 implements S1 {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final C0422b1 f18450zyhKqkFVOX = new C0422b1();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final InterfaceC0213Eh f18449EcrQTnpuWeUzy = AbstractC0245Ih.m17696zyhKqkFVOX("kotlinx.serialization.json.JsonLiteral", AbstractC0710hd.lCixm.f19123zyhKqkFVOX);

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public InterfaceC0213Eh getDescriptor() {
        return f18449EcrQTnpuWeUzy;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, C0377a1 c0377a1) {
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        N.m18278jtfZsNJMlC(c0377a1, "value");
        S0.m18737puWeUzyhK(interfaceC2499zyhKqkFVOX);
        if (c0377a1.m19605RSAaYb()) {
            interfaceC2499zyhKqkFVOX.mo17478lCixm(c0377a1.mo19606ixm());
            return;
        }
        Long lM18401zyhKq = P0.m18401zyhKq(c0377a1);
        if (lM18401zyhKq != null) {
            interfaceC2499zyhKqkFVOX.mo17517jtfZsNJMlC(lM18401zyhKq.longValue());
            return;
        }
        Rn rnM20391puWeUzyhK = AbstractC0676go.m20391puWeUzyhK(c0377a1.mo19606ixm());
        if (rnM20391puWeUzyhK != null) {
            interfaceC2499zyhKqkFVOX.mo17507LdHgwGPDjtfZsNJM(vIEcrQTnpu.m22598lCixm(Rn.f17668EcrQTnpuWeUz).getDescriptor()).mo17517jtfZsNJMlC(rnM20391puWeUzyhK.m18728YbLdHgwGPDjtfZsN());
            return;
        }
        Double dM18398puWeUzyhK = P0.m18398puWeUzyhK(c0377a1);
        if (dM18398puWeUzyhK != null) {
            interfaceC2499zyhKqkFVOX.mo17512qkFVOXoBRSAaY(dM18398puWeUzyhK.doubleValue());
            return;
        }
        Boolean boolM18404oBRSAaY = P0.m18404oBRSAaY(c0377a1);
        if (boolM18404oBRSAaY != null) {
            interfaceC2499zyhKqkFVOX.mo17497qkFVOXoB(boolM18404oBRSAaY.booleanValue());
        } else {
            interfaceC2499zyhKqkFVOX.mo17478lCixm(c0377a1.mo19606ixm());
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0377a1 deserialize(puWeUzyh puweuzyh) {
        N.m18278jtfZsNJMlC(puweuzyh, "decoder");
        N0 n0Mo17855RSAaYbLdHgwGP = S0.m18735RSAaYb(puweuzyh).mo17855RSAaYbLdHgwGP();
        if (n0Mo17855RSAaYbLdHgwGP instanceof C0377a1) {
            return (C0377a1) n0Mo17855RSAaYbLdHgwGP;
        }
        throw W0.m19258jtfZsNJMlC(-1, "Unexpected JSON element, expected JsonLiteral, had " + AbstractC0399af.m19654EcrQTnpuWeUzy(n0Mo17855RSAaYbLdHgwGP.getClass()), n0Mo17855RSAaYbLdHgwGP.toString());
    }
}
