package com.dev47apps.obsdroidcam;

import androidx.fragment.app.zb.TmKfQlOa;
import java.io.IOException;
import java.util.zip.Deflater;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㑷È㽽ÉㅼÚ㦫z㗶ûᢀyቔÅሙÃ㱺Äⲙï㨄Ýᆪh㥈ô㮩KᙤÏᨶÂᎀqᚻÍẴk㬗FᣏV㸌çᆇOᏺÕⁿØḼX㠚Þ㼖öᔽÒ㜽äᦠoፖBᲤí, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2080x1c244d86 implements InterfaceC1524zj {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f22473VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Deflater f22474EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final InterfaceC2087eUzyhKqkFVOX f22475hKqkFVOX;

    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f22473VOXoBRSAa) {
            return;
        }
        m24703ixm();
        th = null;
        try {
            this.f22474EcrQTnpuWeUz.end();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        try {
            this.f22475hKqkFVOX.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f22473VOXoBRSAa = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj, java.io.Flushable
    public void flush() throws IOException {
        m24704zyhKqkFVOX(true);
        this.f22475hKqkFVOX.flush();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj
    public C1482ym timeout() {
        return this.f22475hKqkFVOX.timeout();
    }

    public String toString() {
        return "DeflaterSink(" + this.f22475hKqkFVOX + ')';
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj
    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ */
    public void mo17002EcrQTnpuW(oBRSAaYbLdH obrsaaybldh, long j) throws IOException {
        N.m18278jtfZsNJMlC(obrsaaybldh, "source");
        AbstractC2416oBRSAaY.m25733EcrQTnpuWeUzy(obrsaaybldh.size(), 0L, j);
        while (j > 0) {
            C0758ih c0758ih = obrsaaybldh.f22092hKqkFVOX;
            N.m18273ixm(c0758ih);
            int iMin = (int) Math.min(j, c0758ih.f19217ixm - c0758ih.f19215EcrQTnpuWeUzy);
            this.f22474EcrQTnpuWeUz.setInput(c0758ih.f19218zyhKqkFVOX, c0758ih.f19215EcrQTnpuWeUzy, iMin);
            m24704zyhKqkFVOX(false);
            long j2 = iMin;
            obrsaaybldh.m24312vIEcrQTnpuWeU(obrsaaybldh.size() - j2);
            int i = c0758ih.f19215EcrQTnpuWeUzy + iMin;
            c0758ih.f19215EcrQTnpuWeUzy = i;
            if (i == c0758ih.f19217ixm) {
                obrsaaybldh.f22092hKqkFVOX = c0758ih.m20471EcrQTnpuWeUzy();
                C0892lh.m20699EcrQTnpuWeUzy(c0758ih);
            }
            j -= j2;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m24703ixm() throws IOException {
        this.f22474EcrQTnpuWeUz.finish();
        m24704zyhKqkFVOX(false);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m24704zyhKqkFVOX(boolean z) throws IOException {
        C0758ih c0758ihM24318x30d4d93a;
        int iDeflate;
        oBRSAaYbLdH buffer = this.f22475hKqkFVOX.getBuffer();
        while (true) {
            c0758ihM24318x30d4d93a = buffer.m24318x30d4d93a(1);
            if (z) {
                try {
                    Deflater deflater = this.f22474EcrQTnpuWeUz;
                    byte[] bArr = c0758ihM24318x30d4d93a.f19218zyhKqkFVOX;
                    int i = c0758ihM24318x30d4d93a.f19217ixm;
                    iDeflate = deflater.deflate(bArr, i, 8192 - i, 2);
                } catch (NullPointerException e) {
                    throw new IOException("Deflater already closed", e);
                }
            } else {
                Deflater deflater2 = this.f22474EcrQTnpuWeUz;
                byte[] bArr2 = c0758ihM24318x30d4d93a.f19218zyhKqkFVOX;
                int i2 = c0758ihM24318x30d4d93a.f19217ixm;
                iDeflate = deflater2.deflate(bArr2, i2, 8192 - i2);
            }
            if (iDeflate > 0) {
                c0758ihM24318x30d4d93a.f19217ixm += iDeflate;
                buffer.m24312vIEcrQTnpuWeU(buffer.size() + ((long) iDeflate));
                this.f22475hKqkFVOX.emitCompleteSegments();
            } else if (this.f22474EcrQTnpuWeUz.needsInput()) {
                break;
            }
        }
        if (c0758ihM24318x30d4d93a.f19215EcrQTnpuWeUzy == c0758ihM24318x30d4d93a.f19217ixm) {
            buffer.f22092hKqkFVOX = c0758ihM24318x30d4d93a.m20471EcrQTnpuWeUzy();
            C0892lh.m20699EcrQTnpuWeUzy(c0758ihM24318x30d4d93a);
        }
    }

    public C2080x1c244d86(InterfaceC2087eUzyhKqkFVOX interfaceC2087eUzyhKqkFVOX, Deflater deflater) {
        N.m18278jtfZsNJMlC(interfaceC2087eUzyhKqkFVOX, TmKfQlOa.iEOfqTYKmhTjry);
        N.m18278jtfZsNJMlC(deflater, "deflater");
        this.f22475hKqkFVOX = interfaceC2087eUzyhKqkFVOX;
        this.f22474EcrQTnpuWeUz = deflater;
    }
}
