package com.dev47apps.obsdroidcam;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Bb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0183Bb implements InterfaceC1524zj {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final C1482ym f16536EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final OutputStream f16537hKqkFVOX;

    public C0183Bb(OutputStream outputStream, C1482ym c1482ym) {
        N.m18278jtfZsNJMlC(outputStream, "out");
        N.m18278jtfZsNJMlC(c1482ym, "timeout");
        this.f16537hKqkFVOX = outputStream;
        this.f16536EcrQTnpuWeUz = c1482ym;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f16537hKqkFVOX.close();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj, java.io.Flushable
    public void flush() throws IOException {
        this.f16537hKqkFVOX.flush();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj
    public C1482ym timeout() {
        return this.f16536EcrQTnpuWeUz;
    }

    public String toString() {
        return "sink(" + this.f16537hKqkFVOX + ')';
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj
    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public void mo17002EcrQTnpuW(oBRSAaYbLdH obrsaaybldh, long j) throws IOException {
        N.m18278jtfZsNJMlC(obrsaaybldh, "source");
        AbstractC2416oBRSAaY.m25733EcrQTnpuWeUzy(obrsaaybldh.size(), 0L, j);
        while (j > 0) {
            this.f16536EcrQTnpuWeUz.mo21973jtfZsNJMlC();
            C0758ih c0758ih = obrsaaybldh.f22092hKqkFVOX;
            N.m18273ixm(c0758ih);
            int iMin = (int) Math.min(j, c0758ih.f19217ixm - c0758ih.f19215EcrQTnpuWeUzy);
            this.f16537hKqkFVOX.write(c0758ih.f19218zyhKqkFVOX, c0758ih.f19215EcrQTnpuWeUzy, iMin);
            c0758ih.f19215EcrQTnpuWeUzy += iMin;
            long j2 = iMin;
            j -= j2;
            obrsaaybldh.m24312vIEcrQTnpuWeU(obrsaaybldh.size() - j2);
            if (c0758ih.f19215EcrQTnpuWeUzy == c0758ih.f19217ixm) {
                obrsaaybldh.f22092hKqkFVOX = c0758ih.m20471EcrQTnpuWeUzy();
                C0892lh.m20699EcrQTnpuWeUzy(c0758ih);
            }
        }
    }
}
