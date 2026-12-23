package com.dev47apps.obsdroidcam;

import java.io.Serializable;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.jl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0806jl implements InterfaceC1049p2, Serializable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Object f19302VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public volatile Object f19303EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public gwGPDjtfZ f19304hKqkFVOX;

    public C0806jl(gwGPDjtfZ gwgpdjtfz, Object obj) {
        N.m18278jtfZsNJMlC(gwgpdjtfz, "initializer");
        this.f19304hKqkFVOX = gwgpdjtfz;
        this.f19303EcrQTnpuWeUz = Wn.f18118zyhKqkFVOX;
        this.f19302VOXoBRSAa = obj == null ? this : obj;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1049p2
    public Object getValue() {
        Object objInvoke;
        Object obj = this.f19303EcrQTnpuWeUz;
        Wn wn = Wn.f18118zyhKqkFVOX;
        if (obj != wn) {
            return obj;
        }
        synchronized (this.f19302VOXoBRSAa) {
            objInvoke = this.f19303EcrQTnpuWeUz;
            if (objInvoke == wn) {
                gwGPDjtfZ gwgpdjtfz = this.f19304hKqkFVOX;
                N.m18273ixm(gwgpdjtfz);
                objInvoke = gwgpdjtfz.invoke();
                this.f19303EcrQTnpuWeUz = objInvoke;
                this.f19304hKqkFVOX = null;
            }
        }
        return objInvoke;
    }

    public String toString() {
        return m20598zyhKqkFVOX() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean m20598zyhKqkFVOX() {
        return this.f19303EcrQTnpuWeUz != Wn.f18118zyhKqkFVOX;
    }

    public /* synthetic */ C0806jl(gwGPDjtfZ gwgpdjtfz, Object obj, int i, AbstractC2384x95afd76d abstractC2384x95afd76d) {
        this(gwgpdjtfz, (i & 2) != 0 ? null : obj);
    }
}
