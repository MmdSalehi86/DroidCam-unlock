package com.dev47apps.obsdroidcam;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Ne, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0282Ne implements InterfaceC2087eUzyhKqkFVOX {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f17395VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final oBRSAaYbLdH f17396EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final InterfaceC1524zj f17397hKqkFVOX;

    public C0282Ne(InterfaceC1524zj interfaceC1524zj) {
        N.m18278jtfZsNJMlC(interfaceC1524zj, "sink");
        this.f17397hKqkFVOX = interfaceC1524zj;
        this.f17396EcrQTnpuWeUz = new oBRSAaYbLdH();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f17395VOXoBRSAa) {
            return;
        }
        if (this.f17396EcrQTnpuWeUz.size() > 0) {
            InterfaceC1524zj interfaceC1524zj = this.f17397hKqkFVOX;
            oBRSAaYbLdH obrsaaybldh = this.f17396EcrQTnpuWeUz;
            interfaceC1524zj.mo17002EcrQTnpuW(obrsaaybldh, obrsaaybldh.size());
        }
        th = null;
        try {
            this.f17397hKqkFVOX.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.f17395VOXoBRSAa = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    public InterfaceC2087eUzyhKqkFVOX emit() {
        if (this.f17395VOXoBRSAa) {
            throw new IllegalStateException("closed");
        }
        long size = this.f17396EcrQTnpuWeUz.size();
        if (size > 0) {
            this.f17397hKqkFVOX.mo17002EcrQTnpuW(this.f17396EcrQTnpuWeUz, size);
        }
        return this;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    public InterfaceC2087eUzyhKqkFVOX emitCompleteSegments() {
        if (this.f17395VOXoBRSAa) {
            throw new IllegalStateException("closed");
        }
        long jM24316RSAaYb = this.f17396EcrQTnpuWeUz.m24316RSAaYb();
        if (jM24316RSAaYb > 0) {
            this.f17397hKqkFVOX.mo17002EcrQTnpuW(this.f17396EcrQTnpuWeUz, jM24316RSAaYb);
        }
        return this;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX, com.dev47apps.obsdroidcam.InterfaceC1524zj, java.io.Flushable
    public void flush() {
        if (this.f17395VOXoBRSAa) {
            throw new IllegalStateException("closed");
        }
        if (this.f17396EcrQTnpuWeUz.size() > 0) {
            InterfaceC1524zj interfaceC1524zj = this.f17397hKqkFVOX;
            oBRSAaYbLdH obrsaaybldh = this.f17396EcrQTnpuWeUz;
            interfaceC1524zj.mo17002EcrQTnpuW(obrsaaybldh, obrsaaybldh.size());
        }
        this.f17397hKqkFVOX.flush();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    public oBRSAaYbLdH getBuffer() {
        return this.f17396EcrQTnpuWeUz;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f17395VOXoBRSAa;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj
    public C1482ym timeout() {
        return this.f17397hKqkFVOX.timeout();
    }

    public String toString() {
        return "buffer(" + this.f17397hKqkFVOX + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        N.m18278jtfZsNJMlC(byteBuffer, "source");
        if (this.f17395VOXoBRSAa) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f17396EcrQTnpuWeUz.write(byteBuffer);
        emitCompleteSegments();
        return iWrite;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    public InterfaceC2087eUzyhKqkFVOX writeByte(int i) {
        if (this.f17395VOXoBRSAa) {
            throw new IllegalStateException("closed");
        }
        this.f17396EcrQTnpuWeUz.writeByte(i);
        return emitCompleteSegments();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    public InterfaceC2087eUzyhKqkFVOX writeDecimalLong(long j) {
        if (this.f17395VOXoBRSAa) {
            throw new IllegalStateException("closed");
        }
        this.f17396EcrQTnpuWeUz.writeDecimalLong(j);
        return emitCompleteSegments();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    public InterfaceC2087eUzyhKqkFVOX writeHexadecimalUnsignedLong(long j) {
        if (this.f17395VOXoBRSAa) {
            throw new IllegalStateException("closed");
        }
        this.f17396EcrQTnpuWeUz.writeHexadecimalUnsignedLong(j);
        return emitCompleteSegments();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    public InterfaceC2087eUzyhKqkFVOX writeInt(int i) {
        if (this.f17395VOXoBRSAa) {
            throw new IllegalStateException("closed");
        }
        this.f17396EcrQTnpuWeUz.writeInt(i);
        return emitCompleteSegments();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    public InterfaceC2087eUzyhKqkFVOX writeShort(int i) {
        if (this.f17395VOXoBRSAa) {
            throw new IllegalStateException("closed");
        }
        this.f17396EcrQTnpuWeUz.writeShort(i);
        return emitCompleteSegments();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    public InterfaceC2087eUzyhKqkFVOX writeUtf8(String str) {
        N.m18278jtfZsNJMlC(str, "string");
        if (this.f17395VOXoBRSAa) {
            throw new IllegalStateException("closed");
        }
        this.f17396EcrQTnpuWeUz.writeUtf8(str);
        return emitCompleteSegments();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public long mo18305hKqkFVOXoB(Rj rj) {
        N.m18278jtfZsNJMlC(rj, "source");
        long j = 0;
        while (true) {
            long j2 = rj.read(this.f17396EcrQTnpuWeUz, 8192L);
            if (j2 == -1) {
                return j;
            }
            j += j2;
            emitCompleteSegments();
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj
    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ */
    public void mo17002EcrQTnpuW(oBRSAaYbLdH obrsaaybldh, long j) {
        N.m18278jtfZsNJMlC(obrsaaybldh, "source");
        if (this.f17395VOXoBRSAa) {
            throw new IllegalStateException("closed");
        }
        this.f17396EcrQTnpuWeUz.mo17002EcrQTnpuW(obrsaaybldh, j);
        emitCompleteSegments();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public InterfaceC2087eUzyhKqkFVOX mo18306eUzyhK(C0100 c0100) {
        N.m18278jtfZsNJMlC(c0100, "byteString");
        if (this.f17395VOXoBRSAa) {
            throw new IllegalStateException("closed");
        }
        this.f17396EcrQTnpuWeUz.mo18306eUzyhK(c0100);
        return emitCompleteSegments();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public InterfaceC2087eUzyhKqkFVOX m18307zyhKqkFVOX(int i) {
        if (this.f17395VOXoBRSAa) {
            throw new IllegalStateException("closed");
        }
        this.f17396EcrQTnpuWeUz.m24341oBRSAaYbLdHgwGPD(i);
        return emitCompleteSegments();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    public InterfaceC2087eUzyhKqkFVOX write(byte[] bArr) {
        N.m18278jtfZsNJMlC(bArr, "source");
        if (!this.f17395VOXoBRSAa) {
            this.f17396EcrQTnpuWeUz.write(bArr);
            return emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    public InterfaceC2087eUzyhKqkFVOX write(byte[] bArr, int i, int i2) {
        N.m18278jtfZsNJMlC(bArr, "source");
        if (!this.f17395VOXoBRSAa) {
            this.f17396EcrQTnpuWeUz.write(bArr, i, i2);
            return emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }
}
