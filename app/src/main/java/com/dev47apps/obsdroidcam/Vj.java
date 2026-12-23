package com.dev47apps.obsdroidcam;

/* JADX INFO: loaded from: classes3.dex */
public final class Vj implements vIEcrQTn, XoBRSAaYbLdHgwGPD {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final InterfaceC2263LdHgwGPDjt f18054EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final vIEcrQTn f18055hKqkFVOX;

    public Vj(vIEcrQTn viecrqtn, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) {
        this.f18055hKqkFVOX = viecrqtn;
        this.f18054EcrQTnpuWeUz = interfaceC2263LdHgwGPDjt;
    }

    @Override // com.dev47apps.obsdroidcam.XoBRSAaYbLdHgwGPD
    public XoBRSAaYbLdHgwGPD getCallerFrame() {
        vIEcrQTn viecrqtn = this.f18055hKqkFVOX;
        if (viecrqtn instanceof XoBRSAaYbLdHgwGPD) {
            return (XoBRSAaYbLdHgwGPD) viecrqtn;
        }
        return null;
    }

    @Override // com.dev47apps.obsdroidcam.vIEcrQTn
    public InterfaceC2263LdHgwGPDjt getContext() {
        return this.f18054EcrQTnpuWeUz;
    }

    @Override // com.dev47apps.obsdroidcam.vIEcrQTn
    public void resumeWith(Object obj) {
        this.f18055hKqkFVOX.resumeWith(obj);
    }
}
