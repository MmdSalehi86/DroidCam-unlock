package com.dev47apps.obsdroidcam;

import com.iab.omid.library.inmobi.processor.kw.xBrkh;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0866l implements Rj {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final C1482ym f19382EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final InputStream f19383hKqkFVOX;

    public C0866l(InputStream inputStream, C1482ym c1482ym) {
        N.m18278jtfZsNJMlC(inputStream, "input");
        N.m18278jtfZsNJMlC(c1482ym, "timeout");
        this.f19383hKqkFVOX = inputStream;
        this.f19382EcrQTnpuWeUz = c1482ym;
    }

    @Override // com.dev47apps.obsdroidcam.Rj, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() throws IOException {
        this.f19383hKqkFVOX.close();
    }

    @Override // com.dev47apps.obsdroidcam.Rj
    public long read(oBRSAaYbLdH obrsaaybldh, long j) throws IOException {
        N.m18278jtfZsNJMlC(obrsaaybldh, "sink");
        if (j == 0) {
            return 0L;
        }
        if (j < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        try {
            this.f19382EcrQTnpuWeUz.mo21973jtfZsNJMlC();
            C0758ih c0758ihM24318x30d4d93a = obrsaaybldh.m24318x30d4d93a(1);
            int i = this.f19383hKqkFVOX.read(c0758ihM24318x30d4d93a.f19218zyhKqkFVOX, c0758ihM24318x30d4d93a.f19217ixm, (int) Math.min(j, 8192 - c0758ihM24318x30d4d93a.f19217ixm));
            if (i != -1) {
                c0758ihM24318x30d4d93a.f19217ixm += i;
                long j2 = i;
                obrsaaybldh.m24312vIEcrQTnpuWeU(obrsaaybldh.size() + j2);
                return j2;
            }
            if (c0758ihM24318x30d4d93a.f19215EcrQTnpuWeUzy != c0758ihM24318x30d4d93a.f19217ixm) {
                return -1L;
            }
            obrsaaybldh.f22092hKqkFVOX = c0758ihM24318x30d4d93a.m20471EcrQTnpuWeUzy();
            C0892lh.m20699EcrQTnpuWeUzy(c0758ihM24318x30d4d93a);
            return -1L;
        } catch (AssertionError e) {
            if (AbstractC0340Va.m19205oBRSAaY(e)) {
                throw new IOException(e);
            }
            throw e;
        }
    }

    @Override // com.dev47apps.obsdroidcam.Rj
    public C1482ym timeout() {
        return this.f19382EcrQTnpuWeUz;
    }

    public String toString() {
        return xBrkh.rlgoWyZk + this.f19383hKqkFVOX + ')';
    }
}
