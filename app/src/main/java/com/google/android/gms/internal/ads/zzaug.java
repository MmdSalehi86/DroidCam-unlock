package com.google.android.gms.internal.ads;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaug extends ByteArrayOutputStream {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzatv f28415hKqkFVOX;

    public zzaug(zzatv zzatvVar, int i) {
        this.f28415hKqkFVOX = zzatvVar;
        ((ByteArrayOutputStream) this).buf = zzatvVar.m30171zyhKqkFVOX(Math.max(i, 256));
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f28415hKqkFVOX.m30169EcrQTnpuWeUzy(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = null;
        super.close();
    }

    public final void finalize() {
        this.f28415hKqkFVOX.m30169EcrQTnpuWeUzy(((ByteArrayOutputStream) this).buf);
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(int i) {
        m30197zyhKqkFVOX(1);
        super.write(i);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m30197zyhKqkFVOX(int i) {
        int i2 = ((ByteArrayOutputStream) this).count;
        if (i2 + i <= ((ByteArrayOutputStream) this).buf.length) {
            return;
        }
        zzatv zzatvVar = this.f28415hKqkFVOX;
        int i3 = i2 + i;
        byte[] bArrM30171zyhKqkFVOX = zzatvVar.m30171zyhKqkFVOX(i3 + i3);
        System.arraycopy(((ByteArrayOutputStream) this).buf, 0, bArrM30171zyhKqkFVOX, 0, ((ByteArrayOutputStream) this).count);
        zzatvVar.m30169EcrQTnpuWeUzy(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = bArrM30171zyhKqkFVOX;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i, int i2) {
        m30197zyhKqkFVOX(i2);
        super.write(bArr, i, i2);
    }
}
