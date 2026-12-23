package com.dev47apps.obsdroidcam;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㛻FᨡVỞç㑿O㴟ÕᄦØ㰗XᅝÞ㡴öᄙÒ㘝äⳝo㼷B㿂í㱖üヺÎᙧÔ㫞ý㽤RⁱS㠮AⴝÑᩔa㔃ê㝟ã, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2196FVOXoBRSAa extends AbstractC2044x8b7ac713 {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f22866VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final InterfaceC1907DjtfZs f22867EcrQTnpuWeUz;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2196FVOXoBRSAa(InterfaceC1524zj interfaceC1524zj, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        super(interfaceC1524zj);
        N.m18278jtfZsNJMlC(interfaceC1524zj, "delegate");
        N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "onException");
        this.f22867EcrQTnpuWeUz = interfaceC1907DjtfZs;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2044x8b7ac713, com.dev47apps.obsdroidcam.InterfaceC1524zj, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f22866VOXoBRSAa) {
            return;
        }
        try {
            super.close();
        } catch (IOException e) {
            this.f22866VOXoBRSAa = true;
            this.f22867EcrQTnpuWeUz.invoke(e);
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2044x8b7ac713, com.dev47apps.obsdroidcam.InterfaceC1524zj, java.io.Flushable
    public void flush() {
        if (this.f22866VOXoBRSAa) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.f22866VOXoBRSAa = true;
            this.f22867EcrQTnpuWeUz.invoke(e);
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2044x8b7ac713, com.dev47apps.obsdroidcam.InterfaceC1524zj
    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ */
    public void mo17002EcrQTnpuW(oBRSAaYbLdH obrsaaybldh, long j) throws EOFException {
        N.m18278jtfZsNJMlC(obrsaaybldh, "source");
        if (this.f22866VOXoBRSAa) {
            obrsaaybldh.skip(j);
            return;
        }
        try {
            super.mo17002EcrQTnpuW(obrsaaybldh, j);
        } catch (IOException e) {
            this.f22866VOXoBRSAa = true;
            this.f22867EcrQTnpuWeUz.invoke(e);
        }
    }
}
