package com.dev47apps.obsdroidcam;

import java.io.EOFException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㞧ûጅy㠉Å㰵ÃㄒÄ㩄ï㱯Ý㠁hᠶôᘠKᒕÏጋÂ㵾qቦÍᗅkㆼFᗫVⵯçᾰOゾÕᖋØㄥX㸛Þ㕮öᮝÒ㫲äᲈo㨂Bᏽí, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2222yhKqkFVOXoB implements InterfaceC1524zj {
    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj
    public C1482ym timeout() {
        return C1482ym.f20367oBRSAaY;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj
    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ */
    public void mo17002EcrQTnpuW(oBRSAaYbLdH obrsaaybldh, long j) throws EOFException {
        N.m18278jtfZsNJMlC(obrsaaybldh, "source");
        obrsaaybldh.skip(j);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj, java.io.Flushable
    public void flush() {
    }
}
