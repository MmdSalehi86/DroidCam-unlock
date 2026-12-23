package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᇨß㟛vჭI㧪óᣴÊᤔÜウÆ㴳ª㲶ºᨩEᎥcᰜr㐁îᖝQ㓓ø㸱TይnẤÌḾpㆮu㦴WṗõᩀeᔩUⵢÈㄇÉなÚ㺕zኆû, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class vIEcrQTnpuWeUz extends Exception {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Throwable f20622hKqkFVOX;

    public vIEcrQTnpuWeUz(Throwable th, AbstractC2035oBRSAaYbLdH abstractC2035oBRSAaYbLdH, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) {
        super("Coroutine dispatcher " + abstractC2035oBRSAaYbLdH + " threw an exception, context = " + interfaceC2263LdHgwGPDjt, th);
        this.f20622hKqkFVOX = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f20622hKqkFVOX;
    }
}
