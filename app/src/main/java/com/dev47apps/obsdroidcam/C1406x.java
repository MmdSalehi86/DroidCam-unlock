package com.dev47apps.obsdroidcam;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1406x extends AbstractC1271u {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f20261VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f20262RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f20263EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f20264hKqkFVOX;

    public C1406x(int i, int i2, int i3) {
        this.f20264hKqkFVOX = i3;
        this.f20263EcrQTnpuWeUz = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.f20261VOXoBRSAa = z;
        this.f20262RSAaY = z ? i : i2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f20261VOXoBRSAa;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1271u
    public int nextInt() {
        int i = this.f20262RSAaY;
        if (i != this.f20263EcrQTnpuWeUz) {
            this.f20262RSAaY = this.f20264hKqkFVOX + i;
            return i;
        }
        if (!this.f20261VOXoBRSAa) {
            throw new NoSuchElementException();
        }
        this.f20261VOXoBRSAa = false;
        return i;
    }
}
