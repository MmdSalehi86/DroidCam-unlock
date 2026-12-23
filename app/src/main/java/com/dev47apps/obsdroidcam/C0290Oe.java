package com.dev47apps.obsdroidcam;

import androidx.emoji2.fD.IlwauBJaofeFM;
import com.inmobi.ads.listeners.MDga.pMSxj;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Oe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0290Oe implements AaYbLdHgwGP {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f17446VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final oBRSAaYbLdH f17447EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Rj f17448hKqkFVOX;

    public C0290Oe(Rj rj) {
        N.m18278jtfZsNJMlC(rj, "source");
        this.f17448hKqkFVOX = rj;
        this.f17447EcrQTnpuWeUz = new oBRSAaYbLdH();
    }

    @Override // com.dev47apps.obsdroidcam.Rj, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() throws EOFException {
        if (this.f17446VOXoBRSAa) {
            return;
        }
        this.f17446VOXoBRSAa = true;
        this.f17448hKqkFVOX.close();
        this.f17447EcrQTnpuWeUz.m24333zyhKqkFVOX();
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public boolean exhausted() {
        if (this.f17446VOXoBRSAa) {
            throw new IllegalStateException("closed");
        }
        return this.f17447EcrQTnpuWeUz.exhausted() && this.f17448hKqkFVOX.read(this.f17447EcrQTnpuWeUz, 8192L) == -1;
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public oBRSAaYbLdH getBuffer() {
        return this.f17447EcrQTnpuWeUz;
    }

    public long indexOf(byte b) {
        return indexOf(b, 0L, Long.MAX_VALUE);
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public InputStream inputStream() {
        return new zyhKqkFVOX();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f17446VOXoBRSAa;
    }

    @Override // com.dev47apps.obsdroidcam.Rj
    public long read(oBRSAaYbLdH obrsaaybldh, long j) {
        N.m18278jtfZsNJMlC(obrsaaybldh, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (this.f17446VOXoBRSAa) {
            throw new IllegalStateException("closed");
        }
        if (this.f17447EcrQTnpuWeUz.size() == 0 && this.f17448hKqkFVOX.read(this.f17447EcrQTnpuWeUz, 8192L) == -1) {
            return -1L;
        }
        return this.f17447EcrQTnpuWeUz.read(obrsaaybldh, Math.min(j, this.f17447EcrQTnpuWeUz.size()));
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public byte readByte() throws EOFException {
        require(1L);
        return this.f17447EcrQTnpuWeUz.readByte();
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public byte[] readByteArray() {
        this.f17447EcrQTnpuWeUz.mo18305hKqkFVOXoB(this.f17448hKqkFVOX);
        return this.f17447EcrQTnpuWeUz.readByteArray();
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public C0100 readByteString() {
        this.f17447EcrQTnpuWeUz.mo18305hKqkFVOXoB(this.f17448hKqkFVOX);
        return this.f17447EcrQTnpuWeUz.readByteString();
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public long readDecimalLong() throws EOFException {
        require(1L);
        long j = 0;
        while (true) {
            long j2 = j + 1;
            if (!request(j2)) {
                break;
            }
            byte bM24319xb13f1487 = this.f17447EcrQTnpuWeUz.m24319xb13f1487(j);
            if ((bM24319xb13f1487 < 48 || bM24319xb13f1487 > 57) && !(j == 0 && bM24319xb13f1487 == 45)) {
                if (j != 0) {
                    break;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Expected a digit or '-' but was 0x");
                String string = Integer.toString(bM24319xb13f1487, AbstractC2380oBRS.m25701zyhKqkFVOX(16));
                N.m18281oBRSAaY(string, "toString(...)");
                sb.append(string);
                throw new NumberFormatException(sb.toString());
            }
            j = j2;
        }
        return this.f17447EcrQTnpuWeUz.readDecimalLong();
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public long readHexadecimalUnsignedLong() throws EOFException {
        require(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!request(i2)) {
                break;
            }
            byte bM24319xb13f1487 = this.f17447EcrQTnpuWeUz.m24319xb13f1487(i);
            if ((bM24319xb13f1487 < 48 || bM24319xb13f1487 > 57) && ((bM24319xb13f1487 < 97 || bM24319xb13f1487 > 102) && (bM24319xb13f1487 < 65 || bM24319xb13f1487 > 70))) {
                if (i != 0) {
                    break;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Expected leading [0-9a-fA-F] character but was 0x");
                String string = Integer.toString(bM24319xb13f1487, AbstractC2380oBRS.m25701zyhKqkFVOX(16));
                N.m18281oBRSAaY(string, "toString(...)");
                sb.append(string);
                throw new NumberFormatException(sb.toString());
            }
            i = i2;
        }
        return this.f17447EcrQTnpuWeUz.readHexadecimalUnsignedLong();
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public int readInt() throws EOFException {
        require(4L);
        return this.f17447EcrQTnpuWeUz.readInt();
    }

    public int readIntLe() throws EOFException {
        require(4L);
        return this.f17447EcrQTnpuWeUz.readIntLe();
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public short readShort() throws EOFException {
        require(2L);
        return this.f17447EcrQTnpuWeUz.readShort();
    }

    public short readShortLe() throws EOFException {
        require(2L);
        return this.f17447EcrQTnpuWeUz.readShortLe();
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public String readString(Charset charset) {
        N.m18278jtfZsNJMlC(charset, "charset");
        this.f17447EcrQTnpuWeUz.mo18305hKqkFVOXoB(this.f17448hKqkFVOX);
        return this.f17447EcrQTnpuWeUz.readString(charset);
    }

    public String readUtf8(long j) throws EOFException {
        require(j);
        return this.f17447EcrQTnpuWeUz.readUtf8(j);
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public String readUtf8Line() {
        long jIndexOf = indexOf((byte) 10);
        if (jIndexOf != -1) {
            return EcrQTnpuWeUzy.m22064EcrQTnpuWeUzy(this.f17447EcrQTnpuWeUz, jIndexOf);
        }
        if (this.f17447EcrQTnpuWeUz.size() != 0) {
            return readUtf8(this.f17447EcrQTnpuWeUz.size());
        }
        return null;
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public String readUtf8LineStrict() {
        return readUtf8LineStrict(Long.MAX_VALUE);
    }

    public boolean request(long j) {
        if (j < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (this.f17446VOXoBRSAa) {
            throw new IllegalStateException("closed");
        }
        while (this.f17447EcrQTnpuWeUz.size() < j) {
            if (this.f17448hKqkFVOX.read(this.f17447EcrQTnpuWeUz, 8192L) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public void require(long j) throws EOFException {
        if (!request(j)) {
            throw new EOFException();
        }
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public void skip(long j) throws EOFException {
        if (this.f17446VOXoBRSAa) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            if (this.f17447EcrQTnpuWeUz.size() == 0 && this.f17448hKqkFVOX.read(this.f17447EcrQTnpuWeUz, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.f17447EcrQTnpuWeUz.size());
            this.f17447EcrQTnpuWeUz.skip(jMin);
            j -= jMin;
        }
    }

    @Override // com.dev47apps.obsdroidcam.Rj
    public C1482ym timeout() {
        return this.f17448hKqkFVOX.timeout();
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int mo18354RSAaYbLdHgwGP(C0708hb c0708hb) throws EOFException {
        N.m18278jtfZsNJMlC(c0708hb, "options");
        if (this.f17446VOXoBRSAa) {
            throw new IllegalStateException("closed");
        }
        do {
            int iM22066ixm = EcrQTnpuWeUzy.m22066ixm(this.f17447EcrQTnpuWeUz, c0708hb, true);
            if (iM22066ixm != -2) {
                if (iM22066ixm == -1) {
                    return -1;
                }
                this.f17447EcrQTnpuWeUz.skip(c0708hb.m20414qkFVOXoB()[iM22066ixm].m25763EcrQTnpuWeUz());
                return iM22066ixm;
            }
        } while (this.f17448hKqkFVOX.read(this.f17447EcrQTnpuWeUz, 8192L) != -1);
        return -1;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean m18355zyhKqkFVOX(long j, C0100 c0100, int i, int i2) {
        N.m18278jtfZsNJMlC(c0100, "bytes");
        if (this.f17446VOXoBRSAa) {
            throw new IllegalStateException("closed");
        }
        if (j < 0 || i < 0 || i2 < 0 || c0100.m25763EcrQTnpuWeUz() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            long j2 = ((long) i3) + j;
            if (!request(1 + j2) || this.f17447EcrQTnpuWeUz.m24319xb13f1487(j2) != c0100.m25757fZsNJMl(i + i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public boolean mo18356AaYbLdHgwGPDjtfZ(long j, C0100 c0100) {
        N.m18278jtfZsNJMlC(c0100, "bytes");
        return m18355zyhKqkFVOX(j, c0100, 0, c0100.m25763EcrQTnpuWeUz());
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public long mo18357VOXoBRSAaYb(InterfaceC1524zj interfaceC1524zj) {
        N.m18278jtfZsNJMlC(interfaceC1524zj, "sink");
        long j = 0;
        while (this.f17448hKqkFVOX.read(this.f17447EcrQTnpuWeUz, 8192L) != -1) {
            long jM24316RSAaYb = this.f17447EcrQTnpuWeUz.m24316RSAaYb();
            if (jM24316RSAaYb > 0) {
                j += jM24316RSAaYb;
                interfaceC1524zj.mo17002EcrQTnpuW(this.f17447EcrQTnpuWeUz, jM24316RSAaYb);
            }
        }
        if (this.f17447EcrQTnpuWeUz.size() <= 0) {
            return j;
        }
        long size = j + this.f17447EcrQTnpuWeUz.size();
        oBRSAaYbLdH obrsaaybldh = this.f17447EcrQTnpuWeUz;
        interfaceC1524zj.mo17002EcrQTnpuW(obrsaaybldh, obrsaaybldh.size());
        return size;
    }

    public long indexOf(byte b, long j, long j2) {
        if (this.f17446VOXoBRSAa) {
            throw new IllegalStateException("closed");
        }
        if (0 > j || j > j2) {
            throw new IllegalArgumentException(("fromIndex=" + j + " toIndex=" + j2).toString());
        }
        long jMax = j;
        while (jMax < j2) {
            byte b2 = b;
            long j3 = j2;
            long jIndexOf = this.f17447EcrQTnpuWeUz.indexOf(b2, jMax, j3);
            if (jIndexOf != -1) {
                return jIndexOf;
            }
            long size = this.f17447EcrQTnpuWeUz.size();
            if (size >= j3 || this.f17448hKqkFVOX.read(this.f17447EcrQTnpuWeUz, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, size);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public String readUtf8LineStrict(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j).toString());
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jIndexOf = indexOf((byte) 10, 0L, j2);
        if (jIndexOf != -1) {
            return EcrQTnpuWeUzy.m22064EcrQTnpuWeUzy(this.f17447EcrQTnpuWeUz, jIndexOf);
        }
        if (j2 < Long.MAX_VALUE && request(j2) && this.f17447EcrQTnpuWeUz.m24319xb13f1487(j2 - 1) == 13 && request(j2 + 1) && this.f17447EcrQTnpuWeUz.m24319xb13f1487(j2) == 10) {
            return EcrQTnpuWeUzy.m22064EcrQTnpuWeUzy(this.f17447EcrQTnpuWeUz, j2);
        }
        oBRSAaYbLdH obrsaaybldh = new oBRSAaYbLdH();
        oBRSAaYbLdH obrsaaybldh2 = this.f17447EcrQTnpuWeUz;
        obrsaaybldh2.m24324VOXoBRSAa(obrsaaybldh, 0L, Math.min(32, obrsaaybldh2.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f17447EcrQTnpuWeUz.size(), j) + " content=" + obrsaaybldh.readByteString().mo20800zyhKqkFVOX() + (char) 8230);
    }

    public String toString() {
        return IlwauBJaofeFM.hCcySfrqArYYr + this.f17448hKqkFVOX + ')';
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public byte[] readByteArray(long j) throws EOFException {
        require(j);
        return this.f17447EcrQTnpuWeUz.readByteArray(j);
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public C0100 readByteString(long j) throws EOFException {
        require(j);
        return this.f17447EcrQTnpuWeUz.readByteString(j);
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Oe$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX extends InputStream {
        public zyhKqkFVOX() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            C0290Oe c0290Oe = C0290Oe.this;
            if (c0290Oe.f17446VOXoBRSAa) {
                throw new IOException("closed");
            }
            return (int) Math.min(c0290Oe.f17447EcrQTnpuWeUz.size(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws EOFException {
            C0290Oe.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            C0290Oe c0290Oe = C0290Oe.this;
            if (c0290Oe.f17446VOXoBRSAa) {
                throw new IOException("closed");
            }
            if (c0290Oe.f17447EcrQTnpuWeUz.size() == 0) {
                C0290Oe c0290Oe2 = C0290Oe.this;
                if (c0290Oe2.f17448hKqkFVOX.read(c0290Oe2.f17447EcrQTnpuWeUz, 8192L) == -1) {
                    return -1;
                }
            }
            return C0290Oe.this.f17447EcrQTnpuWeUz.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }

        public String toString() {
            return C0290Oe.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            N.m18278jtfZsNJMlC(bArr, "data");
            if (!C0290Oe.this.f17446VOXoBRSAa) {
                AbstractC2416oBRSAaY.m25733EcrQTnpuWeUzy(bArr.length, i, i2);
                if (C0290Oe.this.f17447EcrQTnpuWeUz.size() == 0) {
                    C0290Oe c0290Oe = C0290Oe.this;
                    if (c0290Oe.f17448hKqkFVOX.read(c0290Oe.f17447EcrQTnpuWeUz, 8192L) == -1) {
                        return -1;
                    }
                }
                return C0290Oe.this.f17447EcrQTnpuWeUz.read(bArr, i, i2);
            }
            throw new IOException("closed");
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        N.m18278jtfZsNJMlC(byteBuffer, pMSxj.NJXxSPXlfRr);
        if (this.f17447EcrQTnpuWeUz.size() == 0 && this.f17448hKqkFVOX.read(this.f17447EcrQTnpuWeUz, 8192L) == -1) {
            return -1;
        }
        return this.f17447EcrQTnpuWeUz.read(byteBuffer);
    }
}
