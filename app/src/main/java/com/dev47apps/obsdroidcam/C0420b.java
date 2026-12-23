package com.dev47apps.obsdroidcam;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0420b implements Rj {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f18445VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f18446RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Inflater f18447EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final AaYbLdHgwGP f18448hKqkFVOX;

    public C0420b(AaYbLdHgwGP aaYbLdHgwGP, Inflater inflater) {
        N.m18278jtfZsNJMlC(aaYbLdHgwGP, "source");
        N.m18278jtfZsNJMlC(inflater, "inflater");
        this.f18448hKqkFVOX = aaYbLdHgwGP;
        this.f18447EcrQTnpuWeUz = inflater;
    }

    @Override // com.dev47apps.obsdroidcam.Rj, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
        if (this.f18446RSAaY) {
            return;
        }
        this.f18447EcrQTnpuWeUz.end();
        this.f18446RSAaY = true;
        this.f18448hKqkFVOX.close();
    }

    @Override // com.dev47apps.obsdroidcam.Rj
    public long read(oBRSAaYbLdH obrsaaybldh, long j) throws IOException {
        N.m18278jtfZsNJMlC(obrsaaybldh, "sink");
        do {
            long jM19680zyhKqkFVOX = m19680zyhKqkFVOX(obrsaaybldh, j);
            if (jM19680zyhKqkFVOX > 0) {
                return jM19680zyhKqkFVOX;
            }
            if (this.f18447EcrQTnpuWeUz.finished() || this.f18447EcrQTnpuWeUz.needsDictionary()) {
                return -1L;
            }
        } while (!this.f18448hKqkFVOX.exhausted());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // com.dev47apps.obsdroidcam.Rj
    public C1482ym timeout() {
        return this.f18448hKqkFVOX.timeout();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m19678RSAaYb() {
        int i = this.f18445VOXoBRSAa;
        if (i == 0) {
            return;
        }
        int remaining = i - this.f18447EcrQTnpuWeUz.getRemaining();
        this.f18445VOXoBRSAa -= remaining;
        this.f18448hKqkFVOX.skip(remaining);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m19679ixm() {
        if (!this.f18447EcrQTnpuWeUz.needsInput()) {
            return false;
        }
        if (this.f18448hKqkFVOX.exhausted()) {
            return true;
        }
        C0758ih c0758ih = this.f18448hKqkFVOX.getBuffer().f22092hKqkFVOX;
        N.m18273ixm(c0758ih);
        int i = c0758ih.f19217ixm;
        int i2 = c0758ih.f19215EcrQTnpuWeUzy;
        int i3 = i - i2;
        this.f18445VOXoBRSAa = i3;
        this.f18447EcrQTnpuWeUz.setInput(c0758ih.f19218zyhKqkFVOX, i2, i3);
        return false;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long m19680zyhKqkFVOX(oBRSAaYbLdH obrsaaybldh, long j) throws IOException {
        N.m18278jtfZsNJMlC(obrsaaybldh, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (this.f18446RSAaY) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return 0L;
        }
        try {
            C0758ih c0758ihM24318x30d4d93a = obrsaaybldh.m24318x30d4d93a(1);
            int iMin = (int) Math.min(j, 8192 - c0758ihM24318x30d4d93a.f19217ixm);
            m19679ixm();
            int iInflate = this.f18447EcrQTnpuWeUz.inflate(c0758ihM24318x30d4d93a.f19218zyhKqkFVOX, c0758ihM24318x30d4d93a.f19217ixm, iMin);
            m19678RSAaYb();
            if (iInflate > 0) {
                c0758ihM24318x30d4d93a.f19217ixm += iInflate;
                long j2 = iInflate;
                obrsaaybldh.m24312vIEcrQTnpuWeU(obrsaaybldh.size() + j2);
                return j2;
            }
            if (c0758ihM24318x30d4d93a.f19215EcrQTnpuWeUzy == c0758ihM24318x30d4d93a.f19217ixm) {
                obrsaaybldh.f22092hKqkFVOX = c0758ihM24318x30d4d93a.m20471EcrQTnpuWeUzy();
                C0892lh.m20699EcrQTnpuWeUzy(c0758ihM24318x30d4d93a);
            }
            return 0L;
        } catch (DataFormatException e) {
            throw new IOException(e);
        }
    }
}
