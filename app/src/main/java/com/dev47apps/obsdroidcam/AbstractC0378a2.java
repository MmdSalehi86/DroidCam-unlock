package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.a2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0378a2 implements S1 {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final S1 f18382EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final S1 f18383zyhKqkFVOX;

    public /* synthetic */ AbstractC0378a2(S1 s1, S1 s2, AbstractC2384x95afd76d abstractC2384x95afd76d) {
        this(s1, s2);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public Object deserialize(puWeUzyh puweuzyh) {
        N.m18278jtfZsNJMlC(puweuzyh, "decoder");
        InterfaceC1660Cixm interfaceC1660CixmMo21333EcrQTnpuWeUzy = puweuzyh.mo21333EcrQTnpuWeUzy(getDescriptor());
        if (interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17360EcrQTnpuWeUz()) {
            return mo17771ixm(InterfaceC1660Cixm.zyhKqkFVOX.m22789ixm(interfaceC1660CixmMo21333EcrQTnpuWeUzy, getDescriptor(), 0, this.f18383zyhKqkFVOX, null, 8, null), InterfaceC1660Cixm.zyhKqkFVOX.m22789ixm(interfaceC1660CixmMo21333EcrQTnpuWeUzy, getDescriptor(), 1, this.f18382EcrQTnpuWeUzy, null, 8, null));
        }
        Object objM22789ixm = AbstractC1348vn.f20186zyhKqkFVOX;
        Object objM22789ixm2 = AbstractC1348vn.f20186zyhKqkFVOX;
        while (true) {
            int iMo17986DjtfZsNJMl = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17986DjtfZsNJMl(getDescriptor());
            if (iMo17986DjtfZsNJMl == -1) {
                interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo21336ixm(getDescriptor());
                if (objM22789ixm == AbstractC1348vn.f20186zyhKqkFVOX) {
                    throw new C0301Ph("Element 'key' is missing");
                }
                if (objM22789ixm2 != AbstractC1348vn.f20186zyhKqkFVOX) {
                    return mo17771ixm(objM22789ixm, objM22789ixm2);
                }
                throw new C0301Ph("Element 'value' is missing");
            }
            if (iMo17986DjtfZsNJMl == 0) {
                objM22789ixm = InterfaceC1660Cixm.zyhKqkFVOX.m22789ixm(interfaceC1660CixmMo21333EcrQTnpuWeUzy, getDescriptor(), 0, this.f18383zyhKqkFVOX, null, 8, null);
            } else {
                if (iMo17986DjtfZsNJMl != 1) {
                    throw new C0301Ph("Invalid index: " + iMo17986DjtfZsNJMl);
                }
                objM22789ixm2 = InterfaceC1660Cixm.zyhKqkFVOX.m22789ixm(interfaceC1660CixmMo21333EcrQTnpuWeUzy, getDescriptor(), 1, this.f18382EcrQTnpuWeUzy, null, 8, null);
            }
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Object obj) {
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy = interfaceC2499zyhKqkFVOX.mo21535EcrQTnpuWeUzy(getDescriptor());
        interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy.mo17500ixm(getDescriptor(), 0, this.f18383zyhKqkFVOX, mo17772zyhKqkFVOX(obj));
        interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy.mo17500ixm(getDescriptor(), 1, this.f18382EcrQTnpuWeUzy, mo17769EcrQTnpuWeUzy(obj));
        interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy.mo17501ixm(getDescriptor());
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public abstract Object mo17769EcrQTnpuWeUzy(Object obj);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public abstract Object mo17771ixm(Object obj, Object obj2);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public abstract Object mo17772zyhKqkFVOX(Object obj);

    public AbstractC0378a2(S1 s1, S1 s2) {
        this.f18383zyhKqkFVOX = s1;
        this.f18382EcrQTnpuWeUzy = s2;
    }
}
