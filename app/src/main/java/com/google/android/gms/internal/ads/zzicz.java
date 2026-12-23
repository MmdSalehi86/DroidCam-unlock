package com.google.android.gms.internal.ads;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class zzicz extends OutputStream {

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final byte[] f43332jtfZsNJMlC = new byte[0];

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f43333VOXoBRSAa;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f43336LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f43337hKqkFVOX = 128;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final ArrayList f43335EcrQTnpuWeUz = new ArrayList();

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public byte[] f43334RSAaY = new byte[128];

    public zzicz(int i) {
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(m39339ixm()));
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i) {
        try {
            if (this.f43336LdHgwGPDjtfZsNJM == this.f43334RSAaY.length) {
                m39338RSAaYb(1);
            }
            byte[] bArr = this.f43334RSAaY;
            int i2 = this.f43336LdHgwGPDjtfZsNJM;
            this.f43336LdHgwGPDjtfZsNJM = i2 + 1;
            bArr[i2] = (byte) i;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m39338RSAaYb(int i) {
        this.f43335EcrQTnpuWeUz.add(new zzicy(this.f43334RSAaY));
        int length = this.f43333VOXoBRSAa + this.f43334RSAaY.length;
        this.f43333VOXoBRSAa = length;
        this.f43334RSAaY = new byte[Math.max(this.f43337hKqkFVOX, Math.max(i, length >>> 1))];
        this.f43336LdHgwGPDjtfZsNJM = 0;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final synchronized int m39339ixm() {
        return this.f43333VOXoBRSAa + this.f43336LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized zzida m39340zyhKqkFVOX() {
        try {
            int i = this.f43336LdHgwGPDjtfZsNJM;
            byte[] bArr = this.f43334RSAaY;
            if (i >= bArr.length) {
                this.f43335EcrQTnpuWeUz.add(new zzicy(this.f43334RSAaY));
                this.f43334RSAaY = f43332jtfZsNJMlC;
            } else if (i > 0) {
                this.f43335EcrQTnpuWeUz.add(new zzicy(Arrays.copyOf(bArr, i)));
            }
            this.f43333VOXoBRSAa += this.f43336LdHgwGPDjtfZsNJM;
            this.f43336LdHgwGPDjtfZsNJM = 0;
        } catch (Throwable th) {
            throw th;
        }
        return zzida.m39343EcrQTnpuWeU(this.f43335EcrQTnpuWeUz);
    }

    @Override // java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i, int i2) {
        byte[] bArr2 = this.f43334RSAaY;
        int length = bArr2.length;
        int i3 = this.f43336LdHgwGPDjtfZsNJM;
        int i4 = length - i3;
        if (i2 <= i4) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.f43336LdHgwGPDjtfZsNJM += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i4);
        int i5 = i2 - i4;
        m39338RSAaYb(i5);
        System.arraycopy(bArr, i + i4, this.f43334RSAaY, 0, i5);
        this.f43336LdHgwGPDjtfZsNJM = i5;
    }
}
