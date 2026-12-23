package com.dev47apps.obsdroidcam;

import java.io.Serializable;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ቼkᒭFㅶV㟄çᯒO㫠Õ㕷Ø㰯XᆌÞⲶö㜞Ò㣔äℕo㧵Bᥲí㖇ü㓵ÎႼÔ㟪ýឈRᣟSጠAᵙÑヶa㨫ê㧈ã㞅æ㦸Y㮳Ðထb㵏ÓⶲL, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public final class kFVOXoBRSAaYbL extends AbstractC0753ib implements Serializable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final AbstractC0753ib f20678EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final InterfaceC1631oBRSAaYbLdHgw f20679hKqkFVOX;

    public kFVOXoBRSAaYbL(InterfaceC1631oBRSAaYbLdHgw interfaceC1631oBRSAaYbLdHgw, AbstractC0753ib abstractC0753ib) {
        this.f20679hKqkFVOX = (InterfaceC1631oBRSAaYbLdHgw) AbstractC0342Vc.m19211fZsNJMl(interfaceC1631oBRSAaYbLdHgw);
        this.f20678EcrQTnpuWeUz = (AbstractC0753ib) AbstractC0342Vc.m19211fZsNJMl(abstractC0753ib);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0753ib, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f20678EcrQTnpuWeUz.compare(this.f20679hKqkFVOX.apply(obj), this.f20679hKqkFVOX.apply(obj2));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kFVOXoBRSAaYbL) {
            kFVOXoBRSAaYbL kfvoxobrsaaybl = (kFVOXoBRSAaYbL) obj;
            if (this.f20679hKqkFVOX.equals(kfvoxobrsaaybl.f20679hKqkFVOX) && this.f20678EcrQTnpuWeUz.equals(kfvoxobrsaaybl.f20678EcrQTnpuWeUz)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC0254Ka.m17896EcrQTnpuWeUzy(this.f20679hKqkFVOX, this.f20678EcrQTnpuWeUz);
    }

    public String toString() {
        return this.f20678EcrQTnpuWeUz + ".onResultOf(" + this.f20679hKqkFVOX + ")";
    }
}
