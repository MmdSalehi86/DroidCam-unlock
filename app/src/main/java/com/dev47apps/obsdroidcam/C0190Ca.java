package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Ca, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0190Ca implements S1 {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InterfaceC0213Eh f16625EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final S1 f16626zyhKqkFVOX;

    public C0190Ca(S1 s1) {
        N.m18278jtfZsNJMlC(s1, "serializer");
        this.f16626zyhKqkFVOX = s1;
        this.f16625EcrQTnpuWeUzy = new C0221Fh(s1.getDescriptor());
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public Object deserialize(puWeUzyh puweuzyh) {
        N.m18278jtfZsNJMlC(puweuzyh, "decoder");
        return puweuzyh.mo17367AaYbLdHgwGPDjtfZ() ? puweuzyh.mo17356qkFVOXoB(this.f16626zyhKqkFVOX) : puweuzyh.mo17359ixm();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && N.m18265EcrQTnpuWeUzy(AbstractC0399af.m19654EcrQTnpuWeUzy(C0190Ca.class), AbstractC0399af.m19654EcrQTnpuWeUzy(obj.getClass())) && N.m18265EcrQTnpuWeUzy(this.f16626zyhKqkFVOX, ((C0190Ca) obj).f16626zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public InterfaceC0213Eh getDescriptor() {
        return this.f16625EcrQTnpuWeUzy;
    }

    public int hashCode() {
        return this.f16626zyhKqkFVOX.hashCode();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Object obj) {
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        if (obj == null) {
            interfaceC2499zyhKqkFVOX.mo19998oBRSAaY();
        } else {
            interfaceC2499zyhKqkFVOX.mo22731DjtfZsNJMl();
            interfaceC2499zyhKqkFVOX.mo17489lCixm(this.f16626zyhKqkFVOX, obj);
        }
    }
}
