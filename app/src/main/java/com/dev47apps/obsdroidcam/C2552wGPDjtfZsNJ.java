package com.dev47apps.obsdroidcam;

import com.inmobi.ads.listeners.MDga.pMSxj;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㻪wጛáểGᴰPⳤD㘺j㿖ÇᮛtᇯâㆯÛ㣚fᑁÁⅲàᩆZᦹèᤍÙᴆs㐃NიJ㥅Àᛲð, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2552wGPDjtfZsNJ implements Rj {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Inflater f23544VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final C0420b f23545RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final C0290Oe f23546EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final CRC32 f23547LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public byte f23548hKqkFVOX;

    @Override // com.dev47apps.obsdroidcam.Rj, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
        this.f23545RSAaY.close();
    }

    @Override // com.dev47apps.obsdroidcam.Rj
    public long read(oBRSAaYbLdH obrsaaybldh, long j) throws IOException {
        C2552wGPDjtfZsNJ c2552wGPDjtfZsNJ;
        N.m18278jtfZsNJMlC(obrsaaybldh, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (j == 0) {
            return 0L;
        }
        if (this.f23548hKqkFVOX == 0) {
            m26006ixm();
            this.f23548hKqkFVOX = (byte) 1;
        }
        if (this.f23548hKqkFVOX == 1) {
            long size = obrsaaybldh.size();
            long j2 = this.f23545RSAaY.read(obrsaaybldh, j);
            if (j2 != -1) {
                m26008oBRSAaY(obrsaaybldh, size, j2);
                return j2;
            }
            c2552wGPDjtfZsNJ = this;
            c2552wGPDjtfZsNJ.f23548hKqkFVOX = (byte) 2;
        } else {
            c2552wGPDjtfZsNJ = this;
        }
        if (c2552wGPDjtfZsNJ.f23548hKqkFVOX == 2) {
            m26005RSAaYb();
            c2552wGPDjtfZsNJ.f23548hKqkFVOX = (byte) 3;
            if (!c2552wGPDjtfZsNJ.f23546EcrQTnpuWeUz.exhausted()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // com.dev47apps.obsdroidcam.Rj
    public C1482ym timeout() {
        return this.f23546EcrQTnpuWeUz.timeout();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m26005RSAaYb() throws IOException {
        m26007zyhKqkFVOX("CRC", this.f23546EcrQTnpuWeUz.readIntLe(), (int) this.f23547LdHgwGPDjtfZsNJM.getValue());
        m26007zyhKqkFVOX("ISIZE", this.f23546EcrQTnpuWeUz.readIntLe(), (int) this.f23544VOXoBRSAa.getBytesWritten());
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m26006ixm() throws IOException {
        this.f23546EcrQTnpuWeUz.require(10L);
        byte bM24319xb13f1487 = this.f23546EcrQTnpuWeUz.f17447EcrQTnpuWeUz.m24319xb13f1487(3L);
        boolean z = ((bM24319xb13f1487 >> 1) & 1) == 1;
        if (z) {
            m26008oBRSAaY(this.f23546EcrQTnpuWeUz.f17447EcrQTnpuWeUz, 0L, 10L);
        }
        m26007zyhKqkFVOX("ID1ID2", 8075, this.f23546EcrQTnpuWeUz.readShort());
        this.f23546EcrQTnpuWeUz.skip(8L);
        if (((bM24319xb13f1487 >> 2) & 1) == 1) {
            this.f23546EcrQTnpuWeUz.require(2L);
            if (z) {
                m26008oBRSAaY(this.f23546EcrQTnpuWeUz.f17447EcrQTnpuWeUz, 0L, 2L);
            }
            long shortLe = this.f23546EcrQTnpuWeUz.f17447EcrQTnpuWeUz.readShortLe() & 65535;
            this.f23546EcrQTnpuWeUz.require(shortLe);
            if (z) {
                m26008oBRSAaY(this.f23546EcrQTnpuWeUz.f17447EcrQTnpuWeUz, 0L, shortLe);
            }
            this.f23546EcrQTnpuWeUz.skip(shortLe);
        }
        if (((bM24319xb13f1487 >> 3) & 1) == 1) {
            long jIndexOf = this.f23546EcrQTnpuWeUz.indexOf((byte) 0);
            if (jIndexOf == -1) {
                throw new EOFException();
            }
            if (z) {
                m26008oBRSAaY(this.f23546EcrQTnpuWeUz.f17447EcrQTnpuWeUz, 0L, jIndexOf + 1);
            }
            this.f23546EcrQTnpuWeUz.skip(jIndexOf + 1);
        }
        if (((bM24319xb13f1487 >> 4) & 1) == 1) {
            long jIndexOf2 = this.f23546EcrQTnpuWeUz.indexOf((byte) 0);
            if (jIndexOf2 == -1) {
                throw new EOFException();
            }
            if (z) {
                m26008oBRSAaY(this.f23546EcrQTnpuWeUz.f17447EcrQTnpuWeUz, 0L, jIndexOf2 + 1);
            }
            this.f23546EcrQTnpuWeUz.skip(jIndexOf2 + 1);
        }
        if (z) {
            m26007zyhKqkFVOX("FHCRC", this.f23546EcrQTnpuWeUz.readShortLe(), (short) this.f23547LdHgwGPDjtfZsNJM.getValue());
            this.f23547LdHgwGPDjtfZsNJM.reset();
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m26007zyhKqkFVOX(String str, int i, int i2) throws IOException {
        if (i2 == i) {
            return;
        }
        String str2 = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i)}, 3));
        N.m18281oBRSAaY(str2, "format(...)");
        throw new IOException(str2);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m26008oBRSAaY(oBRSAaYbLdH obrsaaybldh, long j, long j2) {
        C0758ih c0758ih = obrsaaybldh.f22092hKqkFVOX;
        N.m18273ixm(c0758ih);
        while (true) {
            int i = c0758ih.f19217ixm;
            int i2 = c0758ih.f19215EcrQTnpuWeUzy;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            c0758ih = c0758ih.f19219jtfZsNJMlC;
            N.m18273ixm(c0758ih);
        }
        while (j2 > 0) {
            int i3 = (int) (((long) c0758ih.f19215EcrQTnpuWeUzy) + j);
            int iMin = (int) Math.min(c0758ih.f19217ixm - i3, j2);
            this.f23547LdHgwGPDjtfZsNJM.update(c0758ih.f19218zyhKqkFVOX, i3, iMin);
            j2 -= (long) iMin;
            c0758ih = c0758ih.f19219jtfZsNJMlC;
            N.m18273ixm(c0758ih);
            j = 0;
        }
    }

    public C2552wGPDjtfZsNJ(Rj rj) {
        N.m18278jtfZsNJMlC(rj, pMSxj.qHILahFuD);
        C0290Oe c0290Oe = new C0290Oe(rj);
        this.f23546EcrQTnpuWeUz = c0290Oe;
        Inflater inflater = new Inflater(true);
        this.f23544VOXoBRSAa = inflater;
        this.f23545RSAaY = new C0420b(c0290Oe, inflater);
        this.f23547LdHgwGPDjtfZsNJM = new CRC32();
    }
}
