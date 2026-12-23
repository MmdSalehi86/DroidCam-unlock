package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Te, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0330Te extends AbstractC0195Cf {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final AaYbLdHgwGP f17812VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final long f17813EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f17814hKqkFVOX;

    public C0330Te(String str, long j, AaYbLdHgwGP aaYbLdHgwGP) {
        N.m18278jtfZsNJMlC(aaYbLdHgwGP, "source");
        this.f17814hKqkFVOX = str;
        this.f17813EcrQTnpuWeUz = j;
        this.f17812VOXoBRSAa = aaYbLdHgwGP;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0195Cf
    public long contentLength() {
        return this.f17813EcrQTnpuWeUz;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0195Cf
    public X7 contentType() {
        String str = this.f17814hKqkFVOX;
        if (str == null) {
            return null;
        }
        return X7.f18142oBRSAaY.m19335EcrQTnpuWeUzy(str);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0195Cf
    public AaYbLdHgwGP source() {
        return this.f17812VOXoBRSAa;
    }
}
