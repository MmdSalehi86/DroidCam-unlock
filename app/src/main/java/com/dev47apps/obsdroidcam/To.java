package com.dev47apps.obsdroidcam;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class To implements InterfaceC1049p2, Serializable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Object f17826EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public gwGPDjtfZ f17827hKqkFVOX;

    public To(gwGPDjtfZ gwgpdjtfz) {
        N.m18278jtfZsNJMlC(gwgpdjtfz, "initializer");
        this.f17827hKqkFVOX = gwgpdjtfz;
        this.f17826EcrQTnpuWeUz = Wn.f18118zyhKqkFVOX;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1049p2
    public Object getValue() {
        if (this.f17826EcrQTnpuWeUz == Wn.f18118zyhKqkFVOX) {
            gwGPDjtfZ gwgpdjtfz = this.f17827hKqkFVOX;
            N.m18273ixm(gwgpdjtfz);
            this.f17826EcrQTnpuWeUz = gwgpdjtfz.invoke();
            this.f17827hKqkFVOX = null;
        }
        return this.f17826EcrQTnpuWeUz;
    }

    public String toString() {
        return m18921zyhKqkFVOX() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean m18921zyhKqkFVOX() {
        return this.f17826EcrQTnpuWeUz != Wn.f18118zyhKqkFVOX;
    }
}
