package com.dev47apps.obsdroidcam;

import androidx.media3.extractor.flv.ME.GTuSOo;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㟸ºỤE㯗cろr㜸îᐦQᯡø㿍TᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Äⴘï㩹Ý㫹h㡓ôᒋK, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2242EcrQTnpuWeUzyhK implements InterfaceC1524zj {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final C2080x1c244d86 f22996VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f22997RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Deflater f22998EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final CRC32 f22999LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final C0282Ne f23000hKqkFVOX;

    public C2242EcrQTnpuWeUzyhK(InterfaceC1524zj interfaceC1524zj) {
        N.m18278jtfZsNJMlC(interfaceC1524zj, "sink");
        C0282Ne c0282Ne = new C0282Ne(interfaceC1524zj);
        this.f23000hKqkFVOX = c0282Ne;
        Deflater deflater = new Deflater(-1, true);
        this.f22998EcrQTnpuWeUz = deflater;
        this.f22996VOXoBRSAa = new C2080x1c244d86(c0282Ne, deflater);
        this.f22999LdHgwGPDjtfZsNJM = new CRC32();
        oBRSAaYbLdH obrsaaybldh = c0282Ne.f17396EcrQTnpuWeUz;
        obrsaaybldh.writeShort(8075);
        obrsaaybldh.writeByte(8);
        obrsaaybldh.writeByte(0);
        obrsaaybldh.writeInt(0);
        obrsaaybldh.writeByte(0);
        obrsaaybldh.writeByte(0);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f22997RSAaY) {
            return;
        }
        this.f22996VOXoBRSAa.m24703ixm();
        m25380ixm();
        th = null;
        try {
            this.f22998EcrQTnpuWeUz.end();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        try {
            this.f23000hKqkFVOX.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f22997RSAaY = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj, java.io.Flushable
    public void flush() throws IOException {
        this.f22996VOXoBRSAa.flush();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj
    public C1482ym timeout() {
        return this.f23000hKqkFVOX.timeout();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m25380ixm() {
        this.f23000hKqkFVOX.m18307zyhKqkFVOX((int) this.f22999LdHgwGPDjtfZsNJM.getValue());
        this.f23000hKqkFVOX.m18307zyhKqkFVOX((int) this.f22998EcrQTnpuWeUz.getBytesRead());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m25381zyhKqkFVOX(oBRSAaYbLdH obrsaaybldh, long j) {
        C0758ih c0758ih = obrsaaybldh.f22092hKqkFVOX;
        N.m18273ixm(c0758ih);
        while (j > 0) {
            int iMin = (int) Math.min(j, c0758ih.f19217ixm - c0758ih.f19215EcrQTnpuWeUzy);
            this.f22999LdHgwGPDjtfZsNJM.update(c0758ih.f19218zyhKqkFVOX, c0758ih.f19215EcrQTnpuWeUzy, iMin);
            j -= (long) iMin;
            c0758ih = c0758ih.f19219jtfZsNJMlC;
            N.m18273ixm(c0758ih);
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj
    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ */
    public void mo17002EcrQTnpuW(oBRSAaYbLdH obrsaaybldh, long j) throws IOException {
        N.m18278jtfZsNJMlC(obrsaaybldh, "source");
        if (j < 0) {
            throw new IllegalArgumentException((GTuSOo.nmLdwLKYd + j).toString());
        }
        if (j == 0) {
            return;
        }
        m25381zyhKqkFVOX(obrsaaybldh, j);
        this.f22996VOXoBRSAa.mo17002EcrQTnpuW(obrsaaybldh, j);
    }
}
