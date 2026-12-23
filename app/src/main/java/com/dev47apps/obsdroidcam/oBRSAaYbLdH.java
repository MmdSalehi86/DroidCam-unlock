package com.dev47apps.obsdroidcam;

import androidx.emoji2.fD.IlwauBJaofeFM;
import com.applovin.shadow.okhttp3.internal.connection.RealConnection;
import com.applovin.shadow.okio.internal.Buffer;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ⲞÒⴌäⱘo㯎B㮟í㠊ü㠢ÎㅻÔ㟡ýᎾRᮃS㡙A㚷Ñ㟉aᦍêㆢãṬæ㯈YጤÐㄌb㾔ÓᄣL㽦d㲮H㙹ì, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class oBRSAaYbLdH implements AaYbLdHgwGP, InterfaceC2087eUzyhKqkFVOX, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public long f22091EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public C0758ih f22092hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ⲞÒⴌäⱘo㯎B㮟í㠊ü㠢ÎㅻÔ㟡ýᎾRᮃS㡙A㚷Ñ㟉aᦍêㆢãṬæ㯈YጤÐㄌb㾔ÓᄣL㽦d㲮H㙹ì$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public static final class ixm extends OutputStream {
        public ixm() {
        }

        public String toString() {
            return oBRSAaYbLdH.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            oBRSAaYbLdH.this.writeByte(i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            N.m18278jtfZsNJMlC(bArr, "data");
            oBRSAaYbLdH.this.write(bArr, i, i2);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ⲞÒⴌäⱘo㯎B㮟í㠊ü㠢ÎㅻÔ㟡ýᎾRᮃS㡙A㚷Ñ㟉aᦍêㆢãṬæ㯈YጤÐㄌb㾔ÓᄣL㽦d㲮H㙹ì$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX implements Closeable {

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public byte[] f22096RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public C0758ih f22097EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public oBRSAaYbLdH f22100hKqkFVOX;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public long f22095VOXoBRSAa = -1;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public int f22098LdHgwGPDjtfZsNJM = -1;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public int f22099jtfZsNJMlC = -1;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f22100hKqkFVOX == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.f22100hKqkFVOX = null;
            m24343zyhKqkFVOX(null);
            this.f22095VOXoBRSAa = -1L;
            this.f22096RSAaY = null;
            this.f22098LdHgwGPDjtfZsNJM = -1;
            this.f22099jtfZsNJMlC = -1;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final void m24343zyhKqkFVOX(C0758ih c0758ih) {
            this.f22097EcrQTnpuWeUz = c0758ih;
        }
    }

    @Override // com.dev47apps.obsdroidcam.Rj, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oBRSAaYbLdH)) {
            return false;
        }
        oBRSAaYbLdH obrsaaybldh = (oBRSAaYbLdH) obj;
        if (size() != obrsaaybldh.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        C0758ih c0758ih = this.f22092hKqkFVOX;
        N.m18273ixm(c0758ih);
        C0758ih c0758ih2 = obrsaaybldh.f22092hKqkFVOX;
        N.m18273ixm(c0758ih2);
        int i = c0758ih.f19215EcrQTnpuWeUzy;
        int i2 = c0758ih2.f19215EcrQTnpuWeUzy;
        long j = 0;
        while (j < size()) {
            long jMin = Math.min(c0758ih.f19217ixm - i, c0758ih2.f19217ixm - i2);
            long j2 = 0;
            while (j2 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (c0758ih.f19218zyhKqkFVOX[i] != c0758ih2.f19218zyhKqkFVOX[i2]) {
                    return false;
                }
                j2++;
                i = i3;
                i2 = i4;
            }
            if (i == c0758ih.f19217ixm) {
                c0758ih = c0758ih.f19219jtfZsNJMlC;
                N.m18273ixm(c0758ih);
                i = c0758ih.f19215EcrQTnpuWeUzy;
            }
            if (i2 == c0758ih2.f19217ixm) {
                c0758ih2 = c0758ih2.f19219jtfZsNJMlC;
                N.m18273ixm(c0758ih2);
                i2 = c0758ih2.f19215EcrQTnpuWeUzy;
            }
            j += jMin;
        }
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public boolean exhausted() {
        return this.f22091EcrQTnpuWeUz == 0;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX, com.dev47apps.obsdroidcam.InterfaceC1524zj, java.io.Flushable
    public void flush() {
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public oBRSAaYbLdH getBuffer() {
        return this;
    }

    public int hashCode() {
        C0758ih c0758ih = this.f22092hKqkFVOX;
        if (c0758ih == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = c0758ih.f19217ixm;
            for (int i3 = c0758ih.f19215EcrQTnpuWeUzy; i3 < i2; i3++) {
                i = (i * 31) + c0758ih.f19218zyhKqkFVOX[i3];
            }
            c0758ih = c0758ih.f19219jtfZsNJMlC;
            N.m18273ixm(c0758ih);
        } while (c0758ih != this.f22092hKqkFVOX);
        return i;
    }

    public long indexOf(byte b) {
        return indexOf(b, 0L, Long.MAX_VALUE);
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public InputStream inputStream() {
        return new EcrQTnpuWeUzy();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public OutputStream outputStream() {
        return new ixm();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        N.m18278jtfZsNJMlC(byteBuffer, "sink");
        C0758ih c0758ih = this.f22092hKqkFVOX;
        if (c0758ih == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), c0758ih.f19217ixm - c0758ih.f19215EcrQTnpuWeUzy);
        byteBuffer.put(c0758ih.f19218zyhKqkFVOX, c0758ih.f19215EcrQTnpuWeUzy, iMin);
        int i = c0758ih.f19215EcrQTnpuWeUzy + iMin;
        c0758ih.f19215EcrQTnpuWeUzy = i;
        this.f22091EcrQTnpuWeUz -= (long) iMin;
        if (i == c0758ih.f19217ixm) {
            this.f22092hKqkFVOX = c0758ih.m20471EcrQTnpuWeUzy();
            C0892lh.m20699EcrQTnpuWeUzy(c0758ih);
        }
        return iMin;
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public byte readByte() throws EOFException {
        if (size() == 0) {
            throw new EOFException();
        }
        C0758ih c0758ih = this.f22092hKqkFVOX;
        N.m18273ixm(c0758ih);
        int i = c0758ih.f19215EcrQTnpuWeUzy;
        int i2 = c0758ih.f19217ixm;
        int i3 = i + 1;
        byte b = c0758ih.f19218zyhKqkFVOX[i];
        m24312vIEcrQTnpuWeU(size() - 1);
        if (i3 != i2) {
            c0758ih.f19215EcrQTnpuWeUzy = i3;
            return b;
        }
        this.f22092hKqkFVOX = c0758ih.m20471EcrQTnpuWeUzy();
        C0892lh.m20699EcrQTnpuWeUzy(c0758ih);
        return b;
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public byte[] readByteArray() {
        return readByteArray(size());
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public C0100 readByteString() {
        return readByteString(size());
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public long readDecimalLong() throws EOFException {
        long j;
        byte b;
        long j2 = 0;
        if (size() == 0) {
            throw new EOFException();
        }
        int i = 0;
        boolean z = false;
        long j3 = 0;
        long j4 = -7;
        boolean z2 = false;
        loop0: while (true) {
            C0758ih c0758ih = this.f22092hKqkFVOX;
            N.m18273ixm(c0758ih);
            byte[] bArr = c0758ih.f19218zyhKqkFVOX;
            int i2 = c0758ih.f19215EcrQTnpuWeUzy;
            int i3 = c0758ih.f19217ixm;
            while (true) {
                if (i2 >= i3) {
                    j = j2;
                    break;
                }
                b = bArr[i2];
                if (b >= 48 && b <= 57) {
                    int i4 = 48 - b;
                    if (j3 < Buffer.OVERFLOW_ZONE) {
                        break loop0;
                    }
                    j = j2;
                    if (j3 == Buffer.OVERFLOW_ZONE && i4 < j4) {
                        break loop0;
                    }
                    j3 = (j3 * 10) + ((long) i4);
                } else {
                    j = j2;
                    if (b != 45 || i != 0) {
                        z2 = true;
                        break;
                    }
                    j4--;
                    z = true;
                }
                i2++;
                i++;
                j2 = j;
            }
            if (i2 == i3) {
                this.f22092hKqkFVOX = c0758ih.m20471EcrQTnpuWeUzy();
                C0892lh.m20699EcrQTnpuWeUzy(c0758ih);
            } else {
                c0758ih.f19215EcrQTnpuWeUzy = i2;
            }
            if (z2 || this.f22092hKqkFVOX == null) {
                m24312vIEcrQTnpuWeU(size() - ((long) i));
                if (i >= (z ? 2 : 1)) {
                    return z ? j3 : -j3;
                }
                if (size() == j) {
                    throw new EOFException();
                }
                throw new NumberFormatException((z ? "Expected a digit" : "Expected a digit or '-'") + " but was 0x" + AbstractC2416oBRSAaY.m25737puWeUzyhK(m24319xb13f1487(j)));
            }
            j2 = j;
        }
        oBRSAaYbLdH obrsaaybldhWriteByte = new oBRSAaYbLdH().writeDecimalLong(j3).writeByte(b);
        if (!z) {
            obrsaaybldhWriteByte.readByte();
        }
        throw new NumberFormatException("Number too large: " + obrsaaybldhWriteByte.readUtf8());
    }

    public void readFully(byte[] bArr) throws EOFException {
        N.m18278jtfZsNJMlC(bArr, "sink");
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public long readHexadecimalUnsignedLong() throws EOFException {
        int i;
        if (size() == 0) {
            throw new EOFException();
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            C0758ih c0758ih = this.f22092hKqkFVOX;
            N.m18273ixm(c0758ih);
            byte[] bArr = c0758ih.f19218zyhKqkFVOX;
            int i3 = c0758ih.f19215EcrQTnpuWeUzy;
            int i4 = c0758ih.f19217ixm;
            while (i3 < i4) {
                byte b = bArr[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = b - 87;
                } else {
                    if (b < 65 || b > 70) {
                        if (i2 != 0) {
                            z = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + AbstractC2416oBRSAaY.m25737puWeUzyhK(b));
                    }
                    i = b - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    throw new NumberFormatException("Number too large: " + new oBRSAaYbLdH().writeHexadecimalUnsignedLong(j).writeByte(b).readUtf8());
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.f22092hKqkFVOX = c0758ih.m20471EcrQTnpuWeUzy();
                C0892lh.m20699EcrQTnpuWeUzy(c0758ih);
            } else {
                c0758ih.f19215EcrQTnpuWeUzy = i3;
            }
            if (z) {
                break;
            }
        } while (this.f22092hKqkFVOX != null);
        m24312vIEcrQTnpuWeU(size() - ((long) i2));
        return j;
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public int readInt() throws EOFException {
        if (size() < 4) {
            throw new EOFException();
        }
        C0758ih c0758ih = this.f22092hKqkFVOX;
        N.m18273ixm(c0758ih);
        int i = c0758ih.f19215EcrQTnpuWeUzy;
        int i2 = c0758ih.f19217ixm;
        if (i2 - i < 4) {
            return ((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        }
        byte[] bArr = c0758ih.f19218zyhKqkFVOX;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | i4;
        m24312vIEcrQTnpuWeU(size() - 4);
        if (i5 != i2) {
            c0758ih.f19215EcrQTnpuWeUzy = i5;
            return i6;
        }
        this.f22092hKqkFVOX = c0758ih.m20471EcrQTnpuWeUzy();
        C0892lh.m20699EcrQTnpuWeUzy(c0758ih);
        return i6;
    }

    public int readIntLe() {
        return AbstractC2416oBRSAaY.m25739jtfZsNJMlC(readInt());
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public short readShort() throws EOFException {
        if (size() < 2) {
            throw new EOFException();
        }
        C0758ih c0758ih = this.f22092hKqkFVOX;
        N.m18273ixm(c0758ih);
        int i = c0758ih.f19215EcrQTnpuWeUzy;
        int i2 = c0758ih.f19217ixm;
        if (i2 - i < 2) {
            return (short) (((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        }
        byte[] bArr = c0758ih.f19218zyhKqkFVOX;
        int i3 = i + 1;
        int i4 = (bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | i4;
        m24312vIEcrQTnpuWeU(size() - 2);
        if (i5 == i2) {
            this.f22092hKqkFVOX = c0758ih.m20471EcrQTnpuWeUzy();
            C0892lh.m20699EcrQTnpuWeUzy(c0758ih);
        } else {
            c0758ih.f19215EcrQTnpuWeUzy = i5;
        }
        return (short) i6;
    }

    public short readShortLe() {
        return AbstractC2416oBRSAaY.m25740qkFVOXoBRSAaY(readShort());
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public String readString(Charset charset) {
        N.m18278jtfZsNJMlC(charset, "charset");
        return readString(this.f22091EcrQTnpuWeUz, charset);
    }

    public String readUtf8() {
        return readString(this.f22091EcrQTnpuWeUz, EcrQTnpu.f22756EcrQTnpuWeUzy);
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public String readUtf8Line() {
        long jIndexOf = indexOf((byte) 10);
        if (jIndexOf != -1) {
            return com.dev47apps.obsdroidcam.EcrQTnpuWeUzy.m22064EcrQTnpuWeUzy(this, jIndexOf);
        }
        if (size() != 0) {
            return readUtf8(size());
        }
        return null;
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public String readUtf8LineStrict() {
        return readUtf8LineStrict(Long.MAX_VALUE);
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public void require(long j) throws EOFException {
        if (this.f22091EcrQTnpuWeUz < j) {
            throw new EOFException();
        }
    }

    public final long size() {
        return this.f22091EcrQTnpuWeUz;
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public void skip(long j) throws EOFException {
        while (j > 0) {
            C0758ih c0758ih = this.f22092hKqkFVOX;
            if (c0758ih == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, c0758ih.f19217ixm - c0758ih.f19215EcrQTnpuWeUzy);
            long j2 = iMin;
            m24312vIEcrQTnpuWeU(size() - j2);
            j -= j2;
            int i = c0758ih.f19215EcrQTnpuWeUzy + iMin;
            c0758ih.f19215EcrQTnpuWeUzy = i;
            if (i == c0758ih.f19217ixm) {
                this.f22092hKqkFVOX = c0758ih.m20471EcrQTnpuWeUzy();
                C0892lh.m20699EcrQTnpuWeUzy(c0758ih);
            }
        }
    }

    @Override // com.dev47apps.obsdroidcam.Rj
    public C1482ym timeout() {
        return C1482ym.f20367oBRSAaY;
    }

    public String toString() {
        return m24317().toString();
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final void m24312vIEcrQTnpuWeU(long j) {
        this.f22091EcrQTnpuWeUz = j;
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public oBRSAaYbLdH m24313yhKqkFVOX(String str, Charset charset) {
        N.m18278jtfZsNJMlC(str, "string");
        N.m18278jtfZsNJMlC(charset, "charset");
        return m24337Cixm(str, 0, str.length(), charset);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public oBRSAaYbLdH writeShort(int i) {
        C0758ih c0758ihM24318x30d4d93a = m24318x30d4d93a(2);
        byte[] bArr = c0758ihM24318x30d4d93a.f19218zyhKqkFVOX;
        int i2 = c0758ihM24318x30d4d93a.f19217ixm;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        c0758ihM24318x30d4d93a.f19217ixm = i2 + 2;
        m24312vIEcrQTnpuWeU(size() + 2);
        return this;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î */
    public long mo18305hKqkFVOXoB(Rj rj) {
        N.m18278jtfZsNJMlC(rj, "source");
        long j = 0;
        while (true) {
            long j2 = rj.read(this, 8192L);
            if (j2 == -1) {
                return j;
            }
            j += j2;
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public oBRSAaYbLdH writeDecimalLong(long j) {
        boolean z;
        if (j == 0) {
            return writeByte(48);
        }
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return writeUtf8("-9223372036854775808");
            }
            z = true;
        } else {
            z = false;
        }
        if (j < 100000000) {
            if (j < 10000) {
                if (j >= 100) {
                    i = j < 1000 ? 3 : 4;
                } else if (j >= 10) {
                    i = 2;
                }
            } else if (j < 1000000) {
                i = j < 100000 ? 5 : 6;
            } else {
                i = j < 10000000 ? 7 : 8;
            }
        } else if (j < 1000000000000L) {
            if (j < RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
                i = j < 1000000000 ? 9 : 10;
            } else {
                i = j < 100000000000L ? 11 : 12;
            }
        } else if (j < 1000000000000000L) {
            if (j < 10000000000000L) {
                i = 13;
            } else {
                i = j < 100000000000000L ? 14 : 15;
            }
        } else if (j < 100000000000000000L) {
            i = j < 10000000000000000L ? 16 : 17;
        } else {
            i = j < 1000000000000000000L ? 18 : 19;
        }
        if (z) {
            i++;
        }
        C0758ih c0758ihM24318x30d4d93a = m24318x30d4d93a(i);
        byte[] bArr = c0758ihM24318x30d4d93a.f19218zyhKqkFVOX;
        int i2 = c0758ihM24318x30d4d93a.f19217ixm + i;
        while (j != 0) {
            long j2 = 10;
            i2--;
            bArr[i2] = com.dev47apps.obsdroidcam.EcrQTnpuWeUzy.m22067zyhKqkFVOX()[(int) (j % j2)];
            j /= j2;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        c0758ihM24318x30d4d93a.f19217ixm += i;
        m24312vIEcrQTnpuWeU(size() + ((long) i));
        return this;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj
    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ */
    public void mo17002EcrQTnpuW(oBRSAaYbLdH obrsaaybldh, long j) {
        C0758ih c0758ih;
        N.m18278jtfZsNJMlC(obrsaaybldh, "source");
        if (obrsaaybldh == this) {
            throw new IllegalArgumentException("source == this");
        }
        AbstractC2416oBRSAaY.m25733EcrQTnpuWeUzy(obrsaaybldh.size(), 0L, j);
        while (j > 0) {
            C0758ih c0758ih2 = obrsaaybldh.f22092hKqkFVOX;
            N.m18273ixm(c0758ih2);
            int i = c0758ih2.f19217ixm;
            C0758ih c0758ih3 = obrsaaybldh.f22092hKqkFVOX;
            N.m18273ixm(c0758ih3);
            if (j < i - c0758ih3.f19215EcrQTnpuWeUzy) {
                C0758ih c0758ih4 = this.f22092hKqkFVOX;
                if (c0758ih4 != null) {
                    N.m18273ixm(c0758ih4);
                    c0758ih = c0758ih4.f19220qkFVOXoBRSAaY;
                } else {
                    c0758ih = null;
                }
                if (c0758ih != null && c0758ih.f19221oBRSAaY) {
                    if ((((long) c0758ih.f19217ixm) + j) - ((long) (c0758ih.f19216RSAaYb ? 0 : c0758ih.f19215EcrQTnpuWeUzy)) <= 8192) {
                        C0758ih c0758ih5 = obrsaaybldh.f22092hKqkFVOX;
                        N.m18273ixm(c0758ih5);
                        c0758ih5.m20475jtfZsNJMlC(c0758ih, (int) j);
                        obrsaaybldh.m24312vIEcrQTnpuWeU(obrsaaybldh.size() - j);
                        m24312vIEcrQTnpuWeU(size() + j);
                        return;
                    }
                }
                C0758ih c0758ih6 = obrsaaybldh.f22092hKqkFVOX;
                N.m18273ixm(c0758ih6);
                obrsaaybldh.f22092hKqkFVOX = c0758ih6.m20476oBRSAaY((int) j);
            }
            C0758ih c0758ih7 = obrsaaybldh.f22092hKqkFVOX;
            N.m18273ixm(c0758ih7);
            long j2 = c0758ih7.f19217ixm - c0758ih7.f19215EcrQTnpuWeUzy;
            obrsaaybldh.f22092hKqkFVOX = c0758ih7.m20471EcrQTnpuWeUzy();
            C0758ih c0758ih8 = this.f22092hKqkFVOX;
            if (c0758ih8 == null) {
                this.f22092hKqkFVOX = c0758ih7;
                c0758ih7.f19220qkFVOXoBRSAaY = c0758ih7;
                c0758ih7.f19219jtfZsNJMlC = c0758ih7;
            } else {
                N.m18273ixm(c0758ih8);
                C0758ih c0758ih9 = c0758ih8.f19220qkFVOXoBRSAaY;
                N.m18273ixm(c0758ih9);
                c0758ih9.m20473ixm(c0758ih7).m20474zyhKqkFVOX();
            }
            obrsaaybldh.m24312vIEcrQTnpuWeU(obrsaaybldh.size() - j2);
            m24312vIEcrQTnpuWeU(size() + j2);
            j -= j2;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long m24316RSAaYb() {
        long size = size();
        if (size == 0) {
            return 0L;
        }
        C0758ih c0758ih = this.f22092hKqkFVOX;
        N.m18273ixm(c0758ih);
        C0758ih c0758ih2 = c0758ih.f19220qkFVOXoBRSAaY;
        N.m18273ixm(c0758ih2);
        int i = c0758ih2.f19217ixm;
        return (i >= 8192 || !c0758ih2.f19221oBRSAaY) ? size : size - ((long) (i - c0758ih2.f19215EcrQTnpuWeUzy));
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final C0100 m24317() {
        if (size() <= 2147483647L) {
            return m24334zyhK((int) size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + size()).toString());
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final C0758ih m24318x30d4d93a(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        C0758ih c0758ih = this.f22092hKqkFVOX;
        if (c0758ih != null) {
            N.m18273ixm(c0758ih);
            C0758ih c0758ih2 = c0758ih.f19220qkFVOXoBRSAaY;
            N.m18273ixm(c0758ih2);
            return (c0758ih2.f19217ixm + i > 8192 || !c0758ih2.f19221oBRSAaY) ? c0758ih2.m20473ixm(C0892lh.m20700ixm()) : c0758ih2;
        }
        C0758ih c0758ihM20700ixm = C0892lh.m20700ixm();
        this.f22092hKqkFVOX = c0758ihM20700ixm;
        c0758ihM20700ixm.f19220qkFVOXoBRSAaY = c0758ihM20700ixm;
        c0758ihM20700ixm.f19219jtfZsNJMlC = c0758ihM20700ixm;
        return c0758ihM20700ixm;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final byte m24319xb13f1487(long j) {
        AbstractC2416oBRSAaY.m25733EcrQTnpuWeUzy(size(), j, 1L);
        C0758ih c0758ih = this.f22092hKqkFVOX;
        if (c0758ih == null) {
            N.m18273ixm(null);
            throw null;
        }
        if (size() - j < j) {
            long size = size();
            while (size > j) {
                c0758ih = c0758ih.f19220qkFVOXoBRSAaY;
                N.m18273ixm(c0758ih);
                size -= (long) (c0758ih.f19217ixm - c0758ih.f19215EcrQTnpuWeUzy);
            }
            N.m18273ixm(c0758ih);
            return c0758ih.f19218zyhKqkFVOX[(int) ((((long) c0758ih.f19215EcrQTnpuWeUzy) + j) - size)];
        }
        long j2 = 0;
        while (true) {
            long j3 = ((long) (c0758ih.f19217ixm - c0758ih.f19215EcrQTnpuWeUzy)) + j2;
            if (j3 > j) {
                N.m18273ixm(c0758ih);
                return c0758ih.f19218zyhKqkFVOX[(int) ((((long) c0758ih.f19215EcrQTnpuWeUzy) + j) - j2)];
            }
            c0758ih = c0758ih.f19219jtfZsNJMlC;
            N.m18273ixm(c0758ih);
            j2 = j3;
        }
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public oBRSAaYbLdH m24320LdHgwGPDj(String str, int i, int i2) {
        char cCharAt;
        N.m18278jtfZsNJMlC(str, "string");
        if (i < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i).toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i2 + " < " + i).toString());
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i2 + " > " + str.length()).toString());
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                C0758ih c0758ihM24318x30d4d93a = m24318x30d4d93a(1);
                byte[] bArr = c0758ihM24318x30d4d93a.f19218zyhKqkFVOX;
                int i3 = c0758ihM24318x30d4d93a.f19217ixm - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = c0758ihM24318x30d4d93a.f19217ixm;
                int i6 = (i3 + i) - i5;
                c0758ihM24318x30d4d93a.f19217ixm = i5 + i6;
                m24312vIEcrQTnpuWeU(size() + ((long) i6));
            } else {
                if (cCharAt2 < 2048) {
                    C0758ih c0758ihM24318x30d4d93a2 = m24318x30d4d93a(2);
                    byte[] bArr2 = c0758ihM24318x30d4d93a2.f19218zyhKqkFVOX;
                    int i7 = c0758ihM24318x30d4d93a2.f19217ixm;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    c0758ihM24318x30d4d93a2.f19217ixm = i7 + 2;
                    m24312vIEcrQTnpuWeU(size() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    C0758ih c0758ihM24318x30d4d93a3 = m24318x30d4d93a(3);
                    byte[] bArr3 = c0758ihM24318x30d4d93a3.f19218zyhKqkFVOX;
                    int i8 = c0758ihM24318x30d4d93a3.f19217ixm;
                    bArr3[i8] = (byte) ((cCharAt2 >> '\f') | Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    c0758ihM24318x30d4d93a3.f19217ixm = i8 + 3;
                    m24312vIEcrQTnpuWeU(size() + 3);
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        writeByte(63);
                        i = i9;
                    } else {
                        int i10 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        C0758ih c0758ihM24318x30d4d93a4 = m24318x30d4d93a(4);
                        byte[] bArr4 = c0758ihM24318x30d4d93a4.f19218zyhKqkFVOX;
                        int i11 = c0758ihM24318x30d4d93a4.f19217ixm;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        c0758ihM24318x30d4d93a4.f19217ixm = i11 + 4;
                        m24312vIEcrQTnpuWeU(size() + 4);
                        i += 2;
                    }
                }
                i++;
            }
        }
        return this;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public oBRSAaYbLdH emitCompleteSegments() {
        return this;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final oBRSAaYbLdH m24322lCixm() {
        oBRSAaYbLdH obrsaaybldh = new oBRSAaYbLdH();
        if (size() == 0) {
            return obrsaaybldh;
        }
        C0758ih c0758ih = this.f22092hKqkFVOX;
        N.m18273ixm(c0758ih);
        C0758ih c0758ihM20472RSAaYb = c0758ih.m20472RSAaYb();
        obrsaaybldh.f22092hKqkFVOX = c0758ihM20472RSAaYb;
        c0758ihM20472RSAaYb.f19220qkFVOXoBRSAaY = c0758ihM20472RSAaYb;
        c0758ihM20472RSAaYb.f19219jtfZsNJMlC = c0758ihM20472RSAaYb;
        for (C0758ih c0758ih2 = c0758ih.f19219jtfZsNJMlC; c0758ih2 != c0758ih; c0758ih2 = c0758ih2.f19219jtfZsNJMlC) {
            C0758ih c0758ih3 = c0758ihM20472RSAaYb.f19220qkFVOXoBRSAaY;
            N.m18273ixm(c0758ih3);
            N.m18273ixm(c0758ih2);
            c0758ih3.m20473ixm(c0758ih2.m20472RSAaYb());
        }
        obrsaaybldh.m24312vIEcrQTnpuWeU(size());
        return obrsaaybldh;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public oBRSAaYbLdH mo18306eUzyhK(C0100 c0100) {
        N.m18278jtfZsNJMlC(c0100, "byteString");
        c0100.mo20787lCixm(this, 0, c0100.m25763EcrQTnpuWeUz());
        return this;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final oBRSAaYbLdH m24324VOXoBRSAa(oBRSAaYbLdH obrsaaybldh, long j, long j2) {
        N.m18278jtfZsNJMlC(obrsaaybldh, "out");
        long j3 = j;
        AbstractC2416oBRSAaY.m25733EcrQTnpuWeUzy(size(), j3, j2);
        if (j2 != 0) {
            obrsaaybldh.m24312vIEcrQTnpuWeU(obrsaaybldh.size() + j2);
            C0758ih c0758ih = this.f22092hKqkFVOX;
            while (true) {
                N.m18273ixm(c0758ih);
                int i = c0758ih.f19217ixm;
                int i2 = c0758ih.f19215EcrQTnpuWeUzy;
                if (j3 < i - i2) {
                    break;
                }
                j3 -= (long) (i - i2);
                c0758ih = c0758ih.f19219jtfZsNJMlC;
            }
            C0758ih c0758ih2 = c0758ih;
            long j4 = j2;
            while (j4 > 0) {
                N.m18273ixm(c0758ih2);
                C0758ih c0758ihM20472RSAaYb = c0758ih2.m20472RSAaYb();
                int i3 = c0758ihM20472RSAaYb.f19215EcrQTnpuWeUzy + ((int) j3);
                c0758ihM20472RSAaYb.f19215EcrQTnpuWeUzy = i3;
                c0758ihM20472RSAaYb.f19217ixm = Math.min(i3 + ((int) j4), c0758ihM20472RSAaYb.f19217ixm);
                C0758ih c0758ih3 = obrsaaybldh.f22092hKqkFVOX;
                if (c0758ih3 == null) {
                    c0758ihM20472RSAaYb.f19220qkFVOXoBRSAaY = c0758ihM20472RSAaYb;
                    c0758ihM20472RSAaYb.f19219jtfZsNJMlC = c0758ihM20472RSAaYb;
                    obrsaaybldh.f22092hKqkFVOX = c0758ihM20472RSAaYb;
                } else {
                    N.m18273ixm(c0758ih3);
                    C0758ih c0758ih4 = c0758ih3.f19220qkFVOXoBRSAaY;
                    N.m18273ixm(c0758ih4);
                    c0758ih4.m20473ixm(c0758ihM20472RSAaYb);
                }
                j4 -= (long) (c0758ihM20472RSAaYb.f19217ixm - c0758ihM20472RSAaYb.f19215EcrQTnpuWeUzy);
                c0758ih2 = c0758ih2.f19219jtfZsNJMlC;
                j3 = 0;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final oBRSAaYbLdH m24325LdHgwGPDjtfZ(InputStream inputStream) throws IOException {
        N.m18278jtfZsNJMlC(inputStream, "input");
        m24340tfZsNJMlCixm(inputStream, Long.MAX_VALUE, true);
        return this;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public boolean m24326x6428a58a(long j, C0100 c0100, int i, int i2) {
        N.m18278jtfZsNJMlC(c0100, "bytes");
        if (j < 0 || i < 0 || i2 < 0 || size() - j < i2 || c0100.m25763EcrQTnpuWeUz() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (m24319xb13f1487(((long) i3) + j) != c0100.m25757fZsNJMl(i + i3)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public long m24327YbLdHgwGPDjtfZsN(C0100 c0100) {
        N.m18278jtfZsNJMlC(c0100, "targetBytes");
        return m24339Cixm(c0100, 0L);
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public int mo18354RSAaYbLdHgwGP(C0708hb c0708hb) throws EOFException {
        N.m18278jtfZsNJMlC(c0708hb, "options");
        int iM22065RSAaYb = com.dev47apps.obsdroidcam.EcrQTnpuWeUzy.m22065RSAaYb(this, c0708hb, false, 2, null);
        if (iM22065RSAaYb == -1) {
            return -1;
        }
        skip(c0708hb.m20414qkFVOXoB()[iM22065RSAaYb].m25763EcrQTnpuWeUz());
        return iM22065RSAaYb;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public oBRSAaYbLdH writeInt(int i) {
        C0758ih c0758ihM24318x30d4d93a = m24318x30d4d93a(4);
        byte[] bArr = c0758ihM24318x30d4d93a.f19218zyhKqkFVOX;
        int i2 = c0758ihM24318x30d4d93a.f19217ixm;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        c0758ihM24318x30d4d93a.f19217ixm = i2 + 4;
        m24312vIEcrQTnpuWeU(size() + 4);
        return this;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public oBRSAaYbLdH write(byte[] bArr, int i, int i2) {
        N.m18278jtfZsNJMlC(bArr, "source");
        long j = i2;
        AbstractC2416oBRSAaY.m25733EcrQTnpuWeUzy(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            C0758ih c0758ihM24318x30d4d93a = m24318x30d4d93a(1);
            int iMin = Math.min(i3 - i, 8192 - c0758ihM24318x30d4d93a.f19217ixm);
            int i4 = i + iMin;
            AbstractC2188Cixm.m25226RSAaYb(bArr, c0758ihM24318x30d4d93a.f19218zyhKqkFVOX, c0758ihM24318x30d4d93a.f19217ixm, i, i4);
            c0758ihM24318x30d4d93a.f19217ixm += iMin;
            i = i4;
        }
        m24312vIEcrQTnpuWeU(size() + j);
        return this;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public oBRSAaYbLdH clone() {
        return m24322lCixm();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public oBRSAaYbLdH writeByte(int i) {
        C0758ih c0758ihM24318x30d4d93a = m24318x30d4d93a(1);
        byte[] bArr = c0758ihM24318x30d4d93a.f19218zyhKqkFVOX;
        int i2 = c0758ihM24318x30d4d93a.f19217ixm;
        c0758ihM24318x30d4d93a.f19217ixm = i2 + 1;
        bArr[i2] = (byte) i;
        m24312vIEcrQTnpuWeU(size() + 1);
        return this;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public oBRSAaYbLdH emit() {
        return this;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m24333zyhKqkFVOX() throws EOFException {
        skip(size());
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final C0100 m24334zyhK(int i) {
        if (i == 0) {
            return C0100.f23352LdHgwGPDjtfZsNJM;
        }
        AbstractC2416oBRSAaY.m25733EcrQTnpuWeUzy(size(), 0L, i);
        C0758ih c0758ih = this.f22092hKqkFVOX;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            N.m18273ixm(c0758ih);
            int i5 = c0758ih.f19217ixm;
            int i6 = c0758ih.f19215EcrQTnpuWeUzy;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            c0758ih = c0758ih.f19219jtfZsNJMlC;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        C0758ih c0758ih2 = this.f22092hKqkFVOX;
        int i7 = 0;
        while (i2 < i) {
            N.m18273ixm(c0758ih2);
            bArr[i7] = c0758ih2.f19218zyhKqkFVOX;
            i2 += c0758ih2.f19217ixm - c0758ih2.f19215EcrQTnpuWeUzy;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = c0758ih2.f19215EcrQTnpuWeUzy;
            c0758ih2.f19216RSAaYb = true;
            i7++;
            c0758ih2 = c0758ih2.f19219jtfZsNJMlC;
        }
        return new C0937mh(bArr, iArr);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public oBRSAaYbLdH writeHexadecimalUnsignedLong(long j) {
        if (j == 0) {
            return writeByte(48);
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        C0758ih c0758ihM24318x30d4d93a = m24318x30d4d93a(i);
        byte[] bArr = c0758ihM24318x30d4d93a.f19218zyhKqkFVOX;
        int i2 = c0758ihM24318x30d4d93a.f19217ixm;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = com.dev47apps.obsdroidcam.EcrQTnpuWeUzy.m22067zyhKqkFVOX()[(int) (15 & j)];
            j >>>= 4;
        }
        c0758ihM24318x30d4d93a.f19217ixm += i;
        m24312vIEcrQTnpuWeU(size() + ((long) i));
        return this;
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public boolean mo18356AaYbLdHgwGPDjtfZ(long j, C0100 c0100) {
        N.m18278jtfZsNJMlC(c0100, "bytes");
        return m24326x6428a58a(j, c0100, 0, c0100.m25763EcrQTnpuWeUz());
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public oBRSAaYbLdH m24336HgwGPDjtfZsNJMl(int i) {
        if (i < 128) {
            writeByte(i);
            return this;
        }
        if (i < 2048) {
            C0758ih c0758ihM24318x30d4d93a = m24318x30d4d93a(2);
            byte[] bArr = c0758ihM24318x30d4d93a.f19218zyhKqkFVOX;
            int i2 = c0758ihM24318x30d4d93a.f19217ixm;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            c0758ihM24318x30d4d93a.f19217ixm = i2 + 2;
            m24312vIEcrQTnpuWeU(size() + 2);
            return this;
        }
        if (55296 <= i && i < 57344) {
            writeByte(63);
            return this;
        }
        if (i < 65536) {
            C0758ih c0758ihM24318x30d4d93a2 = m24318x30d4d93a(3);
            byte[] bArr2 = c0758ihM24318x30d4d93a2.f19218zyhKqkFVOX;
            int i3 = c0758ihM24318x30d4d93a2.f19217ixm;
            bArr2[i3] = (byte) ((i >> 12) | Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            c0758ihM24318x30d4d93a2.f19217ixm = i3 + 3;
            m24312vIEcrQTnpuWeU(size() + 3);
            return this;
        }
        if (i > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x" + AbstractC2416oBRSAaY.m25735lCixm(i));
        }
        C0758ih c0758ihM24318x30d4d93a3 = m24318x30d4d93a(4);
        byte[] bArr3 = c0758ihM24318x30d4d93a3.f19218zyhKqkFVOX;
        int i4 = c0758ihM24318x30d4d93a3.f19217ixm;
        bArr3[i4] = (byte) ((i >> 18) | 240);
        bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
        bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
        bArr3[i4 + 3] = (byte) ((i & 63) | 128);
        c0758ihM24318x30d4d93a3.f19217ixm = i4 + 4;
        m24312vIEcrQTnpuWeU(size() + 4);
        return this;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public oBRSAaYbLdH writeUtf8(String str) {
        N.m18278jtfZsNJMlC(str, "string");
        return m24320LdHgwGPDj(str, 0, str.length());
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public long mo18357VOXoBRSAaYb(InterfaceC1524zj interfaceC1524zj) {
        N.m18278jtfZsNJMlC(interfaceC1524zj, "sink");
        long size = size();
        if (size > 0) {
            interfaceC1524zj.mo17002EcrQTnpuW(this, size);
        }
        return size;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public long m24339Cixm(C0100 c0100, long j) {
        int i;
        int i2;
        N.m18278jtfZsNJMlC(c0100, "targetBytes");
        long size = 0;
        if (j < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j).toString());
        }
        C0758ih c0758ih = this.f22092hKqkFVOX;
        if (c0758ih == null) {
            return -1L;
        }
        if (size() - j < j) {
            size = size();
            while (size > j) {
                c0758ih = c0758ih.f19220qkFVOXoBRSAaY;
                N.m18273ixm(c0758ih);
                size -= (long) (c0758ih.f19217ixm - c0758ih.f19215EcrQTnpuWeUzy);
            }
            if (c0100.m25763EcrQTnpuWeUz() == 2) {
                byte bM25757fZsNJMl = c0100.m25757fZsNJMl(0);
                byte bM25757fZsNJMl2 = c0100.m25757fZsNJMl(1);
                while (size < size()) {
                    byte[] bArr = c0758ih.f19218zyhKqkFVOX;
                    i = (int) ((((long) c0758ih.f19215EcrQTnpuWeUzy) + j) - size);
                    int i3 = c0758ih.f19217ixm;
                    while (true) {
                        if (i >= i3) {
                            size += (long) (c0758ih.f19217ixm - c0758ih.f19215EcrQTnpuWeUzy);
                            c0758ih = c0758ih.f19219jtfZsNJMlC;
                            N.m18273ixm(c0758ih);
                            j = size;
                        } else {
                            byte b = bArr[i];
                            if (b == bM25757fZsNJMl || b == bM25757fZsNJMl2) {
                                i2 = c0758ih.f19215EcrQTnpuWeUzy;
                            } else {
                                i++;
                            }
                        }
                    }
                }
            } else {
                byte[] bArrMo20799OXoBRSAaYbL = c0100.mo20799OXoBRSAaYbL();
                while (size < size()) {
                    byte[] bArr2 = c0758ih.f19218zyhKqkFVOX;
                    i = (int) ((((long) c0758ih.f19215EcrQTnpuWeUzy) + j) - size);
                    int i4 = c0758ih.f19217ixm;
                    while (true) {
                        if (i < i4) {
                            byte b2 = bArr2[i];
                            int length = bArrMo20799OXoBRSAaYbL.length;
                            int i5 = 0;
                            while (true) {
                                if (i5 >= length) {
                                    i++;
                                } else if (b2 == bArrMo20799OXoBRSAaYbL[i5]) {
                                    i2 = c0758ih.f19215EcrQTnpuWeUzy;
                                } else {
                                    i5++;
                                }
                            }
                        } else {
                            size += (long) (c0758ih.f19217ixm - c0758ih.f19215EcrQTnpuWeUzy);
                            c0758ih = c0758ih.f19219jtfZsNJMlC;
                            N.m18273ixm(c0758ih);
                            j = size;
                        }
                    }
                }
            }
            return -1L;
        }
        while (true) {
            long j2 = ((long) (c0758ih.f19217ixm - c0758ih.f19215EcrQTnpuWeUzy)) + size;
            if (j2 > j) {
                break;
            }
            c0758ih = c0758ih.f19219jtfZsNJMlC;
            N.m18273ixm(c0758ih);
            size = j2;
        }
        if (c0100.m25763EcrQTnpuWeUz() == 2) {
            byte bM25757fZsNJMl3 = c0100.m25757fZsNJMl(0);
            byte bM25757fZsNJMl4 = c0100.m25757fZsNJMl(1);
            while (size < size()) {
                byte[] bArr3 = c0758ih.f19218zyhKqkFVOX;
                i = (int) ((((long) c0758ih.f19215EcrQTnpuWeUzy) + j) - size);
                int i6 = c0758ih.f19217ixm;
                while (true) {
                    if (i >= i6) {
                        size += (long) (c0758ih.f19217ixm - c0758ih.f19215EcrQTnpuWeUzy);
                        c0758ih = c0758ih.f19219jtfZsNJMlC;
                        N.m18273ixm(c0758ih);
                        j = size;
                    } else {
                        byte b3 = bArr3[i];
                        if (b3 == bM25757fZsNJMl3 || b3 == bM25757fZsNJMl4) {
                            i2 = c0758ih.f19215EcrQTnpuWeUzy;
                        } else {
                            i++;
                        }
                    }
                }
            }
        } else {
            byte[] bArrMo20799OXoBRSAaYbL2 = c0100.mo20799OXoBRSAaYbL();
            while (size < size()) {
                byte[] bArr4 = c0758ih.f19218zyhKqkFVOX;
                i = (int) ((((long) c0758ih.f19215EcrQTnpuWeUzy) + j) - size);
                int i7 = c0758ih.f19217ixm;
                while (true) {
                    if (i < i7) {
                        byte b4 = bArr4[i];
                        int length2 = bArrMo20799OXoBRSAaYbL2.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 >= length2) {
                                i++;
                            } else if (b4 == bArrMo20799OXoBRSAaYbL2[i8]) {
                                i2 = c0758ih.f19215EcrQTnpuWeUzy;
                            } else {
                                i8++;
                            }
                        }
                    } else {
                        size += (long) (c0758ih.f19217ixm - c0758ih.f19215EcrQTnpuWeUzy);
                        c0758ih = c0758ih.f19219jtfZsNJMlC;
                        N.m18273ixm(c0758ih);
                        j = size;
                    }
                }
            }
        }
        return -1L;
        return ((long) (i - i2)) + size;
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final void m24340tfZsNJMlCixm(InputStream inputStream, long j, boolean z) throws IOException {
        while (true) {
            if (j <= 0 && !z) {
                return;
            }
            C0758ih c0758ihM24318x30d4d93a = m24318x30d4d93a(1);
            int i = inputStream.read(c0758ihM24318x30d4d93a.f19218zyhKqkFVOX, c0758ihM24318x30d4d93a.f19217ixm, (int) Math.min(j, 8192 - c0758ihM24318x30d4d93a.f19217ixm));
            if (i == -1) {
                if (c0758ihM24318x30d4d93a.f19215EcrQTnpuWeUzy == c0758ihM24318x30d4d93a.f19217ixm) {
                    this.f22092hKqkFVOX = c0758ihM24318x30d4d93a.m20471EcrQTnpuWeUzy();
                    C0892lh.m20699EcrQTnpuWeUzy(c0758ihM24318x30d4d93a);
                }
                if (!z) {
                    throw new EOFException();
                }
                return;
            }
            c0758ihM24318x30d4d93a.f19217ixm += i;
            long j2 = i;
            this.f22091EcrQTnpuWeUz += j2;
            j -= j2;
        }
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public oBRSAaYbLdH m24341oBRSAaYbLdHgwGPD(int i) {
        return writeInt(AbstractC2416oBRSAaY.m25739jtfZsNJMlC(i));
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX
    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public oBRSAaYbLdH write(byte[] bArr) {
        N.m18278jtfZsNJMlC(bArr, "source");
        return write(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ⲞÒⴌäⱘo㯎B㮟í㠊ü㠢ÎㅻÔ㟡ýᎾRᮃS㡙A㚷Ñ㟉aᦍêㆢãṬæ㯈YጤÐㄌb㾔ÓᄣL㽦d㲮H㙹ì$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy extends InputStream {
        public EcrQTnpuWeUzy() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(oBRSAaYbLdH.this.size(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream
        public int read() {
            if (oBRSAaYbLdH.this.size() > 0) {
                return oBRSAaYbLdH.this.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            }
            return -1;
        }

        public String toString() {
            return oBRSAaYbLdH.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            N.m18278jtfZsNJMlC(bArr, "sink");
            return oBRSAaYbLdH.this.read(bArr, i, i2);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    public long indexOf(byte b, long j, long j2) {
        C0758ih c0758ih;
        int i;
        long size = 0;
        if (0 > j || j > j2) {
            throw new IllegalArgumentException(("size=" + size() + " fromIndex=" + j + " toIndex=" + j2).toString());
        }
        if (j2 > size()) {
            j2 = size();
        }
        if (j == j2 || (c0758ih = this.f22092hKqkFVOX) == null) {
            return -1L;
        }
        if (size() - j < j) {
            size = size();
            while (size > j) {
                c0758ih = c0758ih.f19220qkFVOXoBRSAaY;
                N.m18273ixm(c0758ih);
                size -= (long) (c0758ih.f19217ixm - c0758ih.f19215EcrQTnpuWeUzy);
            }
            while (size < j2) {
                byte[] bArr = c0758ih.f19218zyhKqkFVOX;
                int iMin = (int) Math.min(c0758ih.f19217ixm, (((long) c0758ih.f19215EcrQTnpuWeUzy) + j2) - size);
                i = (int) ((((long) c0758ih.f19215EcrQTnpuWeUzy) + j) - size);
                while (i < iMin) {
                    if (bArr[i] != b) {
                        i++;
                    }
                }
                size += (long) (c0758ih.f19217ixm - c0758ih.f19215EcrQTnpuWeUzy);
                c0758ih = c0758ih.f19219jtfZsNJMlC;
                N.m18273ixm(c0758ih);
                j = size;
            }
            return -1L;
        }
        while (true) {
            long j3 = ((long) (c0758ih.f19217ixm - c0758ih.f19215EcrQTnpuWeUzy)) + size;
            if (j3 > j) {
                break;
            }
            c0758ih = c0758ih.f19219jtfZsNJMlC;
            N.m18273ixm(c0758ih);
            size = j3;
        }
        while (size < j2) {
            byte[] bArr2 = c0758ih.f19218zyhKqkFVOX;
            int iMin2 = (int) Math.min(c0758ih.f19217ixm, (((long) c0758ih.f19215EcrQTnpuWeUzy) + j2) - size);
            i = (int) ((((long) c0758ih.f19215EcrQTnpuWeUzy) + j) - size);
            while (i < iMin2) {
                if (bArr2[i] != b) {
                    i++;
                }
            }
            size += (long) (c0758ih.f19217ixm - c0758ih.f19215EcrQTnpuWeUzy);
            c0758ih = c0758ih.f19219jtfZsNJMlC;
            N.m18273ixm(c0758ih);
            j = size;
        }
        return -1L;
        return ((long) (i - c0758ih.f19215EcrQTnpuWeUzy)) + size;
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public byte[] readByteArray(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        }
        if (size() < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        readFully(bArr);
        return bArr;
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public C0100 readByteString(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        }
        if (size() < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new C0100(readByteArray(j));
        }
        C0100 c0100M24334zyhK = m24334zyhK((int) j);
        skip(j);
        return c0100M24334zyhK;
    }

    public String readString(long j, Charset charset) throws EOFException {
        N.m18278jtfZsNJMlC(charset, "charset");
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        }
        if (this.f22091EcrQTnpuWeUz < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        C0758ih c0758ih = this.f22092hKqkFVOX;
        N.m18273ixm(c0758ih);
        int i = c0758ih.f19215EcrQTnpuWeUzy;
        if (((long) i) + j > c0758ih.f19217ixm) {
            return new String(readByteArray(j), charset);
        }
        int i2 = (int) j;
        String str = new String(c0758ih.f19218zyhKqkFVOX, i, i2, charset);
        int i3 = c0758ih.f19215EcrQTnpuWeUzy + i2;
        c0758ih.f19215EcrQTnpuWeUzy = i3;
        this.f22091EcrQTnpuWeUz -= j;
        if (i3 == c0758ih.f19217ixm) {
            this.f22092hKqkFVOX = c0758ih.m20471EcrQTnpuWeUzy();
            C0892lh.m20699EcrQTnpuWeUzy(c0758ih);
        }
        return str;
    }

    public String readUtf8(long j) throws EOFException {
        return readString(j, EcrQTnpu.f22756EcrQTnpuWeUzy);
    }

    @Override // com.dev47apps.obsdroidcam.AaYbLdHgwGP
    public String readUtf8LineStrict(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j).toString());
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jIndexOf = indexOf((byte) 10, 0L, j2);
        if (jIndexOf != -1) {
            return com.dev47apps.obsdroidcam.EcrQTnpuWeUzy.m22064EcrQTnpuWeUzy(this, jIndexOf);
        }
        if (j2 < size() && m24319xb13f1487(j2 - 1) == 13 && m24319xb13f1487(j2) == 10) {
            return com.dev47apps.obsdroidcam.EcrQTnpuWeUzy.m22064EcrQTnpuWeUzy(this, j2);
        }
        oBRSAaYbLdH obrsaaybldh = new oBRSAaYbLdH();
        m24324VOXoBRSAa(obrsaaybldh, 0L, Math.min(32, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), j) + " content=" + obrsaaybldh.readByteString().mo20800zyhKqkFVOX() + (char) 8230);
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public oBRSAaYbLdH m24337Cixm(String str, int i, int i2, Charset charset) {
        N.m18278jtfZsNJMlC(str, "string");
        N.m18278jtfZsNJMlC(charset, IlwauBJaofeFM.HrJpHYXqMCGKs);
        if (i < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i).toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i2 + " < " + i).toString());
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i2 + " > " + str.length()).toString());
        }
        if (N.m18265EcrQTnpuWeUzy(charset, EcrQTnpu.f22756EcrQTnpuWeUzy)) {
            return m24320LdHgwGPDj(str, i, i2);
        }
        String strSubstring = str.substring(i, i2);
        N.m18281oBRSAaY(strSubstring, "substring(...)");
        byte[] bytes = strSubstring.getBytes(charset);
        N.m18281oBRSAaY(bytes, "getBytes(...)");
        return write(bytes, 0, bytes.length);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        N.m18278jtfZsNJMlC(byteBuffer, "source");
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            C0758ih c0758ihM24318x30d4d93a = m24318x30d4d93a(1);
            int iMin = Math.min(i, 8192 - c0758ihM24318x30d4d93a.f19217ixm);
            byteBuffer.get(c0758ihM24318x30d4d93a.f19218zyhKqkFVOX, c0758ihM24318x30d4d93a.f19217ixm, iMin);
            i -= iMin;
            c0758ihM24318x30d4d93a.f19217ixm += iMin;
        }
        this.f22091EcrQTnpuWeUz += (long) iRemaining;
        return iRemaining;
    }

    public int read(byte[] bArr, int i, int i2) {
        N.m18278jtfZsNJMlC(bArr, "sink");
        AbstractC2416oBRSAaY.m25733EcrQTnpuWeUzy(bArr.length, i, i2);
        C0758ih c0758ih = this.f22092hKqkFVOX;
        if (c0758ih == null) {
            return -1;
        }
        int iMin = Math.min(i2, c0758ih.f19217ixm - c0758ih.f19215EcrQTnpuWeUzy);
        byte[] bArr2 = c0758ih.f19218zyhKqkFVOX;
        int i3 = c0758ih.f19215EcrQTnpuWeUzy;
        AbstractC2188Cixm.m25226RSAaYb(bArr2, bArr, i, i3, i3 + iMin);
        c0758ih.f19215EcrQTnpuWeUzy += iMin;
        m24312vIEcrQTnpuWeU(size() - ((long) iMin));
        if (c0758ih.f19215EcrQTnpuWeUzy == c0758ih.f19217ixm) {
            this.f22092hKqkFVOX = c0758ih.m20471EcrQTnpuWeUzy();
            C0892lh.m20699EcrQTnpuWeUzy(c0758ih);
        }
        return iMin;
    }

    @Override // com.dev47apps.obsdroidcam.Rj
    public long read(oBRSAaYbLdH obrsaaybldh, long j) {
        N.m18278jtfZsNJMlC(obrsaaybldh, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (size() == 0) {
            return -1L;
        }
        if (j > size()) {
            j = size();
        }
        obrsaaybldh.mo17002EcrQTnpuW(this, j);
        return j;
    }
}
