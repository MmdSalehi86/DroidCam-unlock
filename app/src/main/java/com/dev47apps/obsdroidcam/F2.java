package com.dev47apps.obsdroidcam;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class F2 extends OutputStream {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public long f16829hKqkFVOX = 0;

    @Override // java.io.OutputStream
    public void write(int i) {
        this.f16829hKqkFVOX++;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public long m17402zyhKqkFVOX() {
        return this.f16829hKqkFVOX;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.f16829hKqkFVOX += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        int i3;
        if (i >= 0 && i <= bArr.length && i2 >= 0 && (i3 = i + i2) <= bArr.length && i3 >= 0) {
            this.f16829hKqkFVOX += (long) i2;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
